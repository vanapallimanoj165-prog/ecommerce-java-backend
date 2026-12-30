package com.manoj.website.service;

import com.manoj.website.dto.ProductProjection;
import com.manoj.website.dto.ProductWithCategoryRequestDTO;
import com.manoj.website.dto.StockUpdateRequestDTO;

import com.manoj.website.exception.ResourseNotFoundException;

import com.manoj.website.model.Category;
import com.manoj.website.model.Product;

import com.manoj.website.repository.CategoryRepo;
import com.manoj.website.repository.StoreRepo;

import com.manoj.website.testdata.ProductTestData;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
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
    @Test
    void getAllProductsSuccess() {
        List<Product> products = List.of(
                ProductTestData.validProduct("Laptop"),
                ProductTestData.validProduct("Mouse")
        );

        when(storeRepo.findAll()).thenReturn(products);

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        verify(storeRepo).findAll();
    }
    @Test
    void deleteProductSuccess() {
        doNothing().when(storeRepo).deleteById(1);

        assertDoesNotThrow(() -> service.deleteProduct(1));

        verify(storeRepo).deleteById(1);
    }
    @Test
    void updateProductSuccess() {
        Product oldProduct =
                ProductTestData.validProduct("Old Laptop");

        Product newProduct =
                ProductTestData.validProduct("New Laptop");

        when(storeRepo.findById(1))
                .thenReturn(Optional.of(oldProduct));

        when(storeRepo.save(oldProduct))
                .thenReturn(oldProduct);

        Product result = service.updateproduct(1, newProduct);

        assertEquals("New Laptop", result.getName());
        assertEquals(45000.0, result.getPrice());

        verify(storeRepo).save(oldProduct);
    }
    @Test
    void updateProductNotFound() {
        Product newProduct =
                ProductTestData.validProduct("New Laptop");

        when(storeRepo.findById(100))
                .thenReturn(Optional.empty());

        when(storeRepo.save(newProduct))
                .thenReturn(newProduct);

        Product result = service.updateproduct(100, newProduct);

        assertNull(newProduct.getId());
        assertEquals("New Laptop", result.getName());

        verify(storeRepo).save(newProduct);
    }
    @Test
    void updateSpecificSuccess() {
        Product oldProduct =
                ProductTestData.validProduct("Old Laptop");

        Product request = new Product();
        request.setName("Updated Laptop");
        request.setPrice(60000.0);
        request.setQuantity(10);

        when(storeRepo.findById(1))
                .thenReturn(Optional.of(oldProduct));

        when(storeRepo.save(oldProduct))
                .thenReturn(oldProduct);

        Product result = service.updateSpecific(1, request);

        assertEquals("Updated Laptop", result.getName());
        assertEquals(60000.0, result.getPrice());
        assertEquals(10, result.getQuantity());
    }
    @Test
    void updateSpecificOnlyName() {
        Product oldProduct =
                ProductTestData.validProduct("Old Laptop");

        Product request = new Product();
        request.setName("Updated Laptop");

        when(storeRepo.findById(1))
                .thenReturn(Optional.of(oldProduct));

        when(storeRepo.save(oldProduct))
                .thenReturn(oldProduct);

        Product result = service.updateSpecific(1, request);

        assertEquals("Updated Laptop", result.getName());
        assertEquals(45000.0, result.getPrice());
        assertEquals(5, result.getQuantity());
    }
    @Test
    void updateSpecificProductNotFound() {
        when(storeRepo.findById(100))
                .thenReturn(Optional.empty());

        Product result =
                service.updateSpecific(100, new Product());

        assertNull(result);

        verify(storeRepo, never()).save(any(Product.class));
    }
    @Test
    void searchByNameSuccess() {
        List<Product> products =
                List.of(ProductTestData.validProduct("Dell Laptop"));

        when(storeRepo.findByNameContainingIgnoreCase("Dell"))
                .thenReturn(products);

        List<Product> result = service.searchByName("Dell");

        assertEquals(1, result.size());
        verify(storeRepo).findByNameContainingIgnoreCase("Dell");
    }

    @Test
    void filterByPriceSuccess() {
        List<Product> products =
                List.of(ProductTestData.validProduct("Laptop"));

        when(storeRepo.findByPriceLessThan(50000.0))
                .thenReturn(products);

        List<Product> result = service.filterByPrice(50000.0);

        assertEquals(1, result.size());
        verify(storeRepo).findByPriceLessThan(50000.0);
    }

    @Test
    void filterByPriceRangeSuccess() {
        when(storeRepo.findByPriceBetween(20000.0, 60000.0))
                .thenReturn(List.of(
                        ProductTestData.validProduct("Laptop")));

        List<Product> result =
                service.filterByPriceRange(20000.0, 60000.0);

        assertEquals(1, result.size());
    }

    @Test
    void sortByPriceAscSuccess() {
        when(storeRepo.findByOrderByPriceAsc())
                .thenReturn(List.of(
                        ProductTestData.validProduct("Laptop")));

        assertEquals(1, service.sortByPriceAsc().size());
    }

    @Test
    void sortByPriceDescSuccess() {
        when(storeRepo.findByOrderByPriceDesc())
                .thenReturn(List.of(
                        ProductTestData.validProduct("Laptop")));

        assertEquals(1, service.sortByPriceDesc().size());
    }

    @Test
    void findExpensiveProductsSuccess() {
        when(storeRepo.findExpensiveProducts(50000.0))
                .thenReturn(List.of(
                        ProductTestData.expensiveProduct()));

        assertEquals(1, service.findExpensiveproducts(50000.0).size());
    }

    @Test
    void findProductByPriceRangeSuccess() {
        when(storeRepo.findProductByPriceRanges(20000.0, 60000.0))
                .thenReturn(List.of(
                        ProductTestData.validProduct("Laptop")));

        assertEquals(
                1,
                service.findProductByPriceRange(20000.0, 60000.0).size()
        );
    }

    @Test
    void searchProductSuccess() {
        when(storeRepo.searchProduct("Laptop"))
                .thenReturn(List.of(
                        ProductTestData.validProduct("Laptop")));

        assertEquals(1, service.searchProduct("Laptop").size());
    }

    @Test
    void nativeQuerySuccess() {
        when(storeRepo.findProductUsingNativeQuery(50000.0))
                .thenReturn(List.of(
                        ProductTestData.validProduct("Laptop")));

        assertEquals(
                1,
                service.findProdutUsingNativeQuery(50000.0).size()
        );
    }
    @Test
    void findProductDetailsSuccess() {
        ProductProjection projection = mock(ProductProjection.class);

        when(storeRepo.findProductDetails())
                .thenReturn(List.of(projection));

        assertEquals(1, service.findProductDetails().size());
    }

    @Test
    void findAllPageableSuccess() {
        Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, 2);

        Page<Product> page = new org.springframework.data.domain.PageImpl<>(
                List.of(ProductTestData.validProduct("Laptop"))
        );

        when(storeRepo.findAll(pageable)).thenReturn(page);

        Page<Product> result = service.findAll(pageable);

        assertEquals(1, result.getTotalElements());
    }
    @Test
    void validatePriceSuccess() {
        assertDoesNotThrow(() -> service.validatePrice(50000.0));
    }

    @Test
    void validatePriceNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.validatePrice(null)
        );
    }

    @Test
    void validatePriceZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.validatePrice(0.0)
        );
    }

    @Test
    void validatePriceNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.validatePrice(-100.0)
        );
    }

    @Test
    void loadSuccess() {
        assertEquals(
                "welsome to ecommerse website",
                service.load()
        );
    }
    @Test
    void addProductWithCategorySuccess() {

        // Arrange
        ProductWithCategoryRequestDTO request =
                new ProductWithCategoryRequestDTO();

        request.setName("Dell Laptop");
        request.setPrice(60000.0);
        request.setQuantity(5);
        request.setCategoryName("Electronics");

        Category category = new Category();
        category.setName("Electronics");

        when(categoryRepo.save(any(Category.class)))
                .thenReturn(category);

        when(storeRepo.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Product result = service.addProductWithCategory(request);

        // Assert
        assertNotNull(result);
        assertEquals("Dell Laptop", result.getName());
        assertEquals(60000.0, result.getPrice());
        assertEquals(5, result.getQuantity());
        assertEquals("Electronics", result.getCategory().getName());

        verify(categoryRepo).save(any(Category.class));
        verify(storeRepo).save(any(Product.class));
    }
    @Test
    void saveCategoryWithProductsSuccess() {

        // Arrange
        Category category = new Category();
        category.setName("Electronics");

        Product laptop =
                ProductTestData.validProduct("Laptop");

        Product mouse =
                ProductTestData.validProduct("Mouse");

        category.addProduct(laptop);
        category.addProduct(mouse);

        when(categoryRepo.save(category))
                .thenReturn(category);

        // Act
        Category result =
                service.saveCategoryWithProducts(category);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.getProducts().size());

        assertEquals(category, laptop.getCategory());
        assertEquals(category, mouse.getCategory());

        verify(categoryRepo).save(category);
    }
    @Test
    void removeProductFromCategorySuccess() {

        // Arrange
        Category category = new Category();
        category.setName("Electronics");

        Product laptop =
                ProductTestData.validProduct("Laptop");

        laptop.setId(1);

        category.addProduct(laptop);

        when(categoryRepo.findById(10))
                .thenReturn(Optional.of(category));

        // Act
        assertDoesNotThrow(
                () -> service.removeProductFromCategory(10, 1)
        );

        // Assert
        assertTrue(category.getProducts().isEmpty());

        verify(categoryRepo).findById(10);
    }
    @Test
    void removeProductFromMissingCategory() {

        // Arrange
        when(categoryRepo.findById(100))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(
                ResourseNotFoundException.class,
                () -> service.removeProductFromCategory(100, 1)
        );

        verify(categoryRepo).findById(100);
    }
    @Test
    void removeMissingProductFromCategory() {

        // Arrange
        Category category = new Category();
        category.setName("Electronics");

        when(categoryRepo.findById(10))
                .thenReturn(Optional.of(category));

        // Act and Assert
        assertThrows(
                ResourseNotFoundException.class,
                () -> service.removeProductFromCategory(10, 100)
        );

        verify(categoryRepo).findById(10);
    }
    @Test
    void updateTwoProductStocksSuccess() {

        // Arrange
        Product firstProduct =
                ProductTestData.validProduct("Laptop");

        firstProduct.setId(1);

        Product secondProduct =
                ProductTestData.validProduct("Mouse");

        secondProduct.setId(2);

        StockUpdateRequestDTO request =
                new StockUpdateRequestDTO();

        request.setFirstId(1);
        request.setFirstQuantity(10);

        request.setSecondId(2);
        request.setSecondQuantity(20);

        when(storeRepo.findById(1))
                .thenReturn(Optional.of(firstProduct));

        when(storeRepo.findById(2))
                .thenReturn(Optional.of(secondProduct));

        when(storeRepo.saveAndFlush(firstProduct))
                .thenReturn(firstProduct);

        // Act
        String result = service.updateTwoProductStocks(request);

        // Assert
        assertEquals(
                "Both product stocks updated successfully",
                result
        );

        assertEquals(10, firstProduct.getQuantity());
        assertEquals(20, secondProduct.getQuantity());

        verify(storeRepo).saveAndFlush(firstProduct);
        verify(storeRepo, times(2)).findById(anyInt());
    }
    @Test
    void updateStocksFirstProductNotFound() {

        // Arrange
        StockUpdateRequestDTO request =
                new StockUpdateRequestDTO();

        request.setFirstId(100);
        request.setFirstQuantity(10);
        request.setSecondId(2);
        request.setSecondQuantity(20);

        when(storeRepo.findById(100))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(
                RuntimeException.class,
                () -> service.updateTwoProductStocks(request)
        );

        verify(storeRepo, never())
                .saveAndFlush(any(Product.class));
    }
    @Test
    void updateStocksSecondProductNotFound() {

        // Arrange
        Product firstProduct =
                ProductTestData.validProduct("Laptop");

        firstProduct.setId(1);

        StockUpdateRequestDTO request =
                new StockUpdateRequestDTO();

        request.setFirstId(1);
        request.setFirstQuantity(10);
        request.setSecondId(100);
        request.setSecondQuantity(20);

        when(storeRepo.findById(1))
                .thenReturn(Optional.of(firstProduct));

        when(storeRepo.findById(100))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(
                RuntimeException.class,
                () -> service.updateTwoProductStocks(request)
        );

        verify(storeRepo).saveAndFlush(firstProduct);
    }
}
