package com.manoj.website.testdata;

import com.manoj.website.model.Product;

public class ProductTestData {

    public static Product validProduct(String name) {

        Product product = new Product();

        product.setName(name);
        product.setPrice(45000.0);
        product.setQuantity(5);

        return product;
    }

    public static Product productWithZeroQuantity() {

        Product product = new Product();

        product.setName("Out of Stock Laptop");
        product.setPrice(45000.0);
        product.setQuantity(0);

        return product;
    }
    public static Product expensiveProduct() {
        Product product = new Product();
        product.setName("Gaming Laptop");
        product.setPrice(100000.0);
        product.setQuantity(3);
        return product;
    }
}