package com.revature.ecommerce;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
                ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        PaymentProcessor paymentService = (PaymentProcessor) context.getBean("paymentProcessor");
        paymentService.processPayment(150.00);
    }
}