import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

public class GuessingGamePro extends JFrame {

    private int randomNumber;
    private int attempts = 0;
    private int score = 0;
    private int lives = 3;
    private int maxRange = 100;
    private int timeLeft = 30;

    private JTextField guessField;
    private JLabel messageLabel;
    private JLabel scoreLabel;
    private JLabel attemptsLabel;
    private JLabel livesLabel;
    private JLabel timerLabel;

    private JComboBox<String> difficultyBox;
    private Timer timer;

    public GuessingGamePro() {

        setTitle("🎯 Ultimate Guessing Game");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(25, 25, 50));

        // TITLE
        JLabel title = new JLabel("🎯 Number Guessing Challenge");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBounds(90, 20, 350, 40);
        panel.add(title);

        // Difficulty
        JLabel diffLabel = new JLabel("Difficulty:");
        diffLabel.setForeground(Color.WHITE);
        diffLabel.setBounds(50, 80, 100, 30);
        panel.add(diffLabel);

        String[] levels = {
                "Easy (1-50)",
                "Medium (1-100)",
                "Hard (1-500)"
        };

        difficultyBox = new JComboBox<>(levels);
        difficultyBox.setBounds(150, 80, 160, 30);
        panel.add(difficultyBox);

        JButton setButton = new JButton("Set");
        setButton.setBounds(330, 80, 80, 30);
        panel.add(setButton);

        // Guess Input
        JLabel guessLabel = new JLabel("Enter Guess:");
        guessLabel.setForeground(Color.WHITE);
        guessLabel.setBounds(50, 140, 120, 30);
        panel.add(guessLabel);

        guessField = new JTextField();
        guessField.setBounds(170, 140, 150, 35);
        panel.add(guessField);

        JButton guessButton = new JButton("Guess");
        guessButton.setBounds(170, 200, 100, 40);
        panel.add(guessButton);

        JButton restartButton = new JButton("Restart");
        restartButton.setBounds(290, 200, 100, 40);
        panel.add(restartButton);

        // Message
        messageLabel = new JLabel("Guess the number!");
        messageLabel.setFont(new Font("Arial", Font.BOLD, 18));
        messageLabel.setForeground(Color.YELLOW);
        messageLabel.setBounds(140, 260, 300, 30);
        panel.add(messageLabel);

        // Stats
        attemptsLabel = new JLabel("Attempts: 0");
        attemptsLabel.setForeground(Color.WHITE);
        attemptsLabel.setBounds(50, 330, 150, 30);
        panel.add(attemptsLabel);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setForeground(Color.GREEN);
        scoreLabel.setBounds(200, 330, 150, 30);
        panel.add(scoreLabel);

        livesLabel = new JLabel("❤️ Lives: 3");
        livesLabel.setForeground(Color.PINK);
        livesLabel.setBounds(350, 330, 150, 30);
        panel.add(livesLabel);

        timerLabel = new JLabel("⏳ Time: 30");
        timerLabel.setForeground(Color.CYAN);
        timerLabel.setBounds(210, 370, 150, 30);
        panel.add(timerLabel);

        add(panel);

        generateRandomNumber();
        startTimer();

        // Difficulty button
        setButton.addActionListener(e -> {

            int selected =
                    difficultyBox.getSelectedIndex();

            if (selected == 0)
                maxRange = 50;
            else if (selected == 1)
                maxRange = 100;
            else
                maxRange = 500;

            restartGame();

            JOptionPane.showMessageDialog(this,
                    "Difficulty set!\nGuess between 1 and "
                            + maxRange);
        });

        // Guess Button
        guessButton.addActionListener(
                (ActionEvent e) -> checkGuess());

        // Restart
        restartButton.addActionListener(
                e -> restartGame());
    }

    private void checkGuess() {

        try {

            int userGuess =
                    Integer.parseInt(
                            guessField.getText());

            attempts++;
            attemptsLabel.setText(
                    "Attempts: " + attempts);

            int difference =
                    Math.abs(userGuess - randomNumber);

            if (userGuess > randomNumber) {

                lives--;
                score--;

                if (difference <= 10) {
                    messageLabel.setText(
                            "📈 Too High! Very Close!");
                } else {
                    messageLabel.setText(
                            "📈 Too High!");
                }

                messageLabel.setForeground(Color.RED);
            }

            else if (userGuess < randomNumber) {

                lives--;
                score--;

                if (difference <= 10) {
                    messageLabel.setText(
                            "📉 Too Low! Very Close!");
                } else {
                    messageLabel.setText(
                            "📉 Too Low!");
                }

                messageLabel.setForeground(Color.RED);
            }

            else {

                score += 5;

                timer.stop();

                JOptionPane.showMessageDialog(
                        this,
                        "🎉 YOU WON!\n\n" +
                                "Correct Number: "
                                + randomNumber +
                                "\nAttempts: "
                                + attempts +
                                "\nScore: "
                                + score
                );

                restartGame();
                return;
            }

            updateStats();

            if (lives == 0) {

                timer.stop();

                JOptionPane.showMessageDialog(
                        this,
                        "💀 GAME OVER!\n" +
                                "Correct Number was: "
                                + randomNumber);

                restartGame();
            }

            guessField.setText("");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter valid number!");
        }
    }

    private void startTimer() {

        timer = new Timer(1000, e -> {

            timeLeft--;

            timerLabel.setText(
                    "⏳ Time: " + timeLeft);

            if (timeLeft == 0) {

                timer.stop();

                JOptionPane.showMessageDialog(
                        this,
                        "⏰ Time Up!\n" +
                                "Correct Number was: "
                                + randomNumber);

                restartGame();
            }
        });

        timer.start();
    }

    private void updateStats() {

        scoreLabel.setText(
                "Score: " + score);

        livesLabel.setText(
                "❤️ Lives: " + lives);
    }

    private void generateRandomNumber() {

        Random random = new Random();

        randomNumber =
                random.nextInt(maxRange) + 1;
    }

    private void restartGame() {

        generateRandomNumber();

        attempts = 0;
        score = 0;
        lives = 3;
        timeLeft = 30;

        messageLabel.setText(
                "New Game Started!");

        messageLabel.setForeground(
                Color.YELLOW);

        attemptsLabel.setText(
                "Attempts: 0");

        scoreLabel.setText(
                "Score: 0");

        livesLabel.setText(
                "❤️ Lives: 3");

        timerLabel.setText(
                "⏳ Time: 30");

        guessField.setText("");

        timer.stop();
        startTimer();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new GuessingGamePro()
                    .setVisible(true);
        });
    }
}