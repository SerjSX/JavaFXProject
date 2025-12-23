module org.example.librarymanagementsystemjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.bson;
    requires org.mongodb.driver.core;
    requires io.github.cdimascio.dotenv.java;

    exports org.example.librarymanagementsystemjavafx.Core;
    opens org.example.librarymanagementsystemjavafx.GraphicalInterface to javafx.graphics, javafx.fxml;
    exports org.example.librarymanagementsystemjavafx.GraphicalInterface;
    exports org.example.librarymanagementsystemjavafx;
    exports org.example.librarymanagementsystemjavafx.Core.Exceptions;
}