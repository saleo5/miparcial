package edu.eci.arep;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringbootApplications;
import java.util.list;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.math.BigInteger;

@SpringbootApplication
public class MathApplication{
    public static void  main(String[]args) {
        SpringApplication.run(MathApplication.class, args);
    }

    public static List<BigInteger> catalan(int n){
        List<BigInteger> dp = new ArrayList<>();
        dp.add(BigInteger.ONE);
        for (int i=1; i <= n; i++){
            BigInteger ci = BigInteger.ZERO;
            for (int j = 0; j<i; j++){
                ci = ci.add(dp.get(j)).multiply(dp.get(i-1-j));
            }
        dp.add(ci);    
        }
        return dp;
    }
}
