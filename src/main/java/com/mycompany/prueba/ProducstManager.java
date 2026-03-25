package com.mycompany.prueba;

import javafx.application.Application;
import javafx.stage.Stage;

public class ProducstManager extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Window window = new Window();
        window.initializeComponents(primaryStage);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}