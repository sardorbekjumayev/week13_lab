package com.example.week13_lab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class FlashcardApp extends Application {

    private ArrayList<String[]> cards = new ArrayList<>();
    private int currentIndex = 0;
    private boolean showingAnswer = false;

    private Label cardNumberLabel = new Label();
    private Label cardLabel = new Label();

    @Override
    public void start(Stage stage) {

        loadCards();

        if (cards.isEmpty()) {
            Label errorLabel = new Label("No cards found. Add cards to cards.txt and restart.");
            VBox errorRoot = new VBox(errorLabel);
            errorRoot.setAlignment(Pos.CENTER);

            Scene scene = new Scene(errorRoot, 480, 300);
            stage.setScene(scene);
            stage.setTitle("Flashcard Study App");
            stage.show();
            return;
        }


        cardNumberLabel.setStyle("-fx-font-size: 14px;");


        cardLabel.setWrapText(true);
        cardLabel.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: lightblue;" +
                        "-fx-padding: 20px;" +
                        "-fx-alignment: center;"
        );
        cardLabel.setMaxWidth(400);
        cardLabel.setAlignment(Pos.CENTER);

        updateCard();


        Button flipButton = new Button("Flip");
        Button nextButton = new Button("Next");
        Button prevButton = new Button("Previous");

        flipButton.setOnAction(e -> {
            showingAnswer = !showingAnswer;

            if (showingAnswer) {
                cardLabel.setText(cards.get(currentIndex)[1]);
                cardLabel.setStyle(
                        "-fx-font-size: 20px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-color: lightgreen;" +
                                "-fx-padding: 20px;" +
                                "-fx-alignment: center;"
                );
            } else {
                cardLabel.setText(cards.get(currentIndex)[0]);
                cardLabel.setStyle(
                        "-fx-font-size: 20px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-color: lightblue;" +
                                "-fx-padding: 20px;" +
                                "-fx-alignment: center;"
                );
            }
        });

        nextButton.setOnAction(e -> {
            currentIndex++;
            if (currentIndex >= cards.size()) {
                currentIndex = 0;
            }
            showingAnswer = false;
            updateCard();
        });

        prevButton.setOnAction(e -> {
            currentIndex--;
            if (currentIndex < 0) {
                currentIndex = cards.size() - 1;
            }
            showingAnswer = false;
            updateCard();
        });

        HBox buttons = new HBox(10, prevButton, flipButton, nextButton);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(16, cardNumberLabel, cardLabel, buttons);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 480, 300);

        stage.setTitle("Flashcard Study App");
        stage.setScene(scene);
        stage.show();
    }

    private void loadCards() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("cards.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                    cards.add(parts);
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("cards.txt not found.");
        }
    }

    private void updateCard() {
        cardNumberLabel.setText("Card " + (currentIndex + 1) + " / " + cards.size());
        cardLabel.setText(cards.get(currentIndex)[0]);
        cardLabel.setStyle(
                "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: lightblue;" +
                        "-fx-padding: 20px;" +
                        "-fx-alignment: center;"
        );
    }

}