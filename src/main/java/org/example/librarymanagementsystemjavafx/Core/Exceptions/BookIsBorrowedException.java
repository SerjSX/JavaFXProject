package org.example.librarymanagementsystemjavafx.Core.Exceptions;

public class BookIsBorrowedException extends RuntimeException {
    public BookIsBorrowedException() {
        super("The selected book is currently unavailable (borrowed, probably). You cannot delete / edit it.");
    }

    @Override
    public String toString() {
        return "The selected book is currently unavailable (borrowed, probably). You cannot delete / edit it.";
    }
}
