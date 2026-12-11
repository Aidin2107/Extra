import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] words = {"JAVA", "ROBOT", "COMPUTER", "ENGINEER", "PROGRAM"};
        String word = words[new Random().nextInt(words.length)];
        if (args.length > 0) word = args[0];

        boolean[] revealed = new boolean[word.length()];
        String used = " ";
        int attempts = 6;
        int score = 0;
        Scanner scanner = new Scanner(System.in);

        while (attempts > 0 && score < word.length() * 10) {
            System.out.print("\nWord: ");
            for (int i = 0; i < word.length(); i++) {
                System.out.print(revealed[i] ? word.charAt(i) + " " : "_ ");
            }
            System.out.println("\nScore: " + score + " | Attempts: " + attempts);
            System.out.print("Guess: ");
            String guess = scanner.nextLine().trim();

            // valid: one letter or a full word
            if (!guess.matches("[A-Z]+") || (guess.length() != 1 && guess.length() != word.length())) {
                System.out.println("Invalid input.");
                continue;
            }
            if (used.contains(" " + guess + " ")) {
                System.out.println("Already tried.");
                continue;
            }
            used += guess + " ";

            boolean correct = false;
            for (int i = 0; i < word.length(); i++) {
                if (guess.equals(word) || guess.equals("" + word.charAt(i))) {
                    correct = true;
                    if (!revealed[i]) {
                        revealed[i] = true;
                        score += 10;
                    }
                }
            }
            if (!correct) attempts--;
        }

        System.out.println(attempts > 0 ? "\nYou win!" : "\nYou lose!");
        System.out.println("Word: " + word + " | Score: " + score);
    }
}

