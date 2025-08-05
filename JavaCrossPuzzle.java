import java.util.*;
class Word {
    String word;
    String clue;
    int row, col;
    boolean isAcross;

    public Word(String word, String clue, int row, int col, boolean isAcross) {
        this.word = word;
        this.clue = clue;
        this.row = row;
        this.col = col;
        this.isAcross = isAcross;
    }
}

public class JavaCrossPuzzle {
    static final int SIZE = 10;
    static char[][] grid = new char[SIZE][SIZE];
    static List<Word> words = new ArrayList<>();

    public static void main(String[] args) {
        for (char[] row : grid) Arrays.fill(row, '.');

        // Add some words
        words.add(new Word("CLASS", "Blueprint for objects", 0, 0, true));
        words.add(new Word("MAIN", "Entry point method", 2, 0, true));
        words.add(new Word("JAVA", "The language you're using", 0, 2, false));

        // Fill the grid
        for (Word w : words) {
            for (int i = 0; i < w.word.length(); i++) {
                if (w.isAcross)
                    grid[w.row][w.col + i] = w.word.charAt(i);
                else
                    grid[w.row + i][w.col] = w.word.charAt(i);
            }
        }

        printGrid();
        printClues();
    }

    static void printGrid() {
        for (char[] row : grid) {
            for (char c : row)
                System.out.print(c + " ");
            System.out.println();
        }
    }

    static void printClues() {
        System.out.println("\nClues:");
        for (int i = 0; i < words.size(); i++) {
            Word w = words.get(i);
            System.out.println((i + 1) + ". " + (w.isAcross ? "Across" : "Down") + ": " + w.clue);
        }
    }
}
