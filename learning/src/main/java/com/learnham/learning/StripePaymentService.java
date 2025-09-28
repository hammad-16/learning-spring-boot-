package com.learnham.learning;

public class StripePaymentService implements PaymentService {
    @Override
    public void processPayment(double amount){
        System.out.println("This payment is being processed by Stripe");
        System.out.println("Amount:"+ amount);
    }

}
