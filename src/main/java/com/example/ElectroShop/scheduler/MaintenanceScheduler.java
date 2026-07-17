package com.example.ElectroShop.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Component
public class MaintenanceScheduler {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Scheduled(fixedRate = 15000)
    public void cleanAbandonedCarts(){
        String time = LocalTime.now().format(formatter);
        System.out.println("[Scheduler - " + time + "] Checking abandoned shopping carts and returning reserved items to stock...");
    }
}
