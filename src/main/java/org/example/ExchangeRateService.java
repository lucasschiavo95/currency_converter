package org.example;

import java.io.InputStreamReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ExchangeRateService {
    private final String apiKey;
    private final String baseUrl = "https://v6.exchangerate-api.com/v6";

    public ExchangeRateService(String apiKey) {
        this.apiKey = apiKey;
    }

    public double getExchangeRate(String fromCurrency, String toCurrency) throws IOException {
        String urlStr = String.format("%s/%s/latest/%s", baseUrl, apiKey, fromCurrency);
        URL url = new URL(urlStr);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        try (InputStreamReader reader = new InputStreamReader(connection.getInputStream())) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

            String result = json.get("result").getAsString();
            if (!"success".equals(result)) {
                throw new IOException("Erro na API: " + result);
            }

            JsonObject conversionRates = json.getAsJsonObject("conversion_rates");
            return conversionRates.get(toCurrency).getAsDouble();
        }
    }

    public double convert(String fromCurrency, String toCurrency, double amount) throws IOException {
        double rate = getExchangeRate(fromCurrency, toCurrency);
        return amount * rate;
    }
}
