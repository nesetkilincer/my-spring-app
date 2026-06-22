package com.example.my_app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class UserTests {

    @Test
    void gettersReturnConstructorValues() {
        int expectedId = 42;
        String expectedName = "Alice";
        String expectedEmail = "alice@example.com";

        User user = new User(expectedId, expectedName, expectedEmail);

        assertEquals(expectedId, user.getId(), "getId() should return the value passed to the constructor");
        assertEquals(expectedName, user.getName(), "getName() should return the value passed to the constructor");
        assertEquals(expectedEmail, user.getEmail(), "getEmail() should return the value passed to the constructor");
    }
}
