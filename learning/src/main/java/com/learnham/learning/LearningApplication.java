package com.learnham.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LearningApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LearningApplication.class, args);
		context.getBean(OrderService.class);
		var orderService = new OrderService();
		// orderService.setPaymentService(new PaypalPaymentService());
		orderService.placeOrder();
	}
 
}
