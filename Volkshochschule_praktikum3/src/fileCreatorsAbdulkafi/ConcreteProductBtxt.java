package fileCreatorsAbdulkafi;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteProductBtxt extends ReaderProductAbdulkafi {

    private BufferedReader ein;

    public ConcreteProductBtxt() throws IOException {
        ein = new BufferedReader(new FileReader("Volkshochschulkurse.txt"));
    }

    @Override
    public String[] leseAusDatei() throws IOException {
    	
        String[] zeile = new String[5];
        for (int i = 0; i < zeile.length; i++) {
            zeile[i] = ein.readLine();
         
        }
        return zeile;
    }

    @Override
    public void schliesseDatei() throws IOException {
        ein.close();
    }
}