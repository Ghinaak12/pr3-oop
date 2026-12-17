package guiKursanzeige;

import business.VolkshochschuleModel;
import javafx.stage.Stage;

public class KursAnzeigeControl {

    private KursAnzeigeView kursAnzeigeView;
    private VolkshochschuleModel model;

    public KursAnzeigeControl(Stage stage) {

        this.model = VolkshochschuleModel.getInstance();

        this.kursAnzeigeView = new KursAnzeigeView(stage,this,model);
    }

    public void zeigeVolkshochschulkurseAn() {
        kursAnzeigeView.zeigeVolkshochschulkurseAn(model.getVolkshochschulkurse());
    }
}
