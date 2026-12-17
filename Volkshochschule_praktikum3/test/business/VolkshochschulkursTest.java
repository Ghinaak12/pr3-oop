package business;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.function.BooleanSupplier;
import org.junit.jupiter.api.Test;

public class VolkshochschulkursTest {

    @Test
    public void testKonstruktor() {

        Volkshochschulkurs kurs = new Volkshochschulkurs("Englisch", 80, "Montag", 17.5f,new String[] {"A1", "A2"});

        BooleanSupplier pruefung =() -> kurs.getKursname().equals("Englisch");

        assertTrue(pruefung);
    }

    @Test
    public void testKonstruktorOhneVorkenntnisse() {

        assertThrows(IllegalArgumentException.class,() -> new Volkshochschulkurs("Englisch", 80, "Montag", 17.5f, null));
    }
}      

