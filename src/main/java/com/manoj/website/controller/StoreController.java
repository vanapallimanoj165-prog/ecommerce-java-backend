package com.manoj.website.controller;

import com.manoj.website.dto.*;
import com.manoj.website.mapper.ProductMapper;
import com.manoj.website.model.Category;
import com.manoj.website.model.Product;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.manoj.website.service.StoreService;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
@Tag(name = "Products",
        description = "APIs for managing e-commerce products")
@RestController
public class StoreController {

    private final StoreService service;
    private final ProductMapper mapper;
    public StoreController(StoreService service,ProductMapper mapper) {
        this.service = service;
        this.mapper=mapper;
    }
    @GetMapping(value = "/products/load")
    public String load(){
        return service.load();
    }
    @Operation(
            summary = "Get product by ID",
            description = "Retrieves a product using its ID"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Product found successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found"
            )
    })
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProduct(@Parameter(description = "id of the product") @PathVariable Integer id){
        Product product =service.getProduct(id);
        if(product==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
    @Operation(
            summary = "Create product",
            description = "Adds a new product to the store"
    )
    @PostMapping("/products")
    public ResponseEntity<ProductResponseDTO> addProduct(@Valid @RequestBody ProductRequestDTO product){
//        Product product1=new Product();
//        product1.setName(product.getName());
//        product1.setQuantity(product.getQuantity());
//        product1.setPrice(product.getPrice());
        Product product1=mapper.toEntityDTO(product);
       Product saved=service.addProduct(product1);
//       ProductResponseDTO newproduct=new ProductResponseDTO();
//       newproduct.setId(saved.getId());
//       newproduct.setName(saved.getName());
//       newproduct.setPrice(saved.getPrice());
//       newproduct.setQuantity(saved.getQuantity());
        ProductResponseDTO newproduct=mapper.toResponseDTO(saved);
        URI location=URI.create("products"+newproduct.getId());
        return ResponseEntity.created(location).body(newproduct);
    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products= service.getAllProducts();
        return ResponseEntity.ok(products);
    }
    @Operation(
            summary = "Delete product",
            description = "Deletes a product using its ID"
    )
    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void>  deleteproduct(@PathVariable Integer id){
         service.deleteProduct(id);
         return ResponseEntity.noContent().build();
    }
    @Operation(
            summary = "Update product",
            description = "Updates the details of an existing product"
    )
    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Integer id,@RequestBody Product product){
        Product product1=service.updateproduct(id,product);
        if(product1 ==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product1);
    }
    @Operation(
            summary = "Partially update product",
            description = "Updates selected fields of a product"
    )
    @PatchMapping("/products/{id}")
    public ResponseEntity<ProductResponseDTO> updateSpecific(@PathVariable Integer id,@RequestBody ProductUpdateDTO product){
        //Product newProduct= service.updateSpecific(id,product);

//        Product old=new Product();
//        old.setName(product.getName());
//        old.setPrice(product.getPrice());
//        old.setQuantity(product.getQuantity());
        Product old=mapper.toUpdateEntity(product);
        Product newProduct=service.updateSpecific(id,old);
        if(newProduct==null){
            return ResponseEntity.notFound().build();
        }
//        ProductResponseDTO p=new ProductResponseDTO();
//        p.setId(newProduct.getId());
//        p.setName(newProduct.getName());
//        p.setPrice(newProduct.getPrice());
//        p.setQuantity(newProduct.getQuantity());
        ProductResponseDTO p=mapper.toResponseDTO(newProduct);
        return ResponseEntity.ok(p);
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<ProductResponseDTO>> searchByName(@RequestParam String name){
        List<Product> products=service.searchByName(name);
//        ArrayList<ProductResponseDTO> res=new ArrayList<>();
//        for(Product product:products){
//            ProductResponseDTO response= mapper.toResponseDTO(product);
//            res.add(response);
//        }
        List<ProductResponseDTO> res=products.stream()
                .map(product -> mapper.toResponseDTO(product))
                .toList();
        return ResponseEntity.ok(res);
    }
    @GetMapping("/products/filter")
    public ResponseEntity<List<ProductResponseDTO>> filterByPrice(@RequestParam Double price){
        List<Product> products=service.filterByPrice(price);
        List<ProductResponseDTO> res=products.stream()
                .map(product -> mapper.toResponseDTO(product))
                .toList();
        return ResponseEntity.ok(res);
    }
    @GetMapping("/products/range")
    public ResponseEntity<List<ProductResponseDTO>> filterByPriceRange(@RequestParam Double min,@RequestParam Double max){
        List<Product> products=service.filterByPriceRange(min,max);
        List<ProductResponseDTO> res=products.stream().map(product -> mapper.toResponseDTO(product)).toList();
        return ResponseEntity.ok(res);
    }
    @GetMapping("/products/sort/asc")
    public ResponseEntity<List<ProductResponseDTO>> sortAsc() {

        List<Product> products = service.sortByPriceAsc();
        List<ProductResponseDTO> res=products.stream().map(product -> mapper.toResponseDTO(product)).toList();

        return ResponseEntity.ok(res);
    }
    @GetMapping("/products/sort/desc")
    public ResponseEntity<List<ProductResponseDTO>> sortDsc() {

        List<Product> products = service.sortByPriceDesc();
        List<ProductResponseDTO> res=products.stream().map(product -> mapper.toResponseDTO(product)).toList();
        return ResponseEntity.ok(res);
    }
    //jpql and native and projection
    @GetMapping("/products/jpql/expensive")
    public ResponseEntity<List<ProductResponseDTO>> findExpensiveProducts(@RequestParam Double price){
        List<Product> products=service.findExpensiveproducts(price);
        List<ProductResponseDTO> res=products.stream().map(product -> mapper.toResponseDTO(product)).toList();
        return ResponseEntity.ok(res);
    }
    @GetMapping("/products/jpql/range")
    public  ResponseEntity<List<ProductResponseDTO>> findProductByPriceRange(@RequestParam Double  min,@RequestParam Double max){
        List<Product> products=service.findProductByPriceRange(min, max);
        List<ProductResponseDTO> res=products.stream().map(product -> mapper.toResponseDTO(product)).toList();
        return ResponseEntity.ok(res);

    }
    @GetMapping("/products/jpql")
    public ResponseEntity<List<ProductResponseDTO>> searchProduct(@RequestParam String name){
        List<Product> products =service.searchProduct(name);
        List<ProductResponseDTO> res=products.stream().map(product -> mapper.toResponseDTO(product)).toList();
        return ResponseEntity.ok(res);
    }
    @GetMapping("/products/native")
    public ResponseEntity<List<ProductResponseDTO>> findProductUsingNativeQuery(@RequestParam Double price){
        List<Product> products=service.findProdutUsingNativeQuery(price);
        List<ProductResponseDTO> res=products.stream().map(product -> mapper.toResponseDTO(product)).toList();
        return ResponseEntity.ok(res);
    }
    @GetMapping("/products/details")
    public ResponseEntity<List<ProductProjection>> findProductDetails(){
        List<ProductProjection> products=service.findProductDetails();
        return ResponseEntity.ok(products);
    }

    //pagination
    @GetMapping("/products/page")
    public ResponseEntity<Page<ProductResponseDTO>> findAll(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "2") int size,@RequestParam(defaultValue = "id") String sortBy,@RequestParam(defaultValue = "asc") String direction){
        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {
            return ResponseEntity.badRequest().build();
        }
        Sort sort;
        if(direction.equalsIgnoreCase("asc")){
            sort=Sort.by(sortBy).ascending();
        }else{
            sort=Sort.by(sortBy).descending();
        }
        Pageable pageable= PageRequest.of(page, size,sort);
        Page<Product> products=service.findAll(pageable);
        Page<ProductResponseDTO> res=products.map(product -> mapper.toResponseDTO(product));
        return ResponseEntity.ok(res);
    }
    @PostMapping("/products/addProductWithCategory")
    public ResponseEntity<ProductResponseDTO> addProductWithCategory( @Valid @RequestBody ProductWithCategoryRequestDTO dto){
        Product product=service.addProductWithCategory(dto);
        ProductResponseDTO res= mapper.toResponseDTO(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }
    @PostMapping("category/categorywithproduct")
    public ResponseEntity<Category> saveCategoryWithProducts(@RequestBody Category category){
        Category category1=service.saveCategoryWithProducts(category);
        return ResponseEntity.ok(category1);
    }
    @DeleteMapping("/categories/{categoryId}/products/{productId}")
    public ResponseEntity<String> removeProductFromCategory(@PathVariable Integer categoryId,@PathVariable Integer productId){
        service.removeProductFromCategory(categoryId,productId);
        return ResponseEntity.ok("product was removed from category");
    }
    @PutMapping("/products/update-two-stocks")
    public ResponseEntity<String> updateTwoProductStocks(
            @RequestBody StockUpdateRequestDTO request) {

        String result =
                service.updateTwoProductStocks(request);

        return ResponseEntity.ok(result);
    }


}
