package me.iamkhs.springelasticsearch;

import me.iamkhs.springelasticsearch.model.Product;
import me.iamkhs.springelasticsearch.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductService productService;

    public DataLoader(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void run(String... args) {
        List<Product> products = List.of(
            new Product("Apple iPhone 15", "Latest Apple smartphone", 1200.0, "Electronics", true),
            new Product("Samsung Galaxy S25", "New Samsung flagship", 1100.0, "Electronics", true),
            new Product("Dell XPS 15", "High performance laptop", 1800.0, "Computers", true),
            new Product("Nike Air Max", "Comfortable running shoes", 150.0, "Footwear", true),
            new Product("Coffee Maker", "Automatic drip coffee machine", 80.0, "Home Appliances", true)
        );

        productService.saveAll(products);

        System.out.println("Dummy products inserted into Elasticsearch!");
    }
}