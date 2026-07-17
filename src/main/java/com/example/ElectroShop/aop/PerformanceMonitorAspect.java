package com.example.ElectroShop.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceMonitorAspect {
    @Around("execution(* com.example.ElectroShop.service.CheckoutService.buyProduct(..))")
    public Object monitorExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        System.out.println("[AOP Monitor] The purchase process has begun...");
        try {
            Object result = joinPoint.proceed();
            long timeTaken = System.currentTimeMillis() - startTime;
            System.out.println("[AOP Monitor] Function " + joinPoint.getSignature().getName() + " completed successfully. The operation took: " + timeTaken + " milliseconds.");
            return result;
        } catch (Throwable e) {
            long timeTaken = System.currentTimeMillis() - startTime;
            System.out.println("[AOP Monitor] Warning! Function " + joinPoint.getSignature().getName() + " failed after " + timeTaken + " milliseconds. Reason: " + e.getMessage());
            throw e;
        }
    }
}
