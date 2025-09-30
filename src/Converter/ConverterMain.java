package Converter;

import java.util.Locale;
import java.util.Scanner;

public class ConverterMain {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in).useLocale(Locale.US);
        Converter converter = new Converter();

        while (true) {
            System.out.println("Введите сумму для конвертации (в рублях)");
            float amount = in.nextFloat();
            if (amount <= 0) {
                System.out.println("Вы ввели некорректную сумму. Введите сумму больше нуля.");
                continue;
            }

            System.out.printf("Для вашей суммы (%s руб.) следующие курсы:\n", amount);
            converter.ConvertWithPrint(amount);
        }
    }
}
