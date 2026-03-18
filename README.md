# Warehouse System: State Mutation (JavaBasics_Task_252_V0.1)

## 📖 Description
In dynamic inventory systems, data must be updatable. This project demonstrates **State Mutation** using the **Setter Pattern**. While the `productName` field remains `private` to prevent unauthorized external access, we provide a `public setProductName()` method. This controlled entry point allows the application to modify the object's state safely, maintaining a clear interface between the object's internal data and the external business logic.

## 📋 Requirements Compliance
- **Encapsulated Field**: The `productName` is protected with the `private` modifier.
- **Controlled Access**: Implemented a public getter and a public setter.
- **State Transition**: Verified the ability to update a product's name from "Old" to "New".
- **Naming Conventions**: Followed Java standards (camelCase for methods and variables).

## 🚀 Architectural Stack
- Java 8+ (Encapsulation, Getters, Setters)

## 🏗️ Implementation Details
- **Product**: The Model. Encapsulates the product's name and provides an update API.
- **Solution**: The Entry Point. Demonstrates the lifecycle of a name change.

## 📋 Expected result
```text
New product
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_252/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── Product.java
    │                  └── Solution.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class Solution {

    public static void main(String[] args) {

        Product product = new Product("Old product");

        product.setProductName("New product");

        System.out.println(product.getProductName());
    }
}
```
```java
package com.yurii.pavlenko;

public class Product {
    private String productName;

    public Product(String name) {
        this.productName = name;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String newProductName) {
        this.productName = newProductName;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
