package com.manoj.website.model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.manoj.website.validation.ValidProductPrice;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Entity
@Table(name = "products",indexes = {@Index(name = "idx_productname",columnList = "name"),@Index(name="idx_category",columnList = "category_id")})
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Size(min = 2,max = 100,message = "name must be between 2 to 100 characters")
    @NotBlank(message = "product name is required")
    @Column(nullable = false,length = 100)
    @Schema(description = "Name of the product",
            example = "Dell Laptop")
    private String name;
    @NotNull(message = "product price is required")
    @Positive(message = "price will be positive")
    @ValidProductPrice
    @Column(nullable = false)
    @Schema(description = "Price of the product",
            example = "55000")
    private Double price;
    @NotNull(message = "quantity required")
    @Column(nullable = false)
    @Schema(description = "Available quantity",
            example = "10")
    private Integer quantity;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @Autowired
    @JsonBackReference
    private Category category;
    @OneToOne(mappedBy = "product")
    private ProductDetails productDetails;
    private String description;
//    public Product(){
//
//    }
//    public Product(Integer id, String name, double price, Integer quantity) {
//        this.id = id;
//        this.name = name;
//        this.price = price;
//        this.quantity = quantity;
//    }

    public ProductDetails getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(ProductDetails productDetails) {
        this.productDetails = productDetails;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
