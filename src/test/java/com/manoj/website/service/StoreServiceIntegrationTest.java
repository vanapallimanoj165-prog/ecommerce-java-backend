
package com.manoj.website.service;

import com.manoj.website.model.Product;
import com.manoj.website.repository.StoreRepo;
import com.manoj.website.testdata.ProductTestData;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class StoreServiceIntegrationTest {

    @Autowired
    private StoreService service;

    @Autowired
    private StoreRepo repo;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void addAndGetProductIntegrationTest() {

        // 1. Create a product
        //the below is manual every time creating an product for testing
//        Product product = new Product();
//
//        product.setName("Integration Test Laptop");
//        product.setPrice(45000.0);
//        product.setQuantity(5);
        Product product= ProductTestData.validProduct("laptop");

        // 2. Save using the real service
        Product savedProduct = service.addProduct(product);

        // 3. Check that an ID was generated
        assertNotNull(savedProduct.getId());

        // 4. Flush changes to the database
        repo.flush();

        // 5. Clear persistence context
        entityManager.clear();

        // 6. Retrieve using the real repository
        Product foundProduct = repo.findById(savedProduct.getId())
                .orElseThrow();

        // 7. Verify the database result
        assertEquals("laptop",
                foundProduct.getName());

        assertEquals(45000.0,
                foundProduct.getPrice(), 0.001);

        assertEquals(5,
                foundProduct.getQuantity());
    }
    //the below are edge cases
    @Test
    void saveProductWithZeroQuantity() {

        Product product =
                ProductTestData.productWithZeroQuantity();

        Product savedProduct = service.addProduct(product);

        assertNotNull(savedProduct.getId());
        assertEquals(0, savedProduct.getQuantity());
    }
    @Test
    void findProductThatDoesNotExist() {

        assertTrue(repo.findById(-1).isEmpty());
    }
}
