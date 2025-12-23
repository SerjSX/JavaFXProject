package org.example.librarymanagementsystemjavafx.GraphicalInterface;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import org.example.librarymanagementsystemjavafx.Core.Book;
import org.example.librarymanagementsystemjavafx.Core.DatabaseOperations;
import org.example.librarymanagementsystemjavafx.Core.Exceptions.InvalidInputException;

import java.util.ArrayList;

public class UpdateBookDialog extends Dialog<Book> {
    private TextField bookTitleField, bookAuthorField;
    private ComboBox<String> genreChoices;
    private CheckBox bookAvailableCheck;

    public UpdateBookDialog(DatabaseOperations databaseOperations, Book book) throws InvalidInputException {
        Label title = new Label("Update Book with ISBN: " + book.getIsbn());
        title.setAlignment(Pos.CENTER);
        ApplyStyling.setTitleFont(title);

        bookTitleField = new TextField();
        bookTitleField.setMaxWidth(200);
        bookTitleField.setText(book.getTitle());

        bookAuthorField = new TextField();
        bookAuthorField.setMaxWidth(200);
        bookAuthorField.setText(book.getAuthor());

        ArrayList<String> genresAvailable = databaseOperations.getDistinctGenres();

        genreChoices = new ComboBox<>();
        genreChoices.setEditable(true);
        genreChoices.setMaxWidth(200);
        for (String genre: genresAvailable) {
            genreChoices.getItems().add(genre);
        }
        genreChoices.setValue(book.getGenre());

        bookAvailableCheck = new CheckBox("Available");
        bookAvailableCheck.setSelected(book.isAvailable());

        ButtonType updateButton = new ButtonType("Update Data", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10);

        grid.add(new Label("Title:"), 0,0);
        grid.add(bookTitleField, 1,0);

        grid.add(new Label("Author:"), 0,1);
        grid.add(bookAuthorField, 1,1);

        grid.add(new Label("Genre:"), 0,3);
        grid.add(genreChoices, 1,3);

        grid.add(bookAvailableCheck, 0,4);

        getDialogPane().getButtonTypes().addAll(updateButton, cancelButton);
        getDialogPane().setContent(grid);

        Button updateButtonNode = (Button) getDialogPane().lookupButton(updateButton);

        bookTitleField.textProperty().addListener((obs, old, newVal) -> validateInput(updateButtonNode));
        bookAuthorField.textProperty().addListener((obs, old, newVal) -> validateInput(updateButtonNode));
        genreChoices.valueProperty().addListener((obs, old, newVal) -> validateInput(updateButtonNode));

        // Converting when user clicks add button
        setResultConverter(button -> {
            if (button == updateButton) {
                return new Book(
                        bookTitleField.getText(),
                        bookAuthorField.getText(),
                        genreChoices.getValue(),
                        bookAvailableCheck.isSelected(),
                        book.getIsbn()
                );
            }

            return null;
        });
    }

    private void validateInput(Button updateButton) {
        boolean allFieldsFilled = !bookTitleField.getText().trim().isEmpty() &&
                !bookAuthorField.getText().trim().isEmpty() &&
                genreChoices.getValue() != null &&
                !genreChoices.getValue().trim().isEmpty();

        updateButton.setDisable(!allFieldsFilled);
    }
}
