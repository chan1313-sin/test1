/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.currencyconvertertdd;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test class for CurrencyConverter
 * Demonstrates TDD workflow: write test → implement code → refactor
 * @author Chanpreet
 */
public class CurrencyConverterTest {

    @Test
    void testUsdToCadConversion() {

        // Arrange
        CurrencyConverter converter = new CurrencyConverter();

        // Act
        double result = converter.convert(10, "USD", "CAD");

        // Assert
        assertEquals(13.5, result, 0.001); // added delta for floating point safety
    }

    @Test
    void testCadToUsdConversion() {

        CurrencyConverter converter = new CurrencyConverter();

        double result = converter.convert(10, "CAD", "USD");

        assertEquals(7.4, result, 0.001); // added delta for floating point safety
    }

    @Test
    void testInvalidCurrencyThrowsException() {

        CurrencyConverter converter = new CurrencyConverter();

        assertThrows(IllegalArgumentException.class, () -> {
            converter.convert(10, "USD", "INR");
        });
    }
}
