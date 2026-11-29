package qzoxforge.com.payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Component
//@Primary
public class CradPayment implements PaymentService{
    @Override
    public void PaymentDone(){
        System.out.println("Paying by Card");
    }
}
