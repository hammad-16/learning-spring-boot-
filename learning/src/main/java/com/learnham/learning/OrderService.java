package com.learnham.learning;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService paymentService;
   
    // public OrderService(PaymentService paymentService){ //constructor injection
    //     this.paymentService = paymentService;
    // }
    public void placeOrder(){
        paymentService.processPayment(100.0);
    }
     public void setPaymentService(PaymentService paymentService){
        this.paymentService = paymentService;
    }
}
