package org.example.librarymanagementsystemjavafx.Core;

import com.mongodb.client.DistinctIterable;
import org.example.librarymanagementsystemjavafx.Core.Exceptions.BookIsBorrowedException;
import org.example.librarymanagementsystemjavafx.Core.Exceptions.IsbnAlreadyExistsException;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import static com.mongodb.client.model.Filters.*;
import static com.mongodb.client.model.Updates.*;

import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;

import java.util.ArrayList;

public class DatabaseOperations {
    private MongoCollection<Document> collection;

    public DatabaseOperations(MongoDatabase database, String collectionName) {
        this.collection = database.getCollection(collectionName);
    }

    public void addBook(Book book) throws IsbnAlreadyExistsException {
        long count = collection.countDocuments(eq("isbn", book.getIsbn()));

        if (count > 0) {
            throw new IsbnAlreadyExistsException();
        } else {
            Document doc = new Document("title", book.getTitle())
                    .append("author", book.getAuthor())
                    .append("isbn", book.getIsbn())
                    .append("genre", book.getGenre())
                    .append("availability", book.isAvailable());

            collection.insertOne(doc);
            System.out.println("Document inserted correctly.");
        }
    }

    public void updateBook(Book newBook) throws BookIsBorrowedException {
        UpdateResult result = collection.updateOne(
                and (
                        eq("isbn", newBook.getIsbn()),
                        eq("availability", true)
                ),
                combine(
                        set("title", newBook.getTitle()),
                        set("author", newBook.getAuthor()),
                        set("genre", newBook.getGenre()),
                        set("availability", newBook.isAvailable())
                )
        );

        if (result.getModifiedCount() == 0) {
            throw new BookIsBorrowedException();
        }
    }

    public void deleteBook(String isbn) throws BookIsBorrowedException {
        DeleteResult result = collection.deleteOne(
                and (
                        eq("isbn", isbn),
                        eq("availability", true)
                )
        );

        if (result.getDeletedCount() == 0) {
            throw new BookIsBorrowedException();
        }
    }

    public ArrayList<Book> getAllBooks() {
        FindIterable<Document> documents = collection.find();
        ArrayList<Book> books = new ArrayList<>();

        for (Document doc : documents) {
            books.add(documentToBook(doc));
        }

        return books;
    }

    public ArrayList<Book> searchByIsbn(String isbn) {
        return search("isbn", isbn);
    }

    public ArrayList<Book> searchByTitle(String title) {
        return search("title", title);
    }

    public ArrayList<Book> searchByAuthor(String author) {
        return search("author", author);
    }

    private ArrayList<Book> search(String searchBy, String searchValue) {
        ArrayList<Book> books = new ArrayList<>();

        for (Document doc : collection.find(regex(searchBy, searchValue.toLowerCase(), "i"))) {
            books.add(documentToBook(doc));
        }

        return books;
    }

    public ArrayList<String> getDistinctGenres() {
        ArrayList<String> genres = new ArrayList<>();

        DistinctIterable<String> genresResult = collection.distinct("genre", String.class);

        for (String genre: genresResult) {
            genres.add(genre);
        }

        return genres;
    }

    private Book documentToBook(Document doc) {
        return new Book(
                doc.getString("title"),
                doc.getString("author"),
                doc.getString("genre"),
                doc.getBoolean("availability"),
                doc.getString("isbn")
        );
    }
}
