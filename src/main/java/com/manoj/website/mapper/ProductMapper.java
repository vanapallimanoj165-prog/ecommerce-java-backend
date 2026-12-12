package com.manoj.website.mapper;

import com.manoj.website.dto.ProductRequestDTO;
import com.manoj.website.dto.ProductResponseDTO;
import com.manoj.website.dto.ProductUpdateDTO;
import com.manoj.website.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Product toEntityDTO(ProductRequestDTO product){
        Product p=new Product();
        p.setName(product.getName());
        p.setQuantity(product.getQuantity());
        p.setPrice(product.getPrice());
        return p;
    }
    public ProductResponseDTO toResponseDTO(Product product){
        ProductResponseDTO p=new ProductResponseDTO();
        p.setId(product.getId());
        p.setName(product.getName());
        p.setQuantity(product.getQuantity());
        p.setPrice(product.getPrice());
        return p;
    }
    public Product toUpdateEntity(ProductUpdateDTO product){
        Product p=new Product();
        p.setName(product.getName());
        p.setPrice(product.getPrice());
        p.setQuantity(product.getQuantity());
        return p;
    }

}
