package gui;

import business.Volkshochschulkurs;
import business.VolkshochschuleModel;
import javafx.stage.Stage;

import java.io.IOException;

public class VolkshochschuleControl {

    private VolkshochschuleView volkshochschuleView;
    private VolkshochschuleModel volkshochschuleModel;

    public VolkshochschuleControl(Stage primaryStage) {

        this.volkshochschuleModel = VolkshochschuleModel.getInstance();

        this.volkshochschuleView = new VolkshochschuleView(primaryStage, this, volkshochschuleModel);

    }

    public void nehmeVolkshochschulkursAuf(String kursname, int kursbeitrag,
            String wochentag, float startuhrzeit, String[] vorkenntnisse) {

        try {
            volkshochschuleModel.addVolkshochschulkurs(
                    new Volkshochschulkurs(kursname, kursbeitrag,
                    		wochentag, startuhrzeit, vorkenntnisse));
        }
        catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn(exc.getMessage());
        }
    }

    public void zeigeVolkshochschulkurseAn() {
        volkshochschuleView.zeigeVolkshochschulkurseAn(volkshochschuleModel.getVolkshochschulkurse());
    }

    void leseAusDatei(String typ) {

        try {
            if ("csv".equals(typ) || "txt".equals(typ)) {
                volkshochschuleModel.leseAusDatei(typ);
                volkshochschuleView.zeigeInformationsfensterAn("Der Volkshochschulkurs wurde gelesen!");
            }
            else {
                volkshochschuleView.zeigeInformationsfensterAn("Noch nicht implementiert!");
            }
        }
        catch (IOException exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
        }
        catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
        }
    }

    public void schreibeVolkshochschulkurseInCsvDatei() {

        try {
            if (volkshochschuleModel.getVolkshochschulkurse().isEmpty()) {
                volkshochschuleView.zeigeInformationsfensterAn("Bisher wurde kein Volkshochschulkurs aufgenommen!");
                return;
            }
            volkshochschuleModel.schreibeVolkshochschulkurseInCsvDatei();
            volkshochschuleView.zeigeInformationsfensterAn("Die Volkshochschulkurse wurden gespeichert!");
        }
        catch (Exception exc) {
            volkshochschuleView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
        }
    }


}

