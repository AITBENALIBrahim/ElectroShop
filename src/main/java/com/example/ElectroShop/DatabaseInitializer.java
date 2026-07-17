package com.example.ElectroShop;

import com.example.ElectroShop.model.Product;
import com.example.ElectroShop.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(2)
public class DatabaseInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DatabaseInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("[Database] Store shelves are stocked with products...");

        List<Product> initialProducts = List.of(
                new Product(null, "ESP32 Microcontroller", 12.50, 100, "Microcontrollers"),
                new Product(null, "DHT22 Temperature Sensor", 4.30, 250, "Sensors"),
                new Product(null, "Raspberry Pi 5", 85.00, 20, "Computers")
        );

        productRepository.saveAll(initialProducts);

        System.out.println("[Database] " + productRepository.count() + " products have been added successfully!");
    }
}
