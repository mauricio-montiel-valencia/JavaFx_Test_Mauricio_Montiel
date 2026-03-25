package CategoryFX;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;

public class Category extends HBox {
    
    private ComboBox<String> comboBox;
    
    public Category() {
        initializeCategory();
    }
    
    private void initializeCategory() {
        createComboBox();
        this.getChildren().add(comboBox);
    }
    
    private void createComboBox() {
        ObservableList<String> items = FXCollections.observableArrayList(
            "Food", "Clothes", "Liquids", "Snacks", "Furnitures"
        );
        
        comboBox = new ComboBox<>(items);
        comboBox.setPrefWidth(200);
        comboBox.setPromptText("Select a category...");
        
        // Seleccionar el primer elemento por defecto (opcional)
        if (!items.isEmpty()) {
            comboBox.setValue(items.get(0));
        }
    }
    
    public String getComboBoxValue() {
        return comboBox.getValue();
    }
}
