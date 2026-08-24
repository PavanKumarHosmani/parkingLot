package org.example;

public class UPI implements PaymentStrategy {
@Override
        public PaymentStatus pay(double amount) {
            System.out.println("Paid using UPI amount "+amount);
            return PaymentStatus.SUCCESS;
        }
}
