package com.NaturalFoodOrder.model;

public class Restaurant {

    private int restaurantId;
    private String restaurantName;
    private String cuisineType;
    private String address;
    private String phone;
    private double rating;
    private String imagePath;
    private boolean active;

    // Default Constructor
    public Restaurant() {

    }

    // Parameterized Constructor (Without ID)
    public Restaurant(String restaurantName, String cuisineType, String address,
            String phone, double rating, String imagePath, boolean active) {

        this.restaurantName = restaurantName;
        this.cuisineType = cuisineType;
        this.address = address;
        this.phone = phone;
        this.rating = rating;
        this.imagePath = imagePath;
        this.active = active;
    }

    // Parameterized Constructor (With ID)
    public Restaurant(int restaurantId, String restaurantName,
            String cuisineType, String address,
            String phone, double rating,
            String imagePath, boolean active) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.cuisineType = cuisineType;
        this.address = address;
        this.phone = phone;
        this.rating = rating;
        this.imagePath = imagePath;
        this.active = active;
    }

    // Getters and Setters

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Restaurant [restaurantId=" + restaurantId
                + ", restaurantName=" + restaurantName
                + ", cuisineType=" + cuisineType
                + ", address=" + address
                + ", phone=" + phone
                + ", rating=" + rating
                + ", imagePath=" + imagePath
                + ", active=" + active + "]";
    }

}