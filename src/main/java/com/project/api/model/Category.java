package com.project.api.model;

public class Category {
    
    private UserType userType;
    private String category;

    public Category() {

    }

    public Category(UserType userType, String category) {
        this.userType = userType;
        this.category = category;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
