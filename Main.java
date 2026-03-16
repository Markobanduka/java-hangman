import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;
import java.awt.Toolkit;

public class Main {
    private static String word = "";

    public static void main(String[] args) {

        try {
            List<String> fruits = Files.readAllLines(Paths.get("fruits.txt"));
            Random random = new Random();
            word = fruits.get(random.nextInt(fruits.size())).toLowerCase();
        } catch (IOException e) {
            System.out.println("Error reading fruits.txt");
            return;
        }

        char[] hidden = new char[word.length()];
        Arrays.fill(hidden, '_');

        Set<Character> guessed = new HashSet<>();
        Scanner scanner = new Scanner(System.in);
        int wrong = 0;

        System.out.println("Guess a fruit!");

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int timeLeft = 30;

            @Override
            public void run() {
                System.out.printf("\rTime left: " + timeLeft + "  ");
                timeLeft--;
                if (timeLeft == 0) {
                    System.out.println("\nTime's up!");
                    System.out.println("YOU LOST! Word was: " + word);
                    Toolkit.getDefaultToolkit().beep();
                    System.exit(0);
                }

            }

        };
        timer.schedule(task, 0, 1000);

        while (wrong < 6) {

            System.out.println("\nWord: " + String.valueOf(hidden));
            System.out.println("Guessed: " + guessed);

            System.out.print("Guess a letter: ");
            char guess = scanner.nextLine().toLowerCase().charAt(0);

            if (!guessed.add(guess)) {
                System.out.println("You already guessed that letter!");
                continue;
            }

            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    hidden[i] = guess;
                    found = true;
                }
            }

            if (!found)
                wrong++;

            if (!String.valueOf(hidden).contains("_")) {
                System.out.println("YOU WON!");
                System.exit(0);
                return;
            }
        }

        System.out.println("YOU LOST! Word was: " + word);
        scanner.close();
    }
}
