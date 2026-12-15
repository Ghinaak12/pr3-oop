package fileCreatorsAbdulkafi;

import java.io.IOException;

public class ConcreteCreatorAB extends ReaderCreatorAbdulkafi {

    @Override
    public ReaderProductAbdulkafi factoryMethod(String typ) throws IOException {
    	
    	if(typ.equals("csv")) {
    		return new ConcreteProductCsv();
    	}else {
    		return new ConcreteProductBtxt();
    	}
        
    	

    }
}

