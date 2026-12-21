package com.manoj.website.repository;

import com.manoj.website.model.ProductDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductDetailsRepo extends JpaRepository<ProductDetails,Integer> {
}
