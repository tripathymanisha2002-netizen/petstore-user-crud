
package com.example.api.utils;

import com.example.api.model.User;

public class TestData {

    public static User createSampleUser() {
        User user = new User();
        user.setId(System.currentTimeMillis() % 1000000);
        user.setUsername("testuser" + user.getId());
        user.setFirstName("Test");
        user.setLastName("User");
        user.setEmail("testuser" + user.getId() + "@example.com");
        user.setPassword("password123");
        user.setPhone("1234567890");
        user.setUserStatus(1);
        return user;
    }
}

