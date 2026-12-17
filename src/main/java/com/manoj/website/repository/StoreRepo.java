package com.manoj.website.repository;

import com.manoj.website.dto.ProductProjection;
import com.manoj.website.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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


    //jpql
    @Query("select p from Product p where p.price>:price")
    List<Product> findExpensiveProducts(@Param("price") Double price);
    @Query("select p from Product p where p.price between :min AND :max")
    List<Product> findProductByPriceRanges(@Param("min") Double min,@Param("max") Double max);
    @Query("select p from Product p where lower(p.name) like lower(concat('%',:name,'%'))")
    List<Product> searchProduct(@Param("name") String name);
    //native
    @Query(value = "select * from products where price>:price",nativeQuery = true)
    List<Product> findProductUsingNativeQuery(@Param("price") Double price);
    //projection uses to retrive required fields
    @Query("select p.name as name,p.price as price from Product p")
    List<ProductProjection> findProductDetails();
    //pagination
    Page<Product> findAll(Pageable pageable);
}
