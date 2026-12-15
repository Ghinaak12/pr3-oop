package guiKursanzeige;

import business.Observer;
import business.VolkshochschuleModel;
import javafx.stage.Stage;

public class KursAnzeigeControl implements Observer {

    private KursAnzeigeView kursAnzeigeView;
    private VolkshochschuleModel model;

    public KursAnzeigeControl(Stage stage) {

        this.model = VolkshochschuleModel.getInstance();

        this.kursAnzeigeView = new KursAnzeigeView(
                stage,
                this,
                model
        );

        this.model.addObserver(this);

        this.update();
    }

    @Override
    public void update() {

        if (model.getVolkshochschulkurs() != null) {
            kursAnzeigeView.zeigeAn(
                    model.getVolkshochschulkurs()
                            .gibVolkshochschuleZurueck(' ')
            );
        }
        else {
            kursAnzeigeView.zeigeAn("");
        }
    }

    public void zeigeVolkshochschulkursAn() {
        this.update();
    }
}

