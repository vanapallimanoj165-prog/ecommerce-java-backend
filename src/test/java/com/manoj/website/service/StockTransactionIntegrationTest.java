package com.manoj.website.service;

import com.manoj.website.dto.StockUpdateRequestDTO;
import com.manoj.website.model.Product;
import com.manoj.website.repository.StoreRepo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class StockTransactionIntegrationTest {

    @Autowired
    private StoreService service;

    @Autowired
    private StoreRepo repo;

    @Test
    void secondProductNotFoundShouldRollbackFirstStockUpdate() {

        // Arrange: save first product
        Product firstProduct = new Product();
        firstProduct.setName("Rollback Test Laptop");
        firstProduct.setPrice(45000.0);
        firstProduct.setQuantity(5);

        Product savedFirstProduct = repo.saveAndFlush(firstProduct);

        Integer firstId = savedFirstProduct.getId();

        StockUpdateRequestDTO request =
                new StockUpdateRequestDTO();

        request.setFirstId(firstId);
        request.setFirstQuantity(50);

        request.setSecondId(999999999);
        request.setSecondQuantity(100);

        // Act: second product does not exist
        assertThrows(
                RuntimeException.class,
                () -> service.updateTwoProductStocks(request)
        );

        // Assert: first product's original quantity remains
        Product reloadedProduct = repo.findById(firstId)
                .orElseThrow();

        assertEquals(5, reloadedProduct.getQuantity());

        // Clean up the test product
        repo.deleteById(firstId);
    }
}