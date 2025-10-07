package com.revature.ecommerce;

public class PaymentProcessor {
    private OnlinePayment paymentMethod;


    public PaymentProcessor() {}

    public void setPaymentMethod(OnlinePayment paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment(double amount) {
        paymentMethod.pay(amount);
    }

}
