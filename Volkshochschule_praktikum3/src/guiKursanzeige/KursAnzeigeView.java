package guiKursanzeige;

import business.Observer;
import business.Volkshochschulkurs;
import business.VolkshochschuleModel;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class KursAnzeigeView implements Observer {

    private Pane pane = new Pane();
    private Label lblAnzeige = new Label("Anzeige Volkshochschulkurse");
    private TextArea txtAnzeige = new TextArea();
    private Button btnAnzeige = new Button("Anzeige");

    private KursAnzeigeControl kursAnzeigeControl;
    private VolkshochschuleModel model;

    public KursAnzeigeView(Stage primaryStage,KursAnzeigeControl kursAnzeigeControl,VolkshochschuleModel model) {

        this.kursAnzeigeControl = kursAnzeigeControl;
        this.model = model;

        Scene scene = new Scene(this.pane, 500, 330);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Anzeige von Volkshochschulkursen");
        primaryStage.show();

        this.initKomponenten();
        this.initListener();
        this.model.addObserver(this);
        this.update();
    }

    public void initKomponenten() {

        lblAnzeige.setLayoutX(280);
        lblAnzeige.setLayoutY(40);

        Font font = new Font("Arial", 20);
        lblAnzeige.setFont(font);
        lblAnzeige.setStyle("-fx-font-weight: bold;");

        txtAnzeige.setLayoutX(280);
        txtAnzeige.setLayoutY(90);
        txtAnzeige.setPrefWidth(190);
        txtAnzeige.setPrefHeight(170);
        txtAnzeige.setEditable(false);

        btnAnzeige.setLayoutX(280);
        btnAnzeige.setLayoutY(275);

        pane.getChildren().addAll(lblAnzeige, txtAnzeige, btnAnzeige);
    }

    public void initListener() {
        btnAnzeige.setOnAction(e -> {
            kursAnzeigeControl.zeigeVolkshochschulkurseAn();
        });
    }

    public void zeigeVolkshochschulkurseAn(
            java.util.ArrayList<Volkshochschulkurs> kurse) {

        StringBuffer text = new StringBuffer();

        if (this.model.getVolkshochschulkurse().size() > 0) {
            for (Volkshochschulkurs kurs : kurse) {
                text.append(kurs.gibVolkshochschuleZurueck(' '));
                text.append("\n");
            }
        }
        txtAnzeige.setText(text.toString());
    }
    @Override
    public void update() {
        this.zeigeVolkshochschulkurseAn(this.model.getVolkshochschulkurse());
    }
}

