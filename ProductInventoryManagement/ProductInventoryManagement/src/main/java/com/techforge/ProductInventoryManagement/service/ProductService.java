
package com.techforge.ProductInventoryManagement.service;

import com.techforge.ProductInventoryManagement.entity.Product;
import com.techforge.ProductInventoryManagement.repository.ProductRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Add Product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Get Product By ID
    public Product getProductById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Product
    public Product updateProduct(Long id, Product product) {

        Product existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found with ID: " + id));

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setActive(product.isActive());

        return repository.save(existingProduct);
    }

    // Delete Product
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    // Search Products By Category
    public List<Product> getProductsByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }
}
