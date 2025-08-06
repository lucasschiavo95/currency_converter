package org.example;

import io.github.cdimascio.dotenv.Dotenv;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();
        String apiKey = dotenv.get("EXCHANGE_RATE_API_KEY");

        if (apiKey == null || apiKey.isEmpty()) {
            System.err.println("Erro: API Key não encontrada. Verifique seu arquivo .env");
            return;
        }

        ExchangeRateService service = new ExchangeRateService(apiKey);
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CONVERSOR DE MOEDAS ===");

        try {
            System.out.print("Moeda de origem (ex: USD): ");
            String from = scanner.nextLine().toUpperCase();

            System.out.print("Moeda de destino (ex: BRL): ");
            String to = scanner.nextLine().toUpperCase();

            System.out.print("Valor a converter: ");
            double amount = Double.parseDouble(scanner.nextLine());

            double converted = service.convert(from, to, amount);
            System.out.printf("%.2f %s = %.2f %s\n", amount, from, converted, to);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
