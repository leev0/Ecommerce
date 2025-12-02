package com.example.productservice.controller;

import com.example.productservice.forms.CreateProductForm;
import com.example.productservice.forms.UpdateStockForm;
import com.example.productservice.model.ProductModel;
import com.example.productservice.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Product API", description = "Endpoints for managing products")
@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // ----------------------------------------
    // GET ALL PRODUCTS - PUBLIC
    // ----------------------------------------
    @GetMapping("/api/products")
    @Operation(summary = "Get all products")
    public ResponseEntity<List<ProductModel>> getAllProducts() {
        List<ProductModel> productModelList = productService.getAllProducts();
        return ResponseEntity.ok(productModelList);
    }

    // ----------------------------------------
    // CREATE PRODUCT (SECURED)
    // ----------------------------------------
    @PostMapping("/api/products")
    @Operation(summary = "Create a new product")
    public ResponseEntity<ProductModel> createProduct(
            @Valid @RequestBody CreateProductForm createProductForm) {

        ProductModel productModel = productService.createProduct(createProductForm);
        return ResponseEntity.status(HttpStatus.CREATED).body(productModel);
    }

    // ----------------------------------------
    // UPDATE PRODUCT STOCK (SECURED)
    // ----------------------------------------
    @PutMapping("/api/products/{productId}/stock")
    @Operation(summary = "Update product stock")
    public ResponseEntity<ProductModel> updateProductStock(@PathVariable Long productId,
            @Valid @RequestBody UpdateStockForm updateStockForm) {

        ProductModel productModel = productService.updateStock(productId, updateStockForm);
        return ResponseEntity.ok(productModel);
    }

    @GetMapping("/api/products/{id}")
    @Operation(summary = "Get product by ID")
    public ResponseEntity<ProductModel> getProductById(@PathVariable Long id) {
        ProductModel productModel = productService.getProductById(id);
        return ResponseEntity.ok(productModel);
    }

    @DeleteMapping("/api/products/{productId}")
    @Operation(summary = "Delete a product")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.noContent().build();
    }
}
