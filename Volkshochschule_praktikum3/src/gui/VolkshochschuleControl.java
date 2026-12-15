package gui;

import business.Observer;
import business.Volkshochschulkurs;
import business.VolkshochschuleModel;
import javafx.stage.Stage;

import java.io.IOException;

public class VolkshochschuleControl implements Observer {

    private VolkshochschuleView volkshochschuleView;
    private VolkshochschuleModel volkshochschuleModel;

    public VolkshochschuleControl(Stage primaryStage) {

        this.volkshochschuleModel =VolkshochschuleModel.getInstance();

        this.volkshochschuleView = new VolkshochschuleView(primaryStage, this, volkshochschuleModel);

        this.volkshochschuleModel.addObserver(this);
    }

    public void nehmeVolkshochschulkursAuf(String kursname,int kursbeitrag,String wochentag,float startuhrzeit,String[] vorkenntnisse) {

        try {
            volkshochschuleModel.setVolkshochschulkurs(new Volkshochschulkurs(kursname,kursbeitrag,wochentag,startuhrzeit,vorkenntnisse));
        }
        catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn(exc.getMessage());
        }
    }
   

    public void zeigeVolkshochschulkurseAn() {

        if (volkshochschuleModel.getVolkshochschulkurs() != null) {
            volkshochschuleView.zeigeAn(volkshochschuleModel.getVolkshochschulkurs().gibVolkshochschuleZurueck(' '));
        }
        else {
            volkshochschuleView.zeigeAn("");
        }
    }

    void leseAusDatei(String typ) {

        try {
            if ("csv".equals(typ) || "txt".equals(typ)) {

                volkshochschuleModel.leseAusDatei(typ);

                volkshochschuleView.zeigeInformationsfensterAn("Der Volkshochschulkurs wurde gelesen!");
            }else {
                volkshochschuleView.zeigeInformationsfensterAn("Noch nicht implementiert!");
            }
        }catch (IOException exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
        }catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
        }
    }

    public void schreibeVolkshochschulkurseInCsvDatei() {

        try {
            volkshochschuleModel.schreibeVolkshochschulkurseInCsvDatei();

            volkshochschuleView.zeigeInformationsfensterAn("Der Volkshochschulkurs wurde gespeichert!");
        }catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
        }
    }

    @Override
    public void update() {
        this.zeigeVolkshochschulkurseAn();
    }
}
