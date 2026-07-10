package com.NaturalFoodOrder.dao;

import java.util.List;
import com.NaturalFoodOrder.model.Menu;

public interface MenuDAO {

    // Get all menu items of a particular restaurant
    List<Menu> getMenuByRestaurantId(int restaurantId);

    // Get a single menu item by menu ID
    Menu getMenuById(int menuId);

    // Add a new menu item
    boolean addMenu(Menu menu);

    // Update an existing menu item
    boolean updateMenu(Menu menu);

    // Delete a menu item
    boolean deleteMenu(int menuId);
}