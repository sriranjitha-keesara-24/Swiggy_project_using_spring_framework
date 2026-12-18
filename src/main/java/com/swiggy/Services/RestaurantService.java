package com.swiggy.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.swiggy.Repository.RestaurantRepository;
import com.swiggy.Restaurant.EntityRestaurant;
import com.swiggy.Restaurant.RequestRestaurant;

@Service
public class RestaurantService {
    @Autowired
    RestaurantRepository restaurantRepository;

    @Transactional
    public String createRestaurant(RequestRestaurant requestRestaurant) {

        long start = System.currentTimeMillis();
        System.out.println("Step 1: Request received");
        System.out.println("Name: " + requestRestaurant.getRestaurantName());
        System.out.println("Location: " + requestRestaurant.getLocation());
        System.out.println("Rating: " + requestRestaurant.getRating());
        System.out.println("Available: " + requestRestaurant.getAvailable());

        // Stop early if the JSON keys didn't bind
        if (requestRestaurant.getRestaurantName() == null || requestRestaurant.getLocation() == null) {
            return "Failed: restaurantName or location is null. Check your JSON keys.";
        }

        EntityRestaurant entity = new EntityRestaurant();
        entity.setRestaurantName(requestRestaurant.getRestaurantName());
        entity.setRestaurantLocation(requestRestaurant.getLocation());
        entity.setRestaurantRating(requestRestaurant.getRating());
        entity.setRestaurantAvailable(requestRestaurant.getAvailable());

        System.out.println("Step 2: Entity created at +" + (System.currentTimeMillis() - start) + " ms");

        EntityRestaurant saved = restaurantRepository.save(entity);

        System.out.println(
                "Step 3: Saved at +" + (System.currentTimeMillis() - start) + " ms, id = " + saved.getRestaurantId());

        return "Restaurant Saved Successfully! id = " + saved.getRestaurantId();
    }

    @Transactional(readOnly = true)
    public EntityRestaurant getRestaurantDetails(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<EntityRestaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    @Transactional
    public String updateRestauratDetails(RequestRestaurant requestRestaurant, Long id) {

        EntityRestaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found: " + id));

        restaurant.setRestaurantName(requestRestaurant.getRestaurantName());
        restaurant.setRestaurantLocation(requestRestaurant.getLocation());
        restaurant.setRestaurantRating(requestRestaurant.getRating());
        restaurant.setRestaurantAvailable(requestRestaurant.getAvailable());

        restaurantRepository.save(restaurant);

        return "Restaurant updated Successfully";
    }

    public String deleteRestaurant(Long id) {
        restaurantRepository.deleteById(id);
        return "Restaurant Delete Successfully";
    }
}
