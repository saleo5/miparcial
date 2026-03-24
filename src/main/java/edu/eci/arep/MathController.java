package edu.eci.arep;

import java.math.BigInteger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.math.BigInteger;
import java.util.list;

@RestController
public class MathController {


    @GetMapping("/catalan")
    public String catalan (@RequestParam int value){
        if (value <0){
            return "{\"error\":El valor debe ser un entero no negativo\"}";
        }
        List<BigInteger> result =MathApplication.catalan(value);
        String output = result.toString().replace("[","").replace("]","");
        return "{\"operation\":\"Secuencia de catalan\","+ "\"input\":"+ value + "," + "\"output\":\"" + output + "\"}";
    }
}
