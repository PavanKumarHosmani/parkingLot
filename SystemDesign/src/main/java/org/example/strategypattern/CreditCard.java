package org.example.strategypattern;

public class CreditCard implements PaymentStrategy {
@Override
    public void pay(int amount) {
        System.out.println("Credit Card Payment");
    }
}
