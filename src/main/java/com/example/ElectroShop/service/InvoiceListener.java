package com.example.ElectroShop.service;

import com.example.ElectroShop.event.OrderPlacedEvent;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class InvoiceListener {
    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleOrderPlaced(OrderPlacedEvent event) {
        System.out.println("[InvoiceListener - " + Thread.currentThread().getName() + "] Processing and sending invoice for order number: " + event.orderId() + "...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {

        }
        System.out.println("[InvoiceListener] Product invoice (" + event.productName() + ") was successfully sent to the customer without site downtime!");
    }
}
