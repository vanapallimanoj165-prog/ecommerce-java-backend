package com.manoj.website.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "category",uniqueConstraints = {@UniqueConstraint(name = "idx_category_name",columnNames = "name")})
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @OneToMany(mappedBy = "category",cascade =CascadeType.ALL,orphanRemoval = true )
    @JsonManagedReference
    private List<Product> products=new ArrayList<>();
    public void addProduct(Product product){
        products.add(product);
        product.setCategory(this);
    }
    public void removeProduct(Product product){
        products.remove(product);
        product.setCategory(null);
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
