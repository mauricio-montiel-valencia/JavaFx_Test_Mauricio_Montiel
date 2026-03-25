
package com.mycompany.prueba;

import CategoryFX.Category;
import ProductsFX.Products;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Window {
    
    private TextField nameTXT;
    private TextField amountTXT;
    private TextField priceTXT;
    private Button insertButton;
    private String comboBoxValue;
    
    private Products products;
    private Category category;
    private Stage primaryStage;
    
    public void initializeComponents(Stage stage) {
        this.primaryStage = stage;
        
        category = new Category();
        products = new Products();
        
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setAlignment(Pos.TOP_CENTER);
    
        Label titleLabel = new Label("Products Register");
        titleLabel.setFont(Font.font("Times New Roman", FontWeight.BOLD, 24));
      
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(15);
        gridPane.setAlignment(Pos.CENTER);
        
        Label nameLabel = new Label("Name:");
        Label typeLabel = new Label("Type:");
        Label amountLabel = new Label("Amount:");
        Label priceLabel = new Label("Price:");
        
        nameTXT = new TextField();
        nameTXT.setPrefWidth(200);
        amountTXT = new TextField();
        amountTXT.setPrefWidth(200);
        priceTXT = new TextField();
        priceTXT.setPrefWidth(200);
        
        insertButton = new Button("Insert");
        insertButton.setPrefWidth(150);
     
        gridPane.add(nameLabel, 0, 0);
        gridPane.add(nameTXT, 1, 0);
        
        gridPane.add(typeLabel, 0, 1);
        gridPane.add(category, 1, 1);
        
        gridPane.add(amountLabel, 0, 2);
        gridPane.add(amountTXT, 1, 2);
        
        gridPane.add(priceLabel, 0, 3);
        gridPane.add(priceTXT, 1, 3);
        
        gridPane.add(insertButton, 1, 4);
        
        VBox tableContainer = new VBox();
        tableContainer.setAlignment(Pos.CENTER);
        tableContainer.getChildren().add(products);
        
        mainLayout.getChildren().addAll(titleLabel, gridPane, tableContainer);
        
        Scene scene = new Scene(mainLayout, 800, 600);
        primaryStage.setTitle("Products Manager");
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
        
        addActionListener();
    }
    
    private void addActionListener() {
        insertButton.setOnAction(event -> {
            String name = nameTXT.getText().trim();
            String amount = amountTXT.getText().trim();
            String price = priceTXT.getText().trim();
            
            if (name.isEmpty() || amount.isEmpty() || price.isEmpty()) {
                showAlert("Error", "One or several Text Fields are empty", 
                         Alert.AlertType.INFORMATION);
                return;
            } else {
                comboBoxValue = category.getComboBoxValue();
                products.addRow(nameTXT.getText(), comboBoxValue, 
                               amountTXT.getText(), priceTXT.getText());
                
                clearFields();
            }
        });
    }
    
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void clearFields() {
        nameTXT.clear();
        amountTXT.clear();
        priceTXT.clear();
    }
}
