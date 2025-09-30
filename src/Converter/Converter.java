package Converter;

import java.util.HashMap;
import java.util.Map;

public class Converter {
    public static final Map<String, Float> EXCHANGE_VALUES = Map.of(
            "USD", 0.012f,
            "EUR", 0.01f,
            "BYN", 0.04f,
            "EGP", 0.58f,
            "ILS", 0.04f
    );

    public Map<String, Float> Convert(float amount) {
        Map<String, Float> converted = new HashMap<>();

        for (Map.Entry<String, Float> entry : EXCHANGE_VALUES.entrySet()) {
            converted.put(entry.getKey(), amount * entry.getValue());
        }

        return converted;
    }

    public Map<String, Float> ConvertWithPrint(float amount) {
        Map<String, Float> converted = Convert(amount);

        for (Map.Entry<String, Float> entry : converted.entrySet()) {
            System.out.printf("%s: %s\n", entry.getKey(), entry.getValue());
        }

        return converted;
    }
}
