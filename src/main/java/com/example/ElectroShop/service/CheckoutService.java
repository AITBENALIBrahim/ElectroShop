package com.example.ElectroShop.service;

import com.example.ElectroShop.event.OrderPlacedEvent;
import com.example.ElectroShop.model.Order;
import com.example.ElectroShop.model.Product;
import com.example.ElectroShop.repository.OrderRepository;
import com.example.ElectroShop.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CheckoutService {
    private final PaymentGateway paymentGateway;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final ShippingService shippingService;
    private final ApplicationEventPublisher eventPublisher;
    private final int discountRate;


    public CheckoutService(@Qualifier("visaPayment") PaymentGateway paymentGateway,
                           ProductRepository productRepository,
                           OrderRepository orderRepository,
                           ShippingService shippingService,
                           ApplicationEventPublisher eventPublisher,
                           @Value("${store.discount-rate}") int discountRate) {
        this.paymentGateway = paymentGateway;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.shippingService = shippingService;
        this.eventPublisher = eventPublisher;
        this.discountRate = discountRate;
    }

    @PostConstruct
    public void openStore() {
        System.out.println("[Lifecycle - PostConstruct] Payment service is now ready to receive orders! Discount applied: " + discountRate + "%");
    }

    @PreDestroy
    public void closeStore() {
        System.out.println("[Lifecycle - PreDestroy] Store closing. Daily accounting records are being securely saved...");
    }

    @Cacheable(value = "products", key = "#productId")
    public Product getProduct(Long productId){
        System.out.println("[Database] Retrieving the product from the database...");
        return productRepository.findById(productId).orElse(null);
    }

    @Transactional
    @ConcurrencyLimit(1)
    public void buyProduct(Long productId, int quantity) {
        Product product = getProduct(productId);
        if (product != null) {
            if (product.getStockQuantity() > quantity) {
                double total = (product.getPrice() * quantity);
                double discountedTotal = total - (total * (discountRate / 100.0));
                System.out.println("[Checkout] Attempting to buy " + quantity + " of " + product.getName());
                boolean isPaid = paymentGateway.processPayment(discountedTotal);
                if (isPaid) {
                    Order newOrder = new Order(product.getId(), quantity, discountedTotal, "COMPLETED");
                    orderRepository.save(newOrder);
                    product.setStockQuantity(product.getStockQuantity() - quantity);
                    productRepository.save(product);
                    System.out.println("[Checkout] Order completed successfully! Final price after discount: $" + discountedTotal);
                    eventPublisher.publishEvent(new OrderPlacedEvent(newOrder.getId(), product.getName(), discountedTotal));
                    shippingService.arrangeShipping(newOrder.getId());
                } else {
                    System.out.println("[Checkout] Payment failed!");
                }
            } else {
                System.out.println("[Checkout] The quantity in stock not enough!");
            }
        } else {
            System.out.println("[Checkout] Product not found!");
        }
    }
}
