package PasswordGenerator;

import java.util.Scanner;

public class PasswordGeneratorMain {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int length;
        System.out.println("Введите желаемую длину пароля (8 - 12 символов)");

        while (true) {
         length = in.nextInt();
         if (length >= 8 && length <= 12) { break; }
         System.out.println("Вы ввели некорректную длину пароля. Попробуйте еще раз.");
        }

        PasswordGenerator generator = new PasswordGenerator(length);
        String password = generator.Generate();
        System.out.printf("Сгенерированный пароль: %s\n", password);
    }
}
