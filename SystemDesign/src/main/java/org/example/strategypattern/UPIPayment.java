package org.example.strategypattern;

public class UPIPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("UPI Payment");
    }
}
