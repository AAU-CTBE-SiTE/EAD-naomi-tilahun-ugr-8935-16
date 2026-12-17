
package com.site.orderservice.repo;

import com.site.orderservice.model.Orders;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepo extends MongoRepository<Orders, String> {
}
