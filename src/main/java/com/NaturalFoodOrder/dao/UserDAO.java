package com.NaturalFoodOrder.dao;

import com.NaturalFoodOrder.model.User;

public interface UserDAO {

    boolean addUser(User user);

    User loginUser(String email, String password);

}