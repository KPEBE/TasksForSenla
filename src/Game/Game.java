package Game;

import java.util.*;

public class Game {
    final static String[] WORDS = new String[] {
            "озеро",
            "слово",
            "осень",
            "сумма",
            "альпы",
            "обвал",
            "апатия",
            "мандарин",
            "личность",
    };

    private final Word word;
    private final Scanner in;
    private int tries;

    public Game() {
        String randomWord = getRandomWord();
        this.word = new Word(randomWord);
        this.in = new Scanner(System.in);
        this.tries = word.wordLength * 2;
    }

    public void Run() {
        System.out.printf("Загадано слово из %d букв\n", this.word.wordLength);
        System.out.printf("У вас %d попыток угадать слово\n", this.tries);

        while (this.tries > 0 && !this.word.KnowAllWorld()) {
            char letter = inputLetter();
            if (this.word.AlreadyKnew(letter)) {
                System.out.println("Вы уже угадали эту букву");
                continue;
            }

            if (this.word.HasLetter(letter)) {
                this.word.AddLetter(letter);
                System.out.println("Вы угадали букву!");
                this.word.PrintKnewWorld();
                continue;
            }

            System.out.println("Вы не угадали букву! Попробуйте ещё раз");
            this.tries--;
            this.printTries();
            this.word.PrintKnewWorld();
        }

        if (this.tries == 0) {
            System.out.println("Вам не удалось угадать слово. Попробуйте в другой раз");
            System.out.printf("Загаданное слово: %s\n", this.word.AllWord());
        } else if (this.word.KnowAllWorld()) {
            System.out.println("Поздравляю, вы угадали всё слово!");
            this.word.PrintKnewWorld();
        }
    }

    public void Close() {
        this.in.close();
    }

    private void printTries() {
        System.out.printf("У вас есть %d попыток\n", this.tries);
    }

    private String getRandomWord() {
        int index = new Random().nextInt(WORDS.length);
        return WORDS[index];
    }

    private char inputLetter() {
        while (true) {
            System.out.println("Введите букву: ");
            String input = this.in.next().trim();

            if (input.length() == 1) {
                char letter = input.charAt(0);
                if (Character.isLetter(letter)) {
                    return Character.toLowerCase(letter);
                }
            }

            System.out.println("Ошибка: введите одну букву!");
        }
    }
}

