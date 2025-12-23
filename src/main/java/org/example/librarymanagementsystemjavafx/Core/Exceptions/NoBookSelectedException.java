package org.example.librarymanagementsystemjavafx.Core.Exceptions;

public class NoBookSelectedException extends RuntimeException {
    public NoBookSelectedException() {
        super("You have to select a book first from the table!");
    }

    @Override
    public String toString() {
        return "You have to select a book first from the table!";
    }
}
