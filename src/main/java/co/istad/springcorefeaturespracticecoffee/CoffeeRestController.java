package co.istad.springcorefeaturespracticecoffee;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/v1/coffees")
public class CoffeeRestController {

//    private final CoffeeRepository coffeeRepository;
//
//    public CoffeeRestController(CoffeeRepository coffeeRepository) {
//        this.coffeeRepository = coffeeRepository;
//    }

    private final ArrayList<Coffee> coffees;

    public CoffeeRestController(ArrayList<Coffee> coffees) {
        this.coffees = coffees;
    }

    @GetMapping("")
    public Map<String, Object> getAllCoffees() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Get Coffee successfully!");
        response.put("status_code", HttpStatus.OK.value());
        response.put("payload", coffees);
        return response;
    }
}
