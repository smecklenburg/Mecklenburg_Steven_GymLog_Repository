package com.example.hw04_gymlog_v300;

import com.example.hw04_gymlog_v300.database.GymLogRepository;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class LoginUnitTest {
    private GymLogRepository repository;
    String firstUsername;
    String firstPassword;

    String secondUsername;
    String secondPassword;

    @Before
    public void setup() {
        firstUsername = "admin1";
        firstPassword = "admin1";
        secondUsername = "testuser1";
        secondPassword = "testuser1";
    }

    @Test
    public void emptyUsernameTest() {
        assertNotNull(firstUsername);
        assertNotEquals("", firstUsername);

        assertNotNull(secondUsername);
        assertNotEquals("", secondUsername);
    }

    @Test
    public void emptyPasswordtest() {
        assertNotNull(firstPassword);
        assertNotEquals("", firstPassword);

        assertNotNull(secondPassword);
        assertNotEquals("", secondPassword);
    }
}
