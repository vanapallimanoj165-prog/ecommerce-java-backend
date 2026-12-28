package com.manoj.website.controller;


import com.manoj.website.mapper.ProductMapper;
import com.manoj.website.model.Product;
import com.manoj.website.service.StoreService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
@org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest(StoreController.class)
public class StoreControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private StoreService service;
    @MockitoBean
    private ProductMapper mapper;
    @Test
    public void getProductSuccess() throws Exception {
        Product product=new Product();
        product.setId(1);
        product.setName("laptop");
        product.setQuantity(12);
        product.setPrice(1220.0);
        product.setDescription("used for electronics");
        when(service.getProduct(1)).thenReturn(product);
        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("laptop"))
                .andExpect(jsonPath("$.price").value(1220));

    }
    @Test
    void getAllProductsSuccess() throws Exception {

        Product p1 = new Product();
        p1.setId(1);
        p1.setName("Laptop");
        p1.setPrice(50000.0);
        p1.setQuantity(5);

        Product p2 = new Product();
        p2.setId(2);
        p2.setName("Mouse");
        p2.setPrice(500.0);
        p2.setQuantity(10);

        when(service.getAllProducts())
                .thenReturn(List.of(p1, p2));

        mockMvc.perform(get("/products"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(2))

                .andExpect(jsonPath("$[0].name").value("Laptop"))

                .andExpect(jsonPath("$[1].name").value("Mouse"));
    }
    @Test
    void deleteProductSuccess() throws Exception {

        doNothing().when(service).deleteProduct(1);

        mockMvc.perform(delete("/products/1"))

                .andExpect(status().isNoContent());
    }
    @Test
    void invalidPaginationDirection() throws Exception {

        mockMvc.perform(
                        get("/products/page")
                                .param("direction", "wrong")
                )

                .andExpect(status().isBadRequest());
    }
}
