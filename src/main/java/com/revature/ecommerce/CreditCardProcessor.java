package com.revature.ecommerce;

public class CreditCardProcessor implements OnlinePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}
