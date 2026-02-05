/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.currencyconvertertdd;

/**
 * CurrencyConverter class for converting USD ↔ CAD
 * @author Chanpreet
 */
public class CurrencyConverter {

    /**
     * Converts the amount from one currency to another.
     * @param amount the amount to convert
     * @param fromCurrency the source currency code ("USD" or "CAD")
     * @param toCurrency the target currency code ("USD" or "CAD")
     * @return converted amount
     * @throws IllegalArgumentException if invalid currency codes are provided
     */
    public double convert(double amount, String fromCurrency, String toCurrency) {

        if (fromCurrency.equals("USD") && toCurrency.equals("CAD")) {
            return amount * 1.35;
        }

        if (fromCurrency.equals("CAD") && toCurrency.equals("USD")) {
            return amount * 0.74;
        }

        throw new IllegalArgumentException("Invalid currency conversion");
    }
 
}


