package com.testy;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CarTest {
    // przechowalnia wiadomości
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent)); // przekierowanie wyjścia
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut); // przywracanie normalnej konsoli
    }

    @Test
    public void testCarDrives() {
        Car car = new Car();
        car.drive();

        assertEquals("driving", outContent.toString().trim()); 
    }
}