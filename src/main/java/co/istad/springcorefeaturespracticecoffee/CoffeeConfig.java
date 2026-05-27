package co.istad.springcorefeaturespracticecoffee;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class CoffeeConfig {

    @Bean
    public Coffee coffee1() {
        return new Coffee(
                "C001",
                "Americano",
                2.50,
                true
        );
    }

    @Bean
    public Coffee coffee2() {
        return new Coffee(
                "C002",
                "Latte",
                3.50,
                true
        );
    }

    @Bean
    public Coffee coffee3() {
        return new Coffee(
                "C003",
                "Mocha",
                4.00,
                false
        );
    }

    @Bean
    public ArrayList<Coffee> coffeeList(
            Coffee coffee1,
            Coffee coffee2,
            Coffee coffee3
    ) {

        ArrayList<Coffee> coffees = new ArrayList<>();

        coffees.add(coffee1);
        coffees.add(coffee2);
        coffees.add(coffee3);

        return coffees;
    }
}
