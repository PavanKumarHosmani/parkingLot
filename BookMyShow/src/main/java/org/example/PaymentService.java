package org.example;

import java.math.BigDecimal;

public class PaymentService {
    private PaymentStrategy paymentStrategy;
    public PaymentService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    public void processpayment(BigDecimal amount) {
        paymentStrategy.pay(amount);
    }
}
