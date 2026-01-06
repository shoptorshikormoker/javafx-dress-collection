package com.seu.embarkinginfx.Controller;

import com.seu.embarkinginfx.HelloApplication;
import com.seu.embarkinginfx.helper.Filehelper;
import com.seu.embarkinginfx.models.Dress;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;


public class DressCollectionController implements Initializable {

    @FXML
    private ChoiceBox<String> cbDressType;

    @FXML
    private ComboBox<String> cbSize;

    @FXML
    private CheckBox chkBoost;

    @FXML
    private ColorPicker cpColor;

    @FXML
    private DatePicker dpPurchaseDate;

    @FXML
    private RadioButton genderMale;

    @FXML
    private ToggleGroup genderToggleGroup;

    @FXML
    private ImageView imgDress;

    @FXML
    private Slider sliderPrice;

    @FXML
    private Spinner<Integer> spQuantity;

    @FXML
    private TextArea txtDetails;

    @FXML
    private PasswordField txtDiscountCode;

    @FXML
    private TextField txtDressName;

    @FXML
    private Label smsError1;

    @FXML
    private Label smsError10;

    @FXML
    private Label smsError11;

    @FXML
    private Label smsError12;

    @FXML
    private Label smsError2;

    @FXML
    private Label smsError3;

    @FXML
    private Label smsError4;

    @FXML
    private Label smsError5;

    @FXML
    private Label smsError6;

    @FXML
    private Label smsError7;

    @FXML
    private Label smsError8;

    @FXML
    private Label smsError9;


    @FXML
    void handleSave(ActionEvent event) {

        clearAllErrorFields();

        String name = txtDressName.getText();
        String type = cbDressType.getValue();
        String size = cbSize.getValue();
        String color = cpColor.getValue().toString();
        double price = sliderPrice.getValue();
        int quantity = (Integer) spQuantity.getValue();
        String discount = txtDiscountCode.getText();
        String gender = genderMale.isSelected() ? "Male" : "Female";
        boolean boosted = chkBoost.isSelected();
        LocalDate purchaseDate = dpPurchaseDate.getValue();
        String details = txtDetails.getText();
        String imagePath = null;
        if (imgDress.getImage() != null) {
            imagePath = imgDress.getImage().getUrl();
        }
        boolean hasError = hasError();
        if (hasError) {
            return;
        }
        boolean isValid = validateDiscountCode(discount);
        if(!isValid){
            return;
        }

        Dress dress = new Dress(name, type, size, color, price, details, purchaseDate, quantity, discount, gender, boosted, imagePath);


        Filehelper filehelper = new Filehelper();
        filehelper.writeToFile("src/main/resources/data/dress.txt", dress.getLine());


        clearAllFields();
        HelloApplication.switchToDressListScene(dress);
    }

    private boolean validateDiscountCode(String discount) {
        try {
            RandomAccessFile raf = new RandomAccessFile("src/main/resources/data/dress.txt", "r");
            String userInputDiscount;
            while ((userInputDiscount = raf.readLine()) != null) {
                String[] splitLine = userInputDiscount.split(",");
                String existingDiscount = splitLine[8];
                if (discount.equals(existingDiscount)) {
                    smsError9.setText("Same code already exixts.");
                    smsError9.setTextFill(Color.RED);
                 return false;
                }
            }
        } catch (FileNotFoundException ex) {
            smsError9.setText("File not found");
            smsError9.setTextFill(Color.RED);
            ex.printStackTrace();
            return false;

        } catch (IOException e) {
            smsError9.setText("Something went wrong.");
            smsError9.setTextFill(Color.RED);
            return false;
        }
        return true;

    }


@FXML
void handleUploadButton(ActionEvent event) {


    FileChooser fileChooser = new FileChooser();
    fileChooser.setTitle("Select Dress Image");

    // Allow only image files
    fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter(
                    "Image Files", "*.png", "*.jpg", "*.jpeg"
            )
    );

    File file = fileChooser.showOpenDialog(null);

    if (file != null) {
        Image image = new Image(file.toURI().toString());
        imgDress.setImage(image);
    }
}

public Boolean hasError() {
    if (txtDressName.getText().isEmpty()) {
        smsError1.setText("Dress name is required.");
        smsError1.setTextFill(Color.RED);
        return true;
    }
    if (cbDressType.getValue() == null) {
        smsError2.setText("Dress type is required.");
        smsError2.setTextFill(Color.RED);
        return true;
    }
    if (cbSize.getValue() == null) {
        smsError3.setText("Available size is required.");
        smsError3.setTextFill(Color.RED);
        return true;
    }
    if (cpColor.getValue() == null) {
        smsError4.setText("Dress color is required");
        smsError4.setTextFill(Color.RED);
        return true;
    }

    if (dpPurchaseDate.getValue() == null ||
            dpPurchaseDate.getValue().isAfter(LocalDate.now())) {
        smsError7.setText("Invalid purchase date");
        smsError7.setTextFill(Color.RED);
        return true;
    }

    if (txtDetails.getText().length() > 50) {
        smsError6.setText("Only 50 characters allowed in details");
        smsError6.setTextFill(Color.RED);
        return true;
    }
    if (spQuantity.getValue() < 0) {
        smsError8.setText("Quantity can't be less than Zero");
        smsError8.setTextFill(Color.RED);
        return true;
    }

    ObservableList<Toggle> genderToggles = genderToggleGroup.getToggles();
    if (genderToggles == null) {
        smsError10.setText("Targeted customer is required.");
        smsError10.setTextFill(Color.RED);
        return true;
    }

    if (imgDress.getImage() == null) {
        smsError11.setText("Picture is required");
        smsError11.setTextFill(Color.RED);
        return true;
    }
    if (sliderPrice.getValue() < 500) {
        smsError5.setText("Price can't be less than 500");
        smsError5.setTextFill(Color.RED);
        return true;
    }

    return false;

}

private void showAlert(String msg) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Validation Error");
    alert.setHeaderText(null);
    alert.setContentText(msg);
    alert.showAndWait();
}

private void clearAllFields() {
    txtDressName.clear();
    txtDetails.clear();
    txtDiscountCode.clear();
    cbDressType.setValue(null);
    cbSize.setValue(null);
    cpColor.setValue(null);
    sliderPrice.setValue(500);
    spQuantity.getValueFactory().setValue(0);
    imgDress.setImage(null);
}

private void clearAllErrorFields() {
    smsError1.setText("");
    smsError2.setText("");
    smsError3.setText("");
    smsError4.setText("");
    smsError5.setText("");
    smsError6.setText("");
    smsError7.setText("");
    smsError8.setText("");
    smsError9.setText("");
    smsError10.setText("");
    smsError11.setText("");
}

@Override
public void initialize(URL url, ResourceBundle resourceBundle) {
    cbDressType.getItems().addAll(
            "Hoodle",
            "Sweater"
    );
    cbSize.getItems().addAll(
            "Small",
            "Medium",
            "Large"
    );
    SpinnerValueFactory<Integer> valueFactory =
            new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 500, 0);

    spQuantity.setValueFactory(valueFactory);
    spQuantity.setEditable(true);


}
}


