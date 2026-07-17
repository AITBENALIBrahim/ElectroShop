package com.example.ElectroShop.service;

import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    private int attempts = 0;

    @Retryable(retryFor = {RuntimeException.class}, maxAttempts = 3, backoff = @Backoff(2000))
    public void arrangeShipping(Long orderId) {
        attempts++;
        System.out.println("[ShippingService] Attempt number " + attempts + " to connect to the shipping company's server...");
        throw new RuntimeException("The delivery company's external server is not responding!");
    }

    @Recover
    public void recoverShippingFailure(RuntimeException e, Long orderId) {
        System.out.println("[Emergency Plan] All connection attempts failed. Reason:" + e.getMessage());
        attempts = 0;
    }
}
