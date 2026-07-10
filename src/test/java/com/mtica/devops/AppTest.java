package com.mtica.devops;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testAddition1() {
        assertEquals(60, App.add(25, 35));
    }

    @Test
    public void testAddition2() {
        assertEquals(100, App.add(40, 60));
    }

    @Test
    public void testAddition3() {
        assertEquals(30, App.add(10, 20));
    }
}
