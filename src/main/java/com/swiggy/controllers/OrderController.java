package com.swiggy.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swiggy.Restaurant.EntityOrder;
import com.swiggy.Restaurant.RequestOrder;
import com.swiggy.Services.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/order-placed")
    public String createOrder(@RequestBody RequestOrder requestOrder) {
        return orderService.createOrder(requestOrder);
    }

    // get a single order by order id
    @GetMapping("/{id}")
    public ResponseEntity<EntityOrder> getOrderDetails(@PathVariable() Long id) {
        return orderService.getOrderDetails(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // get all orders of a user
    @GetMapping("/user/{userId}")
    public List<EntityOrder> getOrdersByUser(@PathVariable Long userId) {
        return orderService.getOrdersByUser(userId);
    }

    @PutMapping("/{id}")
    public String updateOrder(@PathVariable() Long id, @RequestBody RequestOrder requestOrder) {
        return orderService.updateOrder(id, requestOrder);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        return orderService.deleteOrder(id);
    }
}
