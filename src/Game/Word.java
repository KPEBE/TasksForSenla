package Game;

import java.util.ArrayList;

public class Word {
    public final ArrayList<Character> word;
    public final int wordLength;
    private final ArrayList<Character> letters;


    Word(String word) {
        this.word = new ArrayList<Character>();
        for (char l : word.toCharArray()) {
            this.word.add(l);
        }

        this.wordLength = word.length();
        this.letters = new ArrayList<Character>();
    }

    public String KnewWorld() {
        char[] knewWorld = new char[this.wordLength];

        for (int i = 0; i < this.wordLength; i++) {
            char l = this.word.get(i);
            knewWorld[i] = this.letters.contains(l) ? l : '_';
        }

        return new String(knewWorld);
    }

    public String AllWord() {
        char[] word = new char[this.wordLength];

        for (int i = 0; i < this.wordLength; i++) {
            word[i] = this.word.get(i);
        }

        return new String(word);
    }

    public boolean KnowAllWorld() {
        for ( char l : this.word ) {
            if (!this.letters.contains(l)) {
                return false;
            }
        }

        return true;
    }

    public void PrintKnewWorld() {
        System.out.printf("Слово: %s\n", this.KnewWorld());
    }

    public boolean AlreadyKnew(char letter) {
        char lowerLetter = Character.toLowerCase(letter);
        return this.letters.contains(lowerLetter);
    }

    public boolean HasLetter(char letter) {
        char lowerLetter = Character.toLowerCase(letter);
        return this.word.contains(lowerLetter);
    }

    public void AddLetter(char letter) {
        char lowerLetter = Character.toLowerCase(letter);
        if (this.letters.contains(lowerLetter)) { return; }

        this.letters.add(lowerLetter);
    }
}