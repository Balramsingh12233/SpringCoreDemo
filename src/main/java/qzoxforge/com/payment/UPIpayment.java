package qzoxforge.com.payment;

import org.springframework.stereotype.Component;

//@Component
public class UPIpayment implements PaymentService{
    @Override
    public void PaymentDone(){
        System.out.println("Paying by UPI");
    }
}
