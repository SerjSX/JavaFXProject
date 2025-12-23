package org.example.librarymanagementsystemjavafx.GraphicalInterface;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ApplyStyling {
    private static final Font titleFont = Font.font("System", FontWeight.EXTRA_BOLD, 18);
    private static final Font headerFont = Font.font("System", FontWeight.BOLD, 14);
    private static final Font boldedFont = Font.font("System", FontWeight.BOLD, 11);

    public static void setTitleFont(Label label) {
        label.setFont(titleFont);
        label.setPadding(new Insets(40));
    }

    public static void setHeaderFont(Label label) {
        label.setFont(headerFont);
        label.setPadding(new Insets(20, 10, 4, 10));
    }

    public static void setButtonDesign(Button button) {
        String neutralStyling = "-fx-cursor: hand;" + "-fx-border-radius: 10px;" + "-fx-border-color: black;" + "-fx-border-width: 0.2px;";

        button.setStyle("-fx-background-color: #f9f9f9;" + neutralStyling);

        button.setPadding(new Insets(10));

        button.setOnMouseEntered(e ->
                button.setStyle("-fx-background-color: #e8e8e8;" + neutralStyling));

        button.setOnMouseExited(e ->
                button.setStyle("-fx-background-color: #f9f9f9;" + neutralStyling));
    }

    public static void loopOverAndSetButtonDesign(Button[] buttons) {
        for (Button button : buttons) {
            setButtonDesign(button);
        }
    }

}
