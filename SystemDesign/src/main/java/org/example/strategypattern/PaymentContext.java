package org.example.strategypattern;

public class PaymentContext {
    private PaymentStrategy paymentStrategy;
    public PaymentContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    public void makePayment(int amount) {
        paymentStrategy.pay(amount);
    }
}
