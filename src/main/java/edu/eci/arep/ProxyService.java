package edu.eci.arep;

import org.springframework.stereotype.Service;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.http.HttpClient;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@Service
public class ProxyService {
    private final String  serverURL1;
    private final String serverURL2;
    
    public ProxyService {
        String h1 = getEnv("SERVER1_HOST", "localhost");
        String p1 = getEnv("SERVER1_PORT", "8081");
        String h2 = getEnv("SERVER2_HOST", "localhost");
        String p2 =getEnv("SERVER2_PORT", "8082");

        this.serverURL1 = "http://" + h1 + ":" + p1;
        this.serverURL2 = "http://" + h2 + ":" + p2;

        System.out.println("Servidor activo configurado en:" + serverURL1);
        System.out.println("Servidor activo configurado en:" + serverURL2); 
    }

    public String getEnv(String nombre, String valordeterminado){
        String val = System.getenv(name);
        return (val != null && !val.isEmpty() );
    }

    public String forward(String patch){
        try {
            return call(serverURL1 + patch);
        } catch (Exception e1) {
            System.out.println("x Activo caido");
            try{
                return call(serverURL2 +patch);
            } catch (Exception e2){
                return "{\"error\":\"ambos servers caidos\"}";
            }
        }        
    }
    private String call(String usrStr){
        URL url = new URL(usrStr);
        HttpURLConnection con = (HttpURLConnection)url.openConnection();
        con.setRequestMethod("GET");
        con.setConnectTimeout(3000);
        con.setReadTimeout(3000);

        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
        StringBuffer sb = bufferstring = new StringBuffer();
        String line;
        while (line = reader.readLine() != null) sb.append(line);
        reader.close();
        return sb.toString();
    }

}
