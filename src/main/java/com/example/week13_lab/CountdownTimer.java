package com.example.week13_lab;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import javafx.stage.Stage;
import javafx.util.Duration;

public class CountdownTimer extends Application {

    private int remainingSeconds = 0;
    private Timeline timeline;
    private boolean isRunning = false;

    @Override
    public void start(Stage stage) {


        TextField minutesField = new TextField();
        minutesField.setPromptText("Enter minutes");

        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);


        Label timeLabel = new Label("00:00");
        timeLabel.setFont(Font.font("Monospaced", FontWeight.BOLD, 52));


        Button startBtn = new Button("Start");
        Button pauseBtn = new Button("Pause / Resume");
        Button resetBtn = new Button("Reset");


        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (remainingSeconds > 0) {
                remainingSeconds--;
                updateDisplay(timeLabel);
            }

            if (remainingSeconds == 0) {
                timeline.stop();
                isRunning = false;
                triggerEndEffect(timeLabel);
            }
        }));
        timeline.setCycleCount(Animation.INDEFINITE);

        startBtn.setOnAction(e -> {
            String input = minutesField.getText().trim();

            try {
                int minutes = Integer.parseInt(input);

                if (minutes <= 0) {
                    errorLabel.setText("Enter a value greater than 0!");
                    return;
                }

                remainingSeconds = minutes * 60;
                errorLabel.setText("");

                updateDisplay(timeLabel);
                timeLabel.setTextFill(Color.BLACK);

                timeline.play();
                isRunning = true;

            } catch (Exception ex) {
                errorLabel.setText("Invalid number!");
            }
        });

        pauseBtn.setOnAction(e -> {
            if (timeline.getStatus() == Animation.Status.RUNNING) {
                timeline.pause();
                isRunning = false;
            } else {
                timeline.play();
                isRunning = true;
            }
        });


        resetBtn.setOnAction(e -> {
            timeline.stop();
            remainingSeconds = 0;
            isRunning = false;

            timeLabel.setText("00:00");
            timeLabel.setTextFill(Color.BLACK);
            errorLabel.setText("");
        });

        VBox root = new VBox(16,
                minutesField,
                startBtn,
                pauseBtn,
                resetBtn,
                timeLabel,
                errorLabel
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        Scene scene = new Scene(root, 340, 260);

        stage.setTitle("Countdown Timer");
        stage.setScene(scene);
        stage.show();
    }

    private void updateDisplay(Label label) {
        int min = remainingSeconds / 60;
        int sec = remainingSeconds % 60;
        label.setText(String.format("%02d:%02d", min, sec));
    }

    private void triggerEndEffect(Label label) {
        label.setTextFill(Color.RED);

        FadeTransition fade = new FadeTransition(Duration.seconds(0.5), label);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setAutoReverse(true);
        fade.setCycleCount(Animation.INDEFINITE);
        fade.play();
    }
}