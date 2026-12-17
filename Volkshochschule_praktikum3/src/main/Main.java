package main;

import gui.VolkshochschuleControl;
import guiKursanzeige.KursAnzeigeControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        new VolkshochschuleControl(primaryStage);

        Stage fensterKursAnzeige = new Stage();
        new KursAnzeigeControl(fensterKursAnzeige);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

//Englisch1,15,Montag,16,keine