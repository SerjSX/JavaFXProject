package org.example.librarymanagementsystemjavafx.GraphicalInterface;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.stage.Screen;
import org.example.librarymanagementsystemjavafx.Core.Book;
import org.example.librarymanagementsystemjavafx.Core.DatabaseOperations;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.example.librarymanagementsystemjavafx.Core.Exceptions.*;
import org.example.librarymanagementsystemjavafx.Core.ExportToCSV;

import java.util.ArrayList;
import java.util.Optional;

public class MainApplication extends Application {
    private static DatabaseOperations databaseOperations;

    private static Label tableHeader;
    private static TableView<Book> table;

    private static Button resetButton;
    private static ComboBox<String> searchByOptions;
    private static TextField searchValueField;

    public static void setDatabaseOperationsConfig(DatabaseOperations dbOps) {
        databaseOperations = dbOps;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Label title = new Label("Library Management System");
        ApplyStyling.setTitleFont(title);

        Button exportButton = new Button("Export All to CSV");
        ApplyStyling.setButtonDesign(exportButton);
        exportButton.setOnAction(this::exportButtonAction);

        HBox searchLayout = getSearchBox();
        HBox dataButtonsLayout = getDataButtons();
        VBox tableLayout = getViewTable();

        root.getChildren().addAll(title, searchLayout, tableLayout, dataButtonsLayout, exportButton);

        Scene scene = new Scene(root, Screen.getPrimary().getVisualBounds().getWidth() * 0.75, Screen.getPrimary().getVisualBounds().getHeight() * 0.85);

        primaryStage.setTitle("LMS");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox getViewTable() {
        VBox viewTableLayout = new VBox(20);
        viewTableLayout.setAlignment(Pos.CENTER);

        table = new TableView<>();

        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        titleCol.setPrefWidth(150);

        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        authorCol.setPrefWidth(150);

        TableColumn<Book, String> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        genreCol.setPrefWidth(125);

        TableColumn<Book, String> isbnCol = new TableColumn<>("ISBN");
        isbnCol.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        isbnCol.setPrefWidth(145);

        TableColumn<Book, String> availabilityCol = new TableColumn<>("Availability");
        availabilityCol.setCellValueFactory(new PropertyValueFactory<>("availability"));
        availabilityCol.setPrefWidth(125);

        table.getColumns().addAll(titleCol, authorCol, genreCol, isbnCol, availabilityCol);

        tableHeader = new Label();
        ApplyStyling.setHeaderFont(tableHeader);

        refreshTableData();

        table.setPlaceholder(new Label("No books to display"));

        viewTableLayout.getChildren().addAll(tableHeader, table);
        return viewTableLayout;
    }

    private void refreshTableData() {
        tableHeader.setText("All Books");
        resetButton.setDisable(true);

        ObservableList<Book> data = FXCollections.observableArrayList(
                databaseOperations.getAllBooks()
        );

        table.setItems(data);
    }

    private HBox getDataButtons() {
        HBox dataButtonLayout = new HBox(10);
        dataButtonLayout.setAlignment(Pos.CENTER);

        resetButton = new Button("Reset Table");
        resetButton.setDisable(true);

        Button addButton = new Button("Add a New Book");
        Button removeButton = new Button("Remove Selected Book");
        Button updateButton = new Button("Update Selected Book");

        addButton.setOnAction(this::addButtonAction);
        removeButton.setOnAction(this::removeButtonAction);
        updateButton.setOnAction(this::updateButtonAction);
        resetButton.setOnAction(e -> refreshTableData());
        ApplyStyling.loopOverAndSetButtonDesign(new Button[]{addButton, removeButton, updateButton, resetButton});

        dataButtonLayout.getChildren().addAll(resetButton, addButton, removeButton, updateButton);

        return dataButtonLayout;
    }

    private HBox getSearchBox() {
        HBox layout = new HBox(10);
        layout.setAlignment(Pos.CENTER);

        Label text = new Label("Search by:");

        searchByOptions = new ComboBox<>();
        searchByOptions.getItems().addAll("ISBN", "Title", "Author");
        searchByOptions.setValue("ISBN");

        searchValueField = new TextField();
        searchValueField.setPromptText("Enter search value here");
        searchValueField.setPrefWidth(400);

        Button searchButton = new Button("Search");
        searchButton.setOnAction(this::searchButtonAction);
        ApplyStyling.setButtonDesign(searchButton);

        layout.getChildren().addAll(text, searchByOptions, searchValueField, searchButton);
        return layout;
    }

    private void searchButtonAction(ActionEvent event) {
        String searchBy = searchByOptions.getValue();
        String searchValue = searchValueField.getText();

        if (searchValue.isEmpty()) {
            Dialogs.showErrorDialog("Please enter a search value first.");
            searchValueField.requestFocus();
        } else {
            ArrayList<Book> result = new ArrayList<>();

            result = switch (searchBy) {
                case "ISBN" -> databaseOperations.searchByIsbn(searchValue);
                case "Title" -> databaseOperations.searchByTitle(searchValue);
                case "Author" -> databaseOperations.searchByAuthor(searchValue);
                default -> result;
            };

            if (result.isEmpty()) {
                Dialogs.showInfoDialog("No results for this search.");
            } else {
                table.getItems().clear();
                tableHeader.setText("Books matching the " + searchBy.toLowerCase() + ": " + searchValue);

                for (Book book: result) {
                    table.getItems().add(book);
                }

                resetButton.setDisable(false);
            }
        }
    }

    private void addButtonAction(ActionEvent event) {
        try {
            AddBookDialog dialog = new AddBookDialog(databaseOperations);
            Optional<Book> result = dialog.showAndWait();

            if (result.isPresent()) {
                Book book = result.get();
                databaseOperations.addBook(book);
                table.getItems().add(book);
            }
        } catch (IsbnAlreadyExistsException e) {
            Dialogs.showErrorDialog(e.toString());
        }
    }

    private void removeButtonAction(ActionEvent event) {
        Book chosenBook = table.getSelectionModel().getSelectedItem();

        try {
            if (chosenBook == null) {
                throw new NoBookSelectedException();
            }

            boolean confirm = Dialogs.showDeleteConfirmationDialog();

            if (confirm) {
                try {
                    databaseOperations.deleteBook(chosenBook.getIsbn());
                    table.getItems().remove(chosenBook);
                } catch (BookIsBorrowedException e) {
                    Dialogs.showErrorDialog(e.toString());
                }

            }
        } catch (NoBookSelectedException e) {
            Dialogs.showErrorDialog(e.toString());
        }

    }

    private void updateButtonAction(ActionEvent event) {
        Book chosenBook = table.getSelectionModel().getSelectedItem();

        try {
            if (chosenBook == null) {
                throw new NoBookSelectedException();

            } else {
                UpdateBookDialog dialog = new UpdateBookDialog(databaseOperations, chosenBook);
                Optional<Book> result = dialog.showAndWait();

                if (result.isPresent()) {
                    Book updatedBook = result.get();

                    boolean confirm = Dialogs.showUpdateConfirmationDialog();

                    if (confirm) {
                        databaseOperations.updateBook(updatedBook);
                        table.getItems().remove(chosenBook);
                        table.getItems().add(updatedBook);
                    }

                }
            }
        } catch (NoBookSelectedException | BookIsBorrowedException e) {
            Dialogs.showErrorDialog(e.toString());
        }
    }

    private void exportButtonAction(ActionEvent event) {
        if (table.getItems().isEmpty()) {
            Dialogs.showErrorDialog("No data in the table to export!");
        } else {
            try {
                ExportToCSV.exportToCSV(table, tableHeader.getText());
            } catch (ExportingErrorException e) {
                Dialogs.showErrorDialog(e.toString());
            }
        }
    }

}
