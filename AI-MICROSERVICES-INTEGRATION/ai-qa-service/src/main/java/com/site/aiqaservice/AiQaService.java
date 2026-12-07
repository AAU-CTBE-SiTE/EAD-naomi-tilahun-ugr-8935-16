package com.site.aiqaservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class AiQaService {

    private final RestClient restClient;
    private final RestClient ollamaClient;

    @Value("${app.ollama.base-url}")
    private String ollamaUrl;

    @Value("${app.ollama.model}")
    private String model;

    public AiQaService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
        this.ollamaClient = RestClient.builder().build();
    }

    public String answerQuestion(String question) {

        // Retrieve customers through Eureka
        List<Map<String, Object>> customers = restClient.get()
                .uri("http://customer-service/customers")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        // Retrieve orders through Eureka
        List<Map<String, Object>> orders = restClient.get()
                .uri("http://order-service/orders")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        if (customers == null) {
            customers = List.of();
        }

        if (orders == null) {
            orders = List.of();
        }

        String lowerQuestion = question.toLowerCase();

        // Extract customer ID
        Pattern pattern = Pattern.compile(
                "(?i)(?:customer|client)\\s*#?\\s*(\\d+)"
        );

        Matcher matcher = pattern.matcher(question);

        Long customerId = null;

        if (matcher.find()) {
            customerId = Long.parseLong(matcher.group(1));
        }

        // Handle customer identity questions
        if (customerId != null &&
                (lowerQuestion.contains("who is") ||
                        lowerQuestion.contains("customer name") ||
                        lowerQuestion.contains("customer details") ||
                        lowerQuestion.contains("email"))) {

            Long finalCustomerId = customerId;

            return customers.stream()
                    .filter(customer ->
                            customer.get("id") != null &&
                                    customer.get("id").toString()
                                            .equals(finalCustomerId.toString()))
                    .findFirst()
                    .map(customer ->
                            "Customer " + finalCustomerId +
                                    " is " + customer.get("firstName") +
                                    " " + customer.get("lastName") +
                                    ". Email: " + customer.get("email") + ".")
                    .orElse("Customer " + finalCustomerId +
                            " was not found in the database.");
        }

        // Handle order-count questions
        if (customerId != null &&
                (lowerQuestion.contains("how many") ||
                        lowerQuestion.contains("number of") ||
                        lowerQuestion.contains("count")) &&
                lowerQuestion.contains("order")) {

            Long finalCustomerId = customerId;

            long orderCount = orders.stream()
                    .filter(order ->
                            order.get("customerId") != null &&
                                    order.get("customerId").toString()
                                            .equals(finalCustomerId.toString()))
                    .count();

            return "Customer " + finalCustomerId +
                    " has " + orderCount + " orders.";
        }

        // Handle product-order questions
        if (customerId != null &&
                (lowerQuestion.contains("what products") ||
                        lowerQuestion.contains("which products") ||
                        lowerQuestion.contains("products has") ||
                        lowerQuestion.contains("ordered"))) {

            Long finalCustomerId = customerId;

            List<Map<String, Object>> customerOrders = orders.stream()
                    .filter(order ->
                            order.get("customerId") != null &&
                                    order.get("customerId").toString()
                                            .equals(finalCustomerId.toString()))
                    .toList();

            if (customerOrders.isEmpty()) {
                return "Customer " + finalCustomerId +
                        " has no orders in the database.";
            }

            String products = customerOrders.stream()
                    .map(order ->
                            order.get("productName") +
                                    " (quantity: " + order.get("quantity") + ")")
                    .collect(Collectors.joining(", "));

            return "Customer " + finalCustomerId +
                    " ordered: " + products + ".";
        }

        // Prepare database information for other questions
        String databaseInformation =
                "CUSTOMERS:\n" + customers +
                        "\n\nORDERS:\n" + orders;

        String prompt = """
                You are an AI assistant for a customer and order management system.

                Answer using ONLY the database information below.

                Rules:
                1. Use actual customer and order records.
                2. Never confuse customer records with order records.
                3. Do not invent customers, products, quantities, or prices.
                4. If information is missing, say it is not available.
                5. Give clear and direct answers.

                DATABASE INFORMATION:
                %s

                USER QUESTION:
                %s

                ANSWER:
                """.formatted(databaseInformation, question);

        // Prepare Ollama request
        Map<String, Object> requestBody = Map.of(
                "model", model,
                "prompt", prompt,
                "stream", false
        );

        // Call Ollama directly
        Map<String, Object> response = ollamaClient.post()
                .uri(ollamaUrl + "/api/generate")
                .body(requestBody)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        if (response == null || response.get("response") == null) {
            return "The AI model did not return an answer.";
        }

        return response.get("response").toString();
    }
}