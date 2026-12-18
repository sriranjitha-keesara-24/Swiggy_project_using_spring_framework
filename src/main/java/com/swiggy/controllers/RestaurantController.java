package com.swiggy.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swiggy.Restaurant.EntityRestaurant;
import com.swiggy.Restaurant.RequestRestaurant;
import com.swiggy.Services.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {
    @Autowired
    RestaurantService restaurantService;

    @PostMapping("/add")
    public String createRestaurant(@RequestBody RequestRestaurant requestRestaurant) {
        return restaurantService.createRestaurant(requestRestaurant);
    }

    @GetMapping("/{id}")
    public EntityRestaurant getRestaurantDetails(@PathVariable Long id) {
        return restaurantService.getRestaurantDetails(id);
    }

    @GetMapping("/all")
    public List<EntityRestaurant> getAllRestaurants() {
        return restaurantService.getAllRestaurants();
    }

    @PutMapping("/{id}")
    public String updateResturantDetails(@RequestBody RequestRestaurant requestRestaurant, @PathVariable Long id) {
        return restaurantService.updateRestauratDetails(requestRestaurant, id);
    }

    @DeleteMapping("/{id}")
    public String deleteRestaurantDetails(@PathVariable Long id) {
        return restaurantService.deleteRestaurant(id);
    }
}
