package org.example;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
public class BorsaServisi {
    private static final String API_KEY = "6DMP92QANLCD2661";

    public Hisse hisseGetir(String sembol){
        String url =  "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol=" + sembol + "&apikey=" + API_KEY;
        HttpClient istemci = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        try{
            HttpResponse<String> cevap = istemci.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("🔍 API'den Gelen Ham Cevap: " + cevap.body());
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(cevap.body());

            JsonNode veri = root.get("Global Quote");

            if(veri != null&&!veri.isEmpty()){
                String gelensembol = veri.get("01. symbol").asText();
                double gelenfiyat = veri.get("05. price").asDouble();
                System.out.println("API'den Gelen Ham Veri (" + sembol + "): $" + gelenfiyat);
                return new Hisse(sembol,gelenfiyat,gelensembol);
            }else{
                System.out.println("Hisse bulunamadı");
                return null;
            }
        }
        catch (Exception e){
            e.printStackTrace();
            return null;
        }

    }

}
