import javax.swing.*;
import java.util.Random;

public class GuessingGame {

    public static void main(String[] args) {

        Random random = new Random();
        int number = random.nextInt(100) + 1;
        int attempts = 0;

        while (true) {

            String input = JOptionPane.showInputDialog(
                    "Guess a number between 1 and 100:");

            if (input == null) {
                break;
            }

            int guess = Integer.parseInt(input);
            attempts++;

            if (guess > number) {
                JOptionPane.showMessageDialog(
                        null,
                        "Too High! Try Again.");
            }
            else if (guess < number) {
                JOptionPane.showMessageDialog(
                        null,
                        "Too Low! Try Again.");
            }
            else {
                JOptionPane.showMessageDialog(
                        null,
                        "Congratulations! 🎉\nYou guessed the number in "
                                + attempts + " attempts.");
                break;
            }
        }
    }
}