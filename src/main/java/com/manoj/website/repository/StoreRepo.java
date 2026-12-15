package com.manoj.website.repository;

import com.manoj.website.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoreRepo extends JpaRepository<Product,Integer> {
    // Find products containing a name
    List<Product> findByNameContainingIgnoreCase(String name);

    // Find products with price greater than given price
    List<Product> findByPriceGreaterThan(Double price);

    // Find products with price less than given price
    List<Product> findByPriceLessThan(Double price);

    // Find products within a price range
    List<Product> findByPriceBetween(Double min, Double max);

    // Find products by quantity
    List<Product> findByQuantityGreaterThan(Integer quantity);

    // Find products by name and price
    List<Product> findByNameContainingIgnoreCaseAndPriceLessThan(
            String name, Double price
    );

    // Sort products by price in ascending order
    List<Product> findByOrderByPriceAsc();

    // Sort products by price in descending order
    List<Product> findByOrderByPriceDesc();


}
