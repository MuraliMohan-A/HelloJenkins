package com.mtica.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testAddition() {

        App obj = new App();

        assertEquals(60, obj.add(25,35));

    }

    @Test
    public void testMessage() {

        App obj = new App();

        assertEquals(
            "Welcome to Jenkins Continuous Integration",
            obj.welcome()
        );

    }

}

