package com.example.ElectroShop.service;

import org.springframework.stereotype.Service;

@Service("visaPayment")
public class VisaPaymentService implements PaymentGateway{
    @Override
    public boolean processPayment(double amount) {
        System.out.println("[Visa Gateway] A sum of $" + amount + " is being withdrawn from the customer's card...");
        return true;
    }
}
