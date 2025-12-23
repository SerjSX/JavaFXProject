package org.example.librarymanagementsystemjavafx.Core.Exceptions;

public class InvalidInputException extends RuntimeException {
    public InvalidInputException() {
        super("Please make sure you add all of the data needed in the text fields.");
    }

    @Override
    public String toString() {
        return "Please make sure you add all of the data needed in the text fields.";
    }
}
