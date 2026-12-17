package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import fileCreatorsAbdulkafi.ConcreteCreatorAB;
import fileCreatorsAbdulkafi.ReaderCreatorAbdulkafi;
import fileCreatorsAbdulkafi.ReaderProductAbdulkafi;

public class VolkshochschuleModel implements Observable {

    private ArrayList<Volkshochschulkurs> volkshochschulkurse =new ArrayList<Volkshochschulkurs>();

    private static VolkshochschuleModel instance = new VolkshochschuleModel();
    private ArrayList<Observer> observers = new ArrayList<Observer>();

    private VolkshochschuleModel() {
    }

    public static VolkshochschuleModel getInstance() {
        return instance;
    }

    public void leseAusDatei(String typ) throws IOException {

        ReaderCreatorAbdulkafi cr = new ConcreteCreatorAB();
        ReaderProductAbdulkafi pr = cr.factoryMethod(typ);

        String[] zeile = pr.leseAusDatei();

        this.addVolkshochschulkurs(new Volkshochschulkurs(
                zeile[0],
                Integer.parseInt(zeile[1]),
                zeile[2],
                Float.parseFloat(zeile[3]),
                zeile[4].split("_")
        ));

        pr.schliesseDatei();
    }

    public void schreibeVolkshochschulkurseInCsvDatei() throws IOException {

        BufferedWriter aus = new BufferedWriter(new FileWriter("VolkshochschulkurseAusgabe.csv", false));

        for (Volkshochschulkurs kurs : volkshochschulkurse) {
            aus.write(kurs.gibVolkshochschuleZurueck(';'));
        }

        aus.close();
    }

    public ArrayList<Volkshochschulkurs> getVolkshochschulkurse() {
        return volkshochschulkurse;
    }

    public void addVolkshochschulkurs(Volkshochschulkurs volkshochschulkurs) {
        this.volkshochschulkurse.add(volkshochschulkurs);
        this.notifyObservers();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
}

