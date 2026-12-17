
package com.site.orderservice.service;

import com.site.orderservice.model.Orders;
import com.site.orderservice.repo.OrderRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepo orderRepo;

    public OrderService(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }

    public Orders createOrder(Orders order) {
        return orderRepo.save(order);
    }

    public List<Orders> getAllOrders() {
        return orderRepo.findAll();
    }

    public Optional<Orders> getOrderById(String id) {
        return orderRepo.findById(id);
    }

    public Orders updateOrder(String id, Orders newOrder) {
        return orderRepo.findById(id)
                .map(order -> {
                    order.setProductName(newOrder.getProductName());
                    order.setQuantity(newOrder.getQuantity());
                    order.setPrice(newOrder.getPrice());
                    return orderRepo.save(order);
                })
                .orElse(null);
    }

    public void deleteOrder(String id) {
        orderRepo.deleteById(id);
    }
}
