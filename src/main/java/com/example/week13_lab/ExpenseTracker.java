package com.example.week13_lab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.*;

public class ExpenseTracker extends Application {

    @Override
    public void start(Stage stage) {


        Label categText = new Label("Category:");
        TextField categField = new TextField();

        Label amountText = new Label("Amount:");
        TextField amountField = new TextField();

        Label noteText = new Label("Note:");
        TextField noteField = new TextField();


        Button addButton = new Button("Add Expense");
        Button showButton = new Button("Show Summary");
        Button clearButton = new Button("Clear Fields");


        Label statusLabel = new Label();


        TextArea summaryArea = new TextArea();
        summaryArea.setEditable(false);
        summaryArea.setPrefHeight(180);


        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(12);
        gridPane.setPadding(new Insets(20));

        gridPane.add(categText, 0, 0);
        gridPane.add(categField, 1, 0);

        gridPane.add(amountText, 0, 1);
        gridPane.add(amountField, 1, 1);

        gridPane.add(noteText, 0, 2);
        gridPane.add(noteField, 1, 2);


        addButton.setOnAction(event -> {
            String category = categField.getText().trim();
            String amountTextValue = amountField.getText().trim();
            String note = noteField.getText().trim();

            if (category.isEmpty() || amountTextValue.isEmpty()) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Category and Amount are required!");
                return;
            }

            try {
                double amount = Double.parseDouble(amountTextValue);

                BufferedWriter writer = new BufferedWriter(new FileWriter("expenses.txt", true));
                writer.write(category + "|" + amount + "|" + note);
                writer.newLine();
                writer.close();

                statusLabel.setTextFill(Color.GREEN);
                statusLabel.setText("Saved!");

            } catch (NumberFormatException e) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Amount must be a valid number!");
            } catch (IOException e) {
                statusLabel.setTextFill(Color.RED);
                statusLabel.setText("Error saving file!");
            }
        });


        showButton.setOnAction(event -> {
            StringBuilder summary = new StringBuilder();
            double total = 0;

            try {
                BufferedReader reader = new BufferedReader(new FileReader("expenses.txt"));
                String line;

                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 3) {
                        String category = parts[0];
                        double amount = Double.parseDouble(parts[1]);
                        String note = parts[2];

                        summary.append(category)
                                .append(" --- $")
                                .append(String.format("%.2f", amount));

                        if (!note.isEmpty()) {
                            summary.append(" (").append(note).append(")");
                        }

                        summary.append("\n");
                        total += amount;
                    }
                }

                reader.close();

                summary.append("\nTotal: $").append(String.format("%.2f", total));
                summaryArea.setText(summary.toString());

            } catch (IOException e) {
                summaryArea.setText("No expenses found.");
            }
        });


        clearButton.setOnAction(event -> {
            categField.clear();
            amountField.clear();
            noteField.clear();
            statusLabel.setText("");
        });


        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(gridPane, addButton, showButton, clearButton, statusLabel, summaryArea);

        Scene scene = new Scene(root, 460, 420);

        stage.setTitle("Expense Tracker");
        stage.setScene(scene);
        stage.show();
    }

}