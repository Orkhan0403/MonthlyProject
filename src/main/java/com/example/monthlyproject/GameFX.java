package com.example.monthlyproject;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Random;

public class GameFX extends Application {

    private static final String[] MOVES = {"Daş", "Qayçı", "Kağız"};
    private ComputerPlayer computer;
    private Player human;

    private Label scoreLabel;
    private Label resultLabel;
    private Label choicesLabel;
    private HBox choiceButtonBox;
    private Button playAgainButton;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Super Daş-Qayçı-Kağız Oyunu! 🚀");

        // UI Components
        Label welcomeLabel = new Label("Xoş gəlmisiniz! Uğurlar! 🍀");
        welcomeLabel.setFont(new Font("Arial", 20));
        Label titleLabel = new Label("Seçiminizi Edin:");
        titleLabel.setFont(new Font("Arial", 24));

        scoreLabel = new Label();
        scoreLabel.setFont(new Font("Arial", 18));

        choicesLabel = new Label();
        choicesLabel.setFont(new Font("Arial", 16));

        resultLabel = new Label();
        resultLabel.setFont(new Font("Arial", 20));

        Button rockButton = new Button("✊ Daş");
        Button paperButton = new Button("✋ Kağız");
        Button scissorsButton = new Button("✌️ Qayçı");

        rockButton.setPrefWidth(80);
        paperButton.setPrefWidth(80);
        scissorsButton.setPrefWidth(80);

        rockButton.setOnAction(e -> playRound("Daş"));
        paperButton.setOnAction(e -> playRound("Kağız"));
        scissorsButton.setOnAction(e -> playRound("Qayçı"));

        choiceButtonBox = new HBox(20, rockButton, paperButton, scissorsButton);
        choiceButtonBox.setAlignment(Pos.CENTER);

        playAgainButton = new Button("Yenidən Oyna");
        playAgainButton.setOnAction(e -> resetGame());

        VBox root = new VBox(20, welcomeLabel, titleLabel, choiceButtonBox, choicesLabel, resultLabel, scoreLabel, playAgainButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        resetGame(); // Initial game setup

        Scene scene = new Scene(root, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void playRound(String humanChoice) {
        String computerChoice = computer.makeChoice(MOVES);
        choicesLabel.setText(human.getName() + " seçdi: " + getMoveWithEmoji(humanChoice) + "  |  " + computer.getName() + " seçdi: " + getMoveWithEmoji(computerChoice));

        if (humanChoice.equals(computerChoice)) {
            resultLabel.setText("Bərabərlik! 🤝");
        } else if ((humanChoice.equals("Daş") && computerChoice.equals("Qayçı")) ||
                   (humanChoice.equals("Qayçı") && computerChoice.equals("Kağız")) ||
                   (humanChoice.equals("Kağız") && computerChoice.equals("Daş"))) {
            human.increaseScore();
            resultLabel.setText(human.getName() + " Qazandı!!! 🎉");
        } else {
            computer.increaseScore();
            resultLabel.setText(computer.getName() + " Qazandı!!! 💻");
        }

        scoreLabel.setText(getScoreText());
        checkGameOver();
    }

    private void checkGameOver() {
        String winnerMessage = null;
        if (human.getScore() >= 3) {
            winnerMessage = human.getName() + " ÜMUMİ QALİB OLDU! 🏆";
        } else if (computer.getScore() >= 3) {
            winnerMessage = computer.getName() + " ÜMUMİ QALİB OLDU! 🤖";
        }

        if (winnerMessage != null) {
            resultLabel.setText(winnerMessage);
            choiceButtonBox.setVisible(false);
            playAgainButton.setVisible(true);
        }
    }

    private void resetGame() {
        human = new Player("Orxan", 0) {
            @Override
            public String makeChoice(String[] availableMoves) {
                // Not needed for GUI version, human choice comes from buttons
                return null;
            }
        };
        computer = new ComputerPlayer("Komputer", 0, new Random());

        scoreLabel.setText(getScoreText());
        choicesLabel.setText("");
        resultLabel.setText("Oyuna Başla!");
        choiceButtonBox.setVisible(true);
        playAgainButton.setVisible(false);
    }

    private String getScoreText() {
        return String.format("Hesab: %s %d - %d %s", human.getName(), human.getScore(), computer.getScore(), computer.getName());
    }

    private String getMoveWithEmoji(String move) {
        switch (move) {
            case "Daş":
                return "✊ Daş";
            case "Qayçı":
                return "✌️ Qayçı";
            case "Kağız":
                return "✋ Kağız";
            default:
                return move;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
