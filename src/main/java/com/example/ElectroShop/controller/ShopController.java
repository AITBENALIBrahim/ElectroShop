package com.example.ElectroShop.controller;

import com.example.ElectroShop.service.CheckoutService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShopController {
    private final CheckoutService checkoutService;

    public ShopController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @GetMapping("/api/buy")
    public String buy(@RequestParam Long id, @RequestParam int qty){
        boolean isVirtual = Thread.currentThread().isVirtual();
        System.out.println("[Web Request] Request received. Is the thread fake?" + isVirtual);
        checkoutService.buyProduct(id, qty);
        return "Purchase processed! Check terminal. (Virtual Thread: " + isVirtual + ")";
    }
}
