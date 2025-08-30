import java.util.*;
import java.text.DecimalFormat;

    public class CurrencyConverter {

        // Currency exchange rates (relative to USD)
        private static final Map<String, Double> EXCHANGE_RATES = new HashMap<>();
        private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#,##0.00");

        static {
            // Initialize exchange rates (as of sample data)
            EXCHANGE_RATES.put("USD", 1.00);   // US Dollar
            EXCHANGE_RATES.put("EUR", 0.92);   // Euro
            EXCHANGE_RATES.put("GBP", 0.79);   // British Pound
            EXCHANGE_RATES.put("JPY", 150.25); // Japanese Yen
            EXCHANGE_RATES.put("CAD", 1.35);   // Canadian Dollar
            EXCHANGE_RATES.put("AUD", 1.53);   // Australian Dollar
            EXCHANGE_RATES.put("INR", 87.3);  // Indian Rupee
            EXCHANGE_RATES.put("CNY", 7.19);   // Chinese Yuan
            EXCHANGE_RATES.put("CHF", 0.88);   // Swiss Franc
            EXCHANGE_RATES.put("SGD", 1.35);   // Singapore Dollar
        }

        // Currency symbols for display
        private static final Map<String, String> CURRENCY_SYMBOLS = new HashMap<>();
        static {
            CURRENCY_SYMBOLS.put("USD", "$");
            CURRENCY_SYMBOLS.put("EUR", "€");
            CURRENCY_SYMBOLS.put("GBP", "£");
            CURRENCY_SYMBOLS.put("JPY", "¥");
            CURRENCY_SYMBOLS.put("CAD", "C$");
            CURRENCY_SYMBOLS.put("AUD", "A$");
            CURRENCY_SYMBOLS.put("INR", "₹");
            CURRENCY_SYMBOLS.put("CNY", "¥");
            CURRENCY_SYMBOLS.put("CHF", "CHF");
            CURRENCY_SYMBOLS.put("SGD", "S$");
        }

        // 1. Currency Selection Method
        public static String selectCurrency(Scanner scanner, String prompt) {
            System.out.println("\n" + prompt);
            System.out.println("Available currencies:");

            // Display available currencies in a formatted way
            int count = 0;
            for (String currency : EXCHANGE_RATES.keySet()) {
                String symbol = CURRENCY_SYMBOLS.getOrDefault(currency, "");
                System.out.printf("%-5s (%s)   ", currency, symbol);
                count++;
                if (count % 3 == 0) System.out.println();
            }
            System.out.println("\n");

            while (true) {
                System.out.print("Enter currency code (e.g., USD, EUR): ");
                String currencyCode = scanner.next().toUpperCase();

                if (EXCHANGE_RATES.containsKey(currencyCode)) {
                    return currencyCode;
                } else {
                    System.out.println("❌ Invalid currency code! Please choose from the list above.");
                }
            }
        }

        // 2. Display Currency Rate
        public static void displayExchangeRate(String fromCurrency, String toCurrency) {
            double rate = calculateExchangeRate(fromCurrency, toCurrency);
            String fromSymbol = CURRENCY_SYMBOLS.getOrDefault(fromCurrency, "");
            String toSymbol = CURRENCY_SYMBOLS.getOrDefault(toCurrency, "");

            System.out.printf("💱 Exchange Rate: 1 %s%s = %.4f %s%s\n",
                    fromSymbol, fromCurrency, rate, toSymbol, toCurrency);
        }

        // Helper method to calculate exchange rate
        private static double calculateExchangeRate(String fromCurrency, String toCurrency) {
            double fromRate = EXCHANGE_RATES.get(fromCurrency);
            double toRate = EXCHANGE_RATES.get(toCurrency);
            return toRate / fromRate;
        }

        // 3. Amount Input
        public static double getAmountInput(Scanner scanner) {
            while (true) {
                try {
                    System.out.print("\n💵 Enter amount to convert: ");
                    double amount = scanner.nextDouble();

                    if (amount <= 0) {
                        System.out.println("❌ Amount must be positive! Please try again.");
                        continue;
                    }

                    return amount;
                } catch (InputMismatchException e) {
                    System.out.println("❌ Invalid input! Please enter a valid number.");
                    scanner.next(); // Clear the invalid input
                }
            }
        }

        // 4. Currency Conversion
        public static double convertCurrency(double amount, String fromCurrency, String toCurrency) {
            double exchangeRate = calculateExchangeRate(fromCurrency, toCurrency);
            return amount * exchangeRate;
        }

        // 5. Display Result
        public static void displayResult(double originalAmount, double convertedAmount,
                                         String fromCurrency, String toCurrency) {
            String fromSymbol = CURRENCY_SYMBOLS.getOrDefault(fromCurrency, "");
            String toSymbol = CURRENCY_SYMBOLS.getOrDefault(toCurrency, "");

            System.out.println("\n" + "=".repeat(50));
            System.out.println("💰 CONVERSION RESULT");
            System.out.println("=".repeat(50));
            System.out.printf("%s%s %s = %s%s %s\n",
                    fromSymbol, DECIMAL_FORMAT.format(originalAmount), fromCurrency,
                    toSymbol, DECIMAL_FORMAT.format(convertedAmount), toCurrency);
            System.out.println("=".repeat(50));

            // Show the exchange rate used
            displayExchangeRate(fromCurrency, toCurrency);
        }

        // Main method with user interface
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("🎯 WELCOME TO CURRENCY CONVERTER");
            System.out.println("=".repeat(50));

            boolean continueConverting = true;

            while (continueConverting) {
                try {
                    // 1. Currency Selection - Source
                    String fromCurrency = selectCurrency(scanner, "Select SOURCE currency:");

                    // 1. Currency Selection - Target
                    String toCurrency = selectCurrency(scanner, "Select TARGET currency:");

                    // 2. Display current exchange rate
                    displayExchangeRate(fromCurrency, toCurrency);

                    // 3. Amount Input
                    double amount = getAmountInput(scanner);

                    // 4. Currency Conversion
                    double convertedAmount = convertCurrency(amount, fromCurrency, toCurrency);

                    // 5. Display Result
                    displayResult(amount, convertedAmount, fromCurrency, toCurrency);

                    // Ask if user wants to continue
                    System.out.print("\n🔄 Would you like to convert another amount? (yes/no): ");
                    String choice = scanner.next().toLowerCase();

                    if (!choice.equals("yes") && !choice.equals("y")) {
                        continueConverting = false;
                    }

                } catch (Exception e) {
                    System.out.println("❌ An error occurred: " + e.getMessage());
                    scanner.nextLine(); // Clear buffer
                }
            }

            System.out.println("\n🙏 Thank you for using Currency Converter!");
            System.out.println("✨ Have a great day!");
            scanner.close();
        }

        // Additional utility method to show all rates
        public static void displayAllRates(String baseCurrency) {
            if (!EXCHANGE_RATES.containsKey(baseCurrency)) {
                System.out.println("Invalid base currency!");
                return;
            }

            System.out.println("\n📊 Exchange Rates for " + baseCurrency + ":");
            System.out.println("-".repeat(40));

            for (Map.Entry<String, Double> entry : EXCHANGE_RATES.entrySet()) {
                if (!entry.getKey().equals(baseCurrency)) {
                    double rate = calculateExchangeRate(baseCurrency, entry.getKey());
                    System.out.printf("1 %s = %.4f %s\n", baseCurrency, rate, entry.getKey());
                }
            }
        }
    }

