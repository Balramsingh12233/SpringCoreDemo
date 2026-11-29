package qzoxforge.com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import qzoxforge.com.payment.PaymentService;

//@Component
public class OrderService {
    private final PaymentService paymentService;

    //@Autowired
    public OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }
    public void OrderDone(){
        paymentService.PaymentDone();
        System.out.println("Order Placed");

    }
}
