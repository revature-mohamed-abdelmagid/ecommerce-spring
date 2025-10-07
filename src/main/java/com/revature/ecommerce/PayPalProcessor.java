package com.revature.ecommerce;

public class PayPalProcessor implements OnlinePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}
