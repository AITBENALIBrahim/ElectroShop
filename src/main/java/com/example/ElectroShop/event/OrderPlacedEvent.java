package com.example.ElectroShop.event;

public record OrderPlacedEvent(Long orderId, String productName, double totalAmount) {
}
