package com.swiggy.Services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import javax.swing.text.html.parser.Entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swiggy.Repository.OrderRepository;
import com.swiggy.Repository.RestaurantRepository;
import com.swiggy.Restaurant.EntityOrder;
import com.swiggy.Restaurant.EntityRestaurant;
import com.swiggy.Restaurant.RequestOrder;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    RestaurantRepository restaurantRepository;

    public String createOrder(RequestOrder requestOrder) {

        if (requestOrder.getRestaurantId() == null) {
            return "Failed: restaurantId is required";
        }

        Optional<EntityRestaurant> restaurant = restaurantRepository.findById(requestOrder.getRestaurantId());
        if (restaurant.isEmpty()) {
            return "Failed: Restaurant not found with id " + requestOrder.getRestaurantId();
        }

        EntityOrder order = new EntityOrder();

        order.setUserId(requestOrder.getUserId());
        order.setRestaurantId(requestOrder.getRestaurantId());
        order.setOrderDate(requestOrder.getOrderDate() != null ? requestOrder.getOrderDate() : LocalDateTime.now());
        order.setTotalAmount(requestOrder.getTotalAmount());
        order.setDeliveryAddress(requestOrder.getDeliveryAddress());
        order.setPaymentMethod(requestOrder.getPaymentMethod());
        order.setPaymentStatus(requestOrder.getPaymentStatus());
        order.setOrderStatus(requestOrder.getOrderStatus());

        orderRepository.save(order);
        return "Order Created Successfully";
    }

    public Optional<EntityOrder> getOrderDetails(Long id) {
        return orderRepository.findById(id);
    }

    public List<EntityOrder> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public String updateOrder(Long id, RequestOrder requestOrder) {
        Optional<EntityOrder> existing = orderRepository.findById(id);
        if (existing.isEmpty()) {
            return "Order not found";
        }

        if (requestOrder.getRestaurantId() == null
                || !restaurantRepository.existsById(requestOrder.getRestaurantId())) {
            return "Failed: Restaurant not found with id " + requestOrder.getRestaurantId();
        }

        EntityOrder order = existing.get();
        order.setRestaurantId(requestOrder.getRestaurantId());
        order.setOrderDate(requestOrder.getOrderDate());
        order.setTotalAmount(requestOrder.getTotalAmount());
        order.setDeliveryAddress(requestOrder.getDeliveryAddress());
        order.setPaymentMethod(requestOrder.getPaymentMethod());
        order.setPaymentStatus(requestOrder.getPaymentStatus());
        order.setOrderStatus(requestOrder.getOrderStatus());
        orderRepository.save(order);

        return "Updated Successfully";
    }

    public String deleteOrder(Long id) {

        if (orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            return "Row deleted successfully";
        }

        return "Order not found";
    }
}
