package org.example.librarymanagementsystemjavafx.GraphicalInterface;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import org.example.librarymanagementsystemjavafx.Core.Book;
import org.example.librarymanagementsystemjavafx.Core.DatabaseOperations;
import org.example.librarymanagementsystemjavafx.Core.Exceptions.InvalidInputException;

import java.util.ArrayList;

public class AddBookDialog extends Dialog<Book> {
    private TextField bookTitleField, bookAuthorField, bookISBNField;
    private ComboBox<String> genreChoices;
    private CheckBox bookAvailableCheck;

    public AddBookDialog (DatabaseOperations databaseOperations) {
        Label title = new Label("Add a New Book");
        title.setAlignment(Pos.CENTER);
        ApplyStyling.setTitleFont(title);

        bookTitleField = new TextField();
        bookTitleField.setMaxWidth(200);

        bookAuthorField = new TextField();
        bookAuthorField.setMaxWidth(200);

        bookISBNField = new TextField();
        bookISBNField.setMaxWidth(200);

        ArrayList<String> genresAvailable = databaseOperations.getDistinctGenres();

        genreChoices = new ComboBox<>();
        genreChoices.setEditable(true);
        genreChoices.setMaxWidth(200);
        for (String genre: genresAvailable) {
            genreChoices.getItems().add(genre);
        }

        bookAvailableCheck = new CheckBox("Available");
        bookAvailableCheck.setSelected(true);

        ButtonType addButton = new ButtonType("Add Book", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButton = new ButtonType("Cancel Book", ButtonBar.ButtonData.CANCEL_CLOSE);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10);

        grid.add(new Label("Title:"), 0,0);
        grid.add(bookTitleField, 1,0);

        grid.add(new Label("Author:"), 0,1);
        grid.add(bookAuthorField, 1,1);

        grid.add(new Label("ISBN:"), 0,2);
        grid.add(bookISBNField, 1,2);

        grid.add(new Label("Genre:"), 0,3);
        grid.add(genreChoices, 1,3);

        grid.add(bookAvailableCheck, 0,4);

        getDialogPane().getButtonTypes().addAll(addButton, cancelButton);
        getDialogPane().setContent(grid);

        Button addButtonNode = (Button) getDialogPane().lookupButton(addButton);
        addButtonNode.setDisable(true); //only enabled if all inputs are filled

        bookTitleField.textProperty().addListener((obs, old, newVal) -> validateInput(addButtonNode));
        bookAuthorField.textProperty().addListener((obs, old, newVal) -> validateInput(addButtonNode));
        bookISBNField.textProperty().addListener((obs, old, newVal) -> validateInput(addButtonNode));
        genreChoices.valueProperty().addListener((obs, old, newVal) -> validateInput(addButtonNode));

        // Converting when user clicks add button
        setResultConverter(button -> {
            if (button == addButton) {
                return new Book(
                        bookTitleField.getText(),
                        bookAuthorField.getText(),
                        genreChoices.getValue(),
                        bookAvailableCheck.isSelected(),
                        bookISBNField.getText()
                );
            }

            return null;
        });
    }

    private void validateInput(Button addButton) {
        boolean allFieldsFilled = !bookTitleField.getText().trim().isEmpty() &&
                !bookAuthorField.getText().trim().isEmpty() &&
                !bookISBNField.getText().trim().isEmpty() &&
                genreChoices.getValue() != null &&
                !genreChoices.getValue().trim().isEmpty();

        addButton.setDisable(!allFieldsFilled);
    }
}
