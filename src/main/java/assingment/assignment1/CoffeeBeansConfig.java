package assingment.assignment1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.List;

@Configuration
@Scope("prototype")
public class CoffeeBeansConfig {

    @Bean
    public Coffee beanCoffee1() {
        Coffee coffee1 = new Coffee();
        coffee1.setCode(1);
        coffee1.setName("Mocha ");
        coffee1.setPrice(3.0);
        coffee1.setIsAvailable(true);
        return coffee1;
    }

    @Bean
    public Coffee beanCoffee2() {
        Coffee coffee2 = new Coffee();
        coffee2.setCode(2);
        coffee2.setName("Latte");
        coffee2.setPrice(4.0);
        coffee2.setIsAvailable(true);
        return coffee2;
    }

    @Bean
    public Coffee beanCoffee3() {
        Coffee coffee3 = new Coffee();
        coffee3.setCode(3);
        coffee3.setName("Cappuccino");
        coffee3.setPrice(1.0);
        coffee3.setIsAvailable(false);
        return coffee3;
    }

}
