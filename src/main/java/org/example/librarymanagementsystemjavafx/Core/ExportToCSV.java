package org.example.librarymanagementsystemjavafx.Core;

import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.example.librarymanagementsystemjavafx.Core.Exceptions.ExportingErrorException;
import org.example.librarymanagementsystemjavafx.GraphicalInterface.Dialogs;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class ExportToCSV {

    public static void exportToCSV(TableView<Book> table, String title) throws ExportingErrorException {
        ObservableList<TableColumn<Book, ?>> columns = table.getColumns();
        ObservableList<Book> data = table.getItems();

        try {
            String fileName = title + "_exported_data_" + LocalDateTime.now() + "_" + data.size() + ".csv";

            PrintWriter pw = new PrintWriter(new FileWriter(fileName));

            for (TableColumn<Book, ?> col : columns) {
                pw.print(col.getText() + ",");
            }

            pw.println();

            for (Book book: data) {
                pw.println(book.getTitle() + "," + book.getAuthor() + "," + book.getGenre() + "," + book.getIsbn() + "," + book.getAvailability());
            }

            pw.close();

            Dialogs.showInfoDialog("Successfully exported the data to: " + fileName);
        } catch (IOException e) {
            throw new ExportingErrorException();
        }

    }
}
