package org.example.librarymanagementsystemjavafx.Core.Exceptions;

public class BookCantBeUpdatedException extends RuntimeException {
    public BookCantBeUpdatedException() {
        super("The book wasn't updated because either it's not available (borrowed maybe) or another book exists with the same ISBN already.");
    }

    @Override
    public String toString() {
        return "The book wasn't updated because either it's not available (borrowed maybe) or another book exists with the same ISBN already.";
    }
}
