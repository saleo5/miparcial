package main.java.edu.eci.arep;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.eci.arep.MathApplication;
import edu.eci.arep.ProxyService;

import java.math.BigInteger;
import java.util.List;
import java.util.list;

@RestController
@RequestMapping("/proxy")
public class ProxyController {
    
    @Autowired
    private ProxyService proxyService;

    @GetMapping("/catalan")
    public String catalan(@RequestParam int value) {
        return proxyService.forward("/catalan?value=" + value);
    }

}

