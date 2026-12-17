package com.manoj.website.service;

import com.manoj.website.dto.ProductProjection;
import com.manoj.website.exception.ResourseNotFoundException;
import com.manoj.website.model.Product;
import com.manoj.website.repository.StoreRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StoreService {
//    @Autowired
//    private StoreRepo repo;
    private final StoreRepo repo;
    public StoreService(StoreRepo repo){
        this.repo=repo;
    }
    public String load(){
        return "welsome to ecommerse website";
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public void deleteProduct(Integer id) {
         repo.deleteById(id);
    }

    public Product updateproduct(Integer id, Product product) {
        Product old=repo.findById(id).orElse(null);
        if(old==null){
            product.setId(null);
            return repo.save(product);
        }
        old.setName(product.getName());
        old.setPrice(product.getPrice());
        old.setQuantity(product.getQuantity());
        return repo.save(old);
    }

    public Product getProduct(Integer id) {
        return repo.findById(id).orElseThrow(()->new ResourseNotFoundException("Product not found with id:" + id));
    }

    public Product updateSpecific(Integer id, Product product) {
        Product old=repo.findById(id).orElse(null);
        if(old==null){
            return null;
        }
        if(product.getName()!=null){
            old.setName(product.getName());
        }if(product.getPrice()!=null){
            old.setPrice(product.getPrice());
        }if(product.getQuantity()!=null){
            old.setQuantity(product.getQuantity());
        }
        repo.save(old);
        return old;
    }
    public List<Product> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    public List<Product> filterByPrice(Double price) {
        return repo.findByPriceLessThan(price);
    }

    public List<Product> filterByPriceRange(Double min, Double max) {
        return repo.findByPriceBetween(min, max);
    }

    public List<Product> sortByPriceAsc() {
        return repo.findByOrderByPriceAsc();
    }

    public List<Product> sortByPriceDesc() {
        return repo.findByOrderByPriceDesc();
    }
    //jpql and native and projection
    public List<Product> findExpensiveproducts(Double price){
        return repo.findExpensiveProducts(price);
    }
    public List<Product> findProductByPriceRange(Double min,Double max){
        return repo.findProductByPriceRanges(min, max);
    }
    public List<Product> searchProduct(String name){
        return repo.searchProduct(name);
    }
    //native
    public List<Product> findProdutUsingNativeQuery(Double price){
        return repo.findProductUsingNativeQuery(price);
    }
    //projection
    public List<ProductProjection> findProductDetails(){
        return repo.findProductDetails();
    }
    //pagination
    public Page<Product> findAll(Pageable pageable){
        return repo.findAll(pageable);
    }
}
