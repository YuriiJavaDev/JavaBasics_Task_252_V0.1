package com.yurii.pavlenko;

/**
 * Entry point to demonstrate product renaming via setters.
 */
public class Solution {

    public static void main(String[] args) {
        // Create an initial product instance
        Product product = new Product("Old product");

        // Use the setter to update the product's internal state
        product.setProductName("New product");

        // Verify the update using the getter
        System.out.println(product.getProductName());
    }
}