package com.example.productservice.service;

import com.example.productservice.entity.Product;
import com.example.productservice.forms.CreateProductForm;
import com.example.productservice.forms.UpdateStockForm;
import com.example.productservice.model.ProductModel;
import com.example.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @CacheEvict(value = "products", allEntries = true)
    public ProductModel createProduct(CreateProductForm createProductForm) {
        Product product = Product.builder()
                .name(createProductForm.getName())
                .description(createProductForm.getDescription())
                .price(createProductForm.getPrice())
                .stock(createProductForm.getStock())
                .category(createProductForm.getCategory())
                .build();

        Product saved = productRepository.save(product);
        return toModel(saved);
    }

    @Cacheable(value = "products")
    public List<ProductModel> getAllProducts() {
        List<Product> products = productRepository.findAll();

        // Using Collections & Streams
        return products.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }

    @CacheEvict(value = "products", allEntries = true)
    public ProductModel updateStock(Long id, UpdateStockForm updateStockForm) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setStock(updateStockForm.getStock());
        Product saved = productRepository.save(product);
        return toModel(saved);
    }

    public ProductModel getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        return toModel(product);
    }

    @CacheEvict(value = "products", allEntries = true)
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product with ID " + id + " does not exist"));

        productRepository.deleteById(id);
    }

    private ProductModel toModel(Product product) {
        return ProductModel.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .category(product.getCategory())
                .build();
    }
}
