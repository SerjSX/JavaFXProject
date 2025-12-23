package org.example.librarymanagementsystemjavafx.Core.Exceptions;

public class IsbnAlreadyExistsException extends RuntimeException {
    public IsbnAlreadyExistsException() {
        super("There already exists a book with this ISBN code! Double check the data and try again.");
    }

    @Override
    public String toString() {
        return "There already exists a book with this ISBN code! Double check the data and try again.";
    }
}
