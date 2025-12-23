package org.example.librarymanagementsystemjavafx.Core.Exceptions;

public class ExportingErrorException extends RuntimeException {
    public ExportingErrorException() {
        super("An error occurred when trying to export the data to a CSV file. Make sure the program has read/write permissions.");
    }
    
    @Override
    public String toString() {
        return "An error occurred when trying to export the data to a CSV file. Make sure the program has read/write permissions.";
    }
}
