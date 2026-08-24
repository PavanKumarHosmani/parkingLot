package org.example;

public interface PaymentStrategy {
    PaymentStatus pay(double amount);
}
