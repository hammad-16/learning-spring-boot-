package com.learnham.learning;

public class PaypalPaymentService implements PaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("This payment is being processed by PayPal");
        System.out.println("Amount:"+ amount);
    }
    
}
