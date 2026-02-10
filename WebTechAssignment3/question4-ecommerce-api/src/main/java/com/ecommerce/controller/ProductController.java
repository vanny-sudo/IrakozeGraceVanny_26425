package com.ecommerce.controller;

import com.ecommerce.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for E-Commerce Product Management
 * Handles all product-related API endpoints with advanced filtering
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    // In-memory storage for products
    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    // Constructor - Initialize with sample data (10+ products)
    public ProductController() {
        // Electronics
        products.add(new Product(nextId++, "iPhone 15 Pro", "Latest Apple smartphone with A17 chip", 999.99, "Electronics", 50, "Apple"));
        products.add(new Product(nextId++, "Samsung Galaxy S24", "Flagship Android smartphone", 899.99, "Electronics", 30, "Samsung"));
        products.add(new Product(nextId++, "MacBook Pro M3", "14-inch laptop with M3 chip", 1999.99, "Electronics", 15, "Apple"));
        
        // Clothing
        products.add(new Product(nextId++, "Nike Air Max", "Comfortable running shoes", 129.99, "Clothing", 100, "Nike"));
        products.add(new Product(nextId++, "Adidas T-Shirt", "Cotton sports t-shirt", 29.99, "Clothing", 200, "Adidas"));
        products.add(new Product(nextId++, "Levi's Jeans", "Classic 501 denim jeans", 79.99, "Clothing", 75, "Levi's"));
        
        // Home & Kitchen
        products.add(new Product(nextId++, "Dyson Vacuum", "Cordless stick vacuum cleaner", 499.99, "Home", 20, "Dyson"));
        products.add(new Product(nextId++, "KitchenAid Mixer", "Stand mixer with multiple attachments", 399.99, "Home", 25, "KitchenAid"));
        
        // Books
        products.add(new Product(nextId++, "Clean Code Book", "Software engineering best practices", 42.99, "Books", 0, "Pearson"));
        products.add(new Product(nextId++, "Spring Boot Guide", "Complete guide to Spring Boot development", 54.99, "Books", 40, "O'Reilly"));
        
        // Sports
        products.add(new Product(nextId++, "Yoga Mat", "Non-slip exercise mat", 34.99, "Sports", 150, "Gaiam"));
    }

    /**
     * GET /api/products - Get all products with optional pagination
     * @param page Page number (optional, default 0)
     * @param limit Items per page (optional, default 10)
     * @return List of products
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int limit) {
        
        // Calculate pagination
        int start = page * limit;
        int end = Math.min(start + limit, products.size());
        
        // Return empty list if start is beyond size
        if (start >= products.size()) {
            return ResponseEntity.ok(new ArrayList<>());
        }
        
        List<Product> paginatedProducts = products.subList(start, end);
        return ResponseEntity.ok(paginatedProducts);
    }

    /**
     * GET /api/products/{productId} - Get product details
     * @param productId Product ID
     * @return Product or 404 if not found
     */
    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {
        Optional<Product> product = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        
        return product.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/products/category/{category} - Get products by category
     * @param category Category name
     * @return List of products in the category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> filteredProducts = products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .toList();
        
        return ResponseEntity.ok(filteredProducts);
    }

    /**
     * GET /api/products/brand/{brand} - Get products by brand
     * @param brand Brand name
     * @return List of products from the brand
     */
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getProductsByBrand(@PathVariable String brand) {
        List<Product> filteredProducts = products.stream()
                .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                .toList();
        
        return ResponseEntity.ok(filteredProducts);
    }

    /**
     * GET /api/products/search?keyword={keyword} - Search products by keyword
     * @param keyword Keyword to search in name or description
     * @return List of matching products
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> matchingProducts = products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                           p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
        
        return ResponseEntity.ok(matchingProducts);
    }

    /**
     * GET /api/products/price-range?min={min}&max={max} - Get products within price range
     * @param min Minimum price
     * @param max Maximum price
     * @return List of products in the price range
     */
    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        
        List<Product> filteredProducts = products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .toList();
        
        return ResponseEntity.ok(filteredProducts);
    }

    /**
     * GET /api/products/in-stock - Get products with stock > 0
     * @return List of in-stock products
     */
    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> getInStockProducts() {
        List<Product> inStockProducts = products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .toList();
        
        return ResponseEntity.ok(inStockProducts);
    }

    /**
     * POST /api/products - Add new product
     * @param product Product object from request body
     * @return Created product with 201 status
     */
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        product.setProductId(nextId++);
        products.add(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    /**
     * PUT /api/products/{productId} - Update product details
     * @param productId Product ID to update
     * @param updatedProduct Updated product information
     * @return Updated product or 404 if not found
     */
    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId,
                                                 @RequestBody Product updatedProduct) {
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setName(updatedProduct.getName());
            product.setDescription(updatedProduct.getDescription());
            product.setPrice(updatedProduct.getPrice());
            product.setCategory(updatedProduct.getCategory());
            product.setStockQuantity(updatedProduct.getStockQuantity());
            product.setBrand(updatedProduct.getBrand());
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * PATCH /api/products/{productId}/stock?quantity={quantity} - Update stock quantity
     * @param productId Product ID
     * @param quantity New stock quantity
     * @return Updated product or 404 if not found
     */
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId,
                                               @RequestParam int quantity) {
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setStockQuantity(quantity);
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/products/{productId} - Delete product
     * @param productId Product ID to delete
     * @return 204 No Content if successful, 404 if not found
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
        
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}