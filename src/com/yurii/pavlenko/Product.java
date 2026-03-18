package com.yurii.pavlenko;

/**
 * Represents a product whose name can be updated over time.
 */
public class Product {
    private String productName;

    /**
     * Constructor sets the initial state of the product.
     */
    public Product(String name) {
        this.productName = name;
    }

    /**
     * Getter: Provides safe read access to the name.
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Setter: Provides safe write access to change the name.
     */
    public void setProductName(String newProductName) {
        this.productName = newProductName;
    }
}