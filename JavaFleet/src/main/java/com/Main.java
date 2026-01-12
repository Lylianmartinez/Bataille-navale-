package com.javafleet;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // Créer les éléments
        Label titre = new Label("🚢 Bienvenue dans JavaFleet ! 🚢");
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label message = new Label("JavaFX est installé et fonctionne parfaitement !");
        message.setStyle("-fx-font-size: 14px;");

        Button bouton = new Button("Commencer une partie");
        bouton.setStyle("-fx-font-size: 16px; -fx-padding: 10px 20px;");
        bouton.setOnAction(e -> {
            message.setText("Prêt à développer le jeu ! 🎮");
        });

        // Organiser les éléments
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(titre, message, bouton);
        root.setStyle("-fx-background-color: #e3f2fd; -fx-padding: 50px;");

        // Créer la scène et afficher
        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("JavaFleet - Bataille Navale");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}