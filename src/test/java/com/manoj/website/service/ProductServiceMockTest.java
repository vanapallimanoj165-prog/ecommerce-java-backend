package com.manoj.website.service;

import com.manoj.website.exception.ResourseNotFoundException;
import com.manoj.website.model.Product;
import com.manoj.website.repository.CategoryRepo;
import com.manoj.website.repository.StoreRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceMockTest {
    @Mock
    private StoreRepo storeRepo;
    @Mock
    private CategoryRepo categoryRepo;
    @InjectMocks
    private StoreService service;
    @Test
    void addProductSuccess() {

        // Arrange
        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(50000.0);
        product.setQuantity(5);

        when(storeRepo.save(product)).thenReturn(product);

        // Act
        Product result = service.addProduct(product);

        // Assert
        assertNotNull(result);
        assertEquals("Laptop", result.getName());

        verify(storeRepo).save(product);
    }

    // TEST 2: Get existing product
    @Test
    void getProductSuccess() {

        // Arrange
        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(50000.0);
        product.setQuantity(5);

        when(storeRepo.findById(1))
                .thenReturn(Optional.of(product));

        // Act
        Product result = service.getProduct(1);

        // Assert
        assertNotNull(result);
        assertEquals("Laptop", result.getName());

        verify(storeRepo).findById(1);
    }

    // TEST 3: Product not found
    @Test
    void getProductNotFound() {

        // Arrange
        when(storeRepo.findById(100))
                .thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(
                ResourseNotFoundException.class,
                () -> service.getProduct(100)
        );

        verify(storeRepo).findById(100);
    }
}
