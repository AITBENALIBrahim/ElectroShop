package com.example.ElectroShop.service;

import org.springframework.stereotype.Service;

@Service("paypalPayment")
public class PaypalPaymentService implements PaymentGateway {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("[PayPal Gateway] Transferring $" + amount + " via PayPal account...");
        return true;
    }
}
