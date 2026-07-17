package com.example.ElectroShop.service;

public interface PaymentGateway {
    boolean processPayment(double amount);
}
