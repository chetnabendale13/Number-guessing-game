package OOPS;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

class GuessGame {
    private final int numberToGuess;
    private int attempts;
    private final int maxAttempts;

    public GuessGame(int maxNumber, int maxAttempts) {
        this.maxAttempts = maxAttempts;
        this.numberToGuess = new Random().nextInt(maxNumber) + 1;
        this.attempts = 0;
    }

    public String makeGuess(int guess) {
        attempts++;
        if (guess == numberToGuess) {
            return "Correct! You guessed it in " + attempts + " attempts.";
        } else if (guess < numberToGuess) {
            return "Too Low!";
        } else {
            return "Too High!";
        }
    }

    public boolean isGameOver() {
        return attempts >= maxAttempts;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getNumberToGuess() {
        return numberToGuess;
    }
}

 class GuessTheNumberGUI extends JFrame {
    private final GuessGame game;
    private final JTextField guessField;
    private final JLabel messageLabel;
    private final JButton guessButton;

    public GuessTheNumberGUI() {
        game = new GuessGame(100, 10);

        setTitle("Guess The Number Game");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        JLabel instructionLabel = new JLabel("Guess a number between 1 and 100", SwingConstants.CENTER);
        add(instructionLabel);

        guessField = new JTextField();
        add(guessField);

        messageLabel = new JLabel("You have 10 attempts.", SwingConstants.CENTER);
        add(messageLabel);

        guessButton = new JButton("Guess");
        add(guessButton);

        guessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleGuess();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void handleGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            String result = game.makeGuess(guess);
            messageLabel.setText(result);

            if (result.startsWith("Correct!") || game.isGameOver()) {
                guessButton.setEnabled(false);
                if (game.isGameOver() && !result.startsWith("Correct!")) {
                    messageLabel.setText("Game Over! Number was: " + game.getNumberToGuess());
                }
            }
        } catch (NumberFormatException ex) {
            messageLabel.setText("Please enter a valid number!");
        }
        guessField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GuessTheNumberGUI::new);
    }
}


