package com.basics.springai.Tools;

import java.util.Optional;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import com.basics.springai.Entity.Product;
import com.basics.springai.Repository.ProductRepository;

@Component
public class ProductTool {
    private final ProductRepository productRepository;
    
    public ProductTool(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Tool(description = "Looks up a product using its unique productName and returns the corresponding product details. For example, use productName Laptop to retrieve the product.")
    public String productLookUpTool(@ToolParam(description = "The productName of the product to look up") String productName) {
        // Simulate looking up a product by its name
        Optional<Product> productOpt = Optional.ofNullable(productRepository.getProductByName(productName));
        return productOpt
                .map(product -> String.format(
                        "Product %s: Price: %.2f, Stock: %d",
                        product.getName(),
                        product.getPrice(),
                        product.isInStock() ? "In Stock" : "Out of Stock"))
                .orElse("Product not found with Name: " + productName);
    }

}
