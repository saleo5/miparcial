package edu.eci.arep;

import java.math.BigInteger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {
    @GetMapping("/catalan")
    public BigInteger catalan (@RequestParam int value){
        BigInteger result = MathApplication.catalan
    }
}
