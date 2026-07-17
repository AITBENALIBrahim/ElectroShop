package com.example.ElectroShop;

import com.example.ElectroShop.service.CheckoutService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StoreBannerLogger implements CommandLineRunner {
    private final CheckoutService checkoutService;

    @Value("${store.name}")
    private String storeName;

    @Value("${store.discount-rate}")
    private int discountRate;

    @Value("${store.description}")
    private String storeDescription;

    @Value("${spring.profiles.active}")
    private String activeProfile;

    public StoreBannerLogger(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostConstruct
    public void init() {
        System.out.println("[Lifecycle] Store settings successfully loaded for the environment: " + activeProfile.toUpperCase());
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n==================================================");
        System.out.println("Welcome to " + storeName);
        System.out.println("Description: " + storeDescription);
        System.out.println("Today's Special Discount: " + discountRate + "% OFF!");
        System.out.println("Virtual Threads Enabled: " + Thread.currentThread().isVirtual());
        System.out.println("==================================================\n");

        /*System.out.println("Simulation: A customer purchases 2 ESP32 microcontrollers (which have ID number 1)...");
        checkoutService.buyProduct(1L,2);*/
    }
}
