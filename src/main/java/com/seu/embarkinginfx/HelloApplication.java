package com.seu.embarkinginfx;

import com.seu.embarkinginfx.Controller.DressListController;
import com.seu.embarkinginfx.models.Dress;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage stage;
    @Override
    public void start(Stage stage) throws IOException {
        this.stage =  stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("dressList.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
    public static void switchToDressListScene(Dress dress){
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("dressList.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            DressListController controller = fxmlLoader.getController();
            controller.setDress(dress);

            stage.setScene(scene);
            stage.setTitle("Dress List");
        }catch (IOException e) {
            IO.println("Failed to load FXML");
            e.printStackTrace();
        }
    }


}
