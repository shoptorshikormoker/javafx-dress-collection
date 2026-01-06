package com.seu.embarkinginfx.Controller;

import com.seu.embarkinginfx.models.Dress;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;


public class DressListController implements Initializable {

    private Dress dress;

    private Boolean showDiscountCode = false;

    @FXML
    private TextField searchField;

    @FXML
    private Label availableQualityLabel;
    @FXML
    private Label avaliableQuantity;

    @FXML
    private Label boost;

    @FXML
    private Label date;

    @FXML
    private Label discountCode;

    @FXML
    private Label dressColor;

    @FXML
    private Label dressDetalis;

    @FXML
    private Label dressName;

    @FXML
    private Label dressPrice;

    @FXML
    private Label dressSize;

    @FXML
    private Label dressType;

    @FXML
    private Label errorSmsLabel;

    @FXML
    private Label errorSmsLabel2;

    @FXML
    private Label targatedCustomer;

    @FXML
    private Button showHideButton;

    @FXML
    private TableView<Dress> dresstable;

    @FXML
    private TableColumn<Dress, String> nameCol;

    @FXML
    private TableColumn<Dress, String> typeCol;

    @FXML
    private TableColumn<Dress, String> colorCol;

    @FXML
    private TableColumn<Dress, Integer> quantityCol;

    @FXML
    private TableColumn<Dress, Double> priceCol;

    @FXML
    private TableColumn<Dress, LocalDate> dateCol;

    @FXML
    private TableColumn<Dress, Boolean> boostCol;



    @FXML
    void backButton(ActionEvent event) {

    }

    @FXML
    void deleteButton(ActionEvent event) {

    }

    @FXML
    void editButton(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Coming Soon");
        alert.setHeaderText(null);
        alert.setContentText("Feature is coming soon.");

        alert.showAndWait();
    }

    @FXML
    void toggleShowHideButton(ActionEvent event) {
        if (!this.showDiscountCode) {
            this.discountCode.setText(this.dress.getDiscountCode());
            this.showHideButton.setText("Hide");
            this.showDiscountCode = true;
        } else {
            this.discountCode.setText("********");
            this.showHideButton.setText("Show");
            this.showDiscountCode = false;
        }
    }

    public Dress getDress() {
        return dress;
    }

    public void setDress(Dress dress) {
        this.dress = dress;
        if (this.dress != null) {
            this.showDefaultData();
        }
    }

    private void showDefaultData() {
        dressName.setText(dress.getName());
        dressPrice.setText(String.valueOf(dress.getPrice()));
        dressSize.setText(dress.getSize());
        dressColor.setText(dress.getColor());
        dressDetalis.setText(dress.getDetails());
        dressType.setText(dress.getType());
        discountCode.setText("********");
        avaliableQuantity.setText(String.valueOf(dress.getQuantity()));
        if (this.dress.getQuantity() < 10) {
            avaliableQuantity.setTextFill(Color.RED);
            availableQualityLabel.setTextFill(Color.RED);
        } else {
            avaliableQuantity.setTextFill(Color.BLACK);
            availableQualityLabel.setTextFill(Color.BLACK);
        }
        date.setText(String.valueOf(dress.getPurchaseDate()));
        boost.setText(String.valueOf(dress.isFacebookBoost()));
        targatedCustomer.setText(dress.getGender());
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<Dress> dressList = FXCollections.observableArrayList();

        try {
            RandomAccessFile raf = new RandomAccessFile("src/main/resources/data/dress.txt", "r");
            String line;
            while ((line = raf.readLine()) != null) {
                String[] splitLine = line.split(",");
                double price = Double.parseDouble(splitLine[4]);
                LocalDate date = LocalDate.parse(splitLine[6]);
                int quantity = Integer.parseInt(splitLine[7]);
                boolean boost = Boolean.parseBoolean(splitLine[10]);
                Dress dress = new Dress(
                        splitLine[0],
                        splitLine[1],
                        splitLine[2],
                        splitLine[3],
                        price,
                        splitLine[5],
                        date,
                        quantity,
                        splitLine[8],
                        splitLine[9],
                        boost,
                        splitLine[11]
                );
                dressList.add(dress);

            }

            nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
            typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
            colorCol.setCellValueFactory(new PropertyValueFactory<>("color"));
            quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
            dateCol.setCellValueFactory(new PropertyValueFactory<>("purchaseDate"));
            boostCol.setCellValueFactory(new PropertyValueFactory<>("facebookBoost"));

            dresstable.setItems(dressList);

            dresstable.getSelectionModel()
                    .selectedItemProperty()
                    .addListener((obs, oldDress, selectedDress) -> {
                        if (selectedDress != null) {
                            showSelectedDress(selectedDress);
                        }
                    });

        } catch (FileNotFoundException ex) {
            IO.println("File not found");
            ex.printStackTrace();
            return;
        } catch (IOException e) {
            IO.println("Something went wrong.");
            e.printStackTrace();
            return;
        }


    }

    private void showSelectedDress(Dress dress) {

        dressName.setText(dress.getName());
        dressType.setText(dress.getType());
        dressSize.setText(dress.getSize());
        dressColor.setText(dress.getColor());

        dressPrice.setText(String.valueOf(dress.getPrice()));
        dressDetalis.setText(dress.getDetails());

        date.setText(dress.getPurchaseDate() != null ? dress.getPurchaseDate().toString() : "");
        avaliableQuantity.setText(String.valueOf(dress.getQuantity()));

        discountCode.setText(dress.getDiscountCode() != null ? dress.getDiscountCode() : "N/A");

        targatedCustomer.setText(dress.getGender());

        boost.setText(dress.isFacebookBoost() ? "Yes" : "No");
    }
}
