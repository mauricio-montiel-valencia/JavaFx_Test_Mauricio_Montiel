package ProductsFX;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.control.ScrollPane;

public class Products extends VBox {
    
    private TableView<ProductItem> table;
    private ObservableList<ProductItem> data;
    
    public Products() {
        initializeProducts();
    }
    
    private void initializeProducts() {
        makeTable();
    }
    
    private void makeTable() {
        table = new TableView<>();
        data = FXCollections.observableArrayList();
        
        TableColumn<ProductItem, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setPrefWidth(150);
        
        TableColumn<ProductItem, String> typeColumn = new TableColumn<>("Type");
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeColumn.setPrefWidth(150);
        
        TableColumn<ProductItem, String> amountColumn = new TableColumn<>("Amount");
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountColumn.setPrefWidth(100);
        
        TableColumn<ProductItem, String> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceColumn.setPrefWidth(100);
    
        table.getColumns().addAll(nameColumn, typeColumn, amountColumn, priceColumn);
        
        table.setItems(data);
        
        table.setPrefHeight(300);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        ScrollPane scrollPane = new ScrollPane(table);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPrefHeight(350);
        
        this.getChildren().add(scrollPane);
    }
    
    public void addRow(String name, String type, String amount, String price) {
        ProductItem product = new ProductItem(name, type, amount, price);
        data.add(product);
    }
    
    public static class ProductItem {
        private final String name;
        private final String type;
        private final String amount;
        private final String price;
        
        public ProductItem(String name, String type, String amount, String price) {
            this.name = name;
            this.type = type;
            this.amount = amount;
            this.price = price;
        }
        
        public String getName() { return name; }
        public String getType() { return type; }
        public String getAmount() { return amount; }
        public String getPrice() { return price; }
    }
}