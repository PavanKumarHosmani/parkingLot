package org.example;

import org.example.strategypattern.PaymentContext;
import org.example.strategypattern.UPIPayment;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PaymentContext paymentContext;
        paymentContext=new PaymentContext(new UPIPayment());
        paymentContext.makePayment(100);
    }
}