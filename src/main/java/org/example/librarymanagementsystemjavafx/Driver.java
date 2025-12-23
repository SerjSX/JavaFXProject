package org.example.librarymanagementsystemjavafx;

import io.github.cdimascio.dotenv.Dotenv;
import javafx.application.Application;
import org.example.librarymanagementsystemjavafx.Core.DatabaseOperations;
import org.example.librarymanagementsystemjavafx.GraphicalInterface.MainApplication;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class Driver {

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();

        String uri = dotenv.get("MONGODB_URL");

        MongoClient mongoClient = null;
        try {
            mongoClient = MongoClients.create(uri);
            MongoDatabase database = mongoClient.getDatabase("library");

            DatabaseOperations dbController = new DatabaseOperations(database, "books");
            MainApplication.setDatabaseOperationsConfig(dbController);
            Application.launch(MainApplication.class, args);

        } catch (Exception e) {
            System.out.println("Failed to connect... \n\t" + e.getMessage());
            e.printStackTrace();
        }

    }
}
