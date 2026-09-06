package org.example;

import java.math.BigDecimal;

public class UPIPayment implements PaymentStrategy {
    @Override
    public boolean pay(BigDecimal amount) {
        System.out.println("Paying " + amount);
        return true;
    }
}
