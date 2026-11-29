package qzoxforge.com;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import qzoxforge.com.payment.PaymentService;
import qzoxforge.com.payment.UPIpayment;

@Configuration
@ComponentScan("qzoxforge.com")
public class AppConfig {
    @Bean
    public User CreateUser(){
        return new User("Balram",24);
    }

    @Bean
    public UPIpayment craeteUPIPAyment(){
        return new UPIpayment();
    }
    @Bean
    public OrderService craeteorderService(PaymentService paymentService){
        return new OrderService(paymentService);
    }

}
