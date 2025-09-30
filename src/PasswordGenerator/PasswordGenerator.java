package PasswordGenerator;

import java.util.Random;

public class PasswordGenerator {
    public static final String UPPERCASE_LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String LOWERCASE_LETTERS = "abcdefghijklmnopqrstuvwxyz";
    public static final String DIGITS = "0123456789";
    public static final String SYMBOLS = "*@#$%&!";

    public static final char[] ALL_CHARS = (UPPERCASE_LETTERS + LOWERCASE_LETTERS + DIGITS + SYMBOLS).toCharArray();

    public final int length;

    public PasswordGenerator(int length) {
        this.length = length;
    }

    public String Generate() {
        char[] password = new char[this.length];

        for (int i = 0; i < this.length; i++) {
            password[i] = getRandomChar();
        }

        return new String(password);
    }

    private char getRandomChar() {
        int index = new Random().nextInt(ALL_CHARS.length);
        return ALL_CHARS[index];
    }
}
