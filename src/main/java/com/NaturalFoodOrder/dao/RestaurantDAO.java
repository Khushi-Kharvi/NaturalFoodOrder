package com.NaturalFoodOrder.dao;

import java.util.List;

import com.NaturalFoodOrder.model.Restaurant;

public interface RestaurantDAO {

    // Get all restaurants
    List<Restaurant> getAllRestaurants();

    // Get restaurant by ID
    Restaurant getRestaurantById(int restaurantId);

    // Add restaurant
    boolean addRestaurant(Restaurant restaurant);

    // Update restaurant
    boolean updateRestaurant(Restaurant restaurant);

    // Delete restaurant
    boolean deleteRestaurant(int restaurantId);

}