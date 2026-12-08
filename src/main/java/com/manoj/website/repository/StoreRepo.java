package com.manoj.website.repository;

import com.manoj.website.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoreRepo extends JpaRepository<Product,Integer> {
    List<Product> findByNameContainingIgnoreCase(String query);


}
