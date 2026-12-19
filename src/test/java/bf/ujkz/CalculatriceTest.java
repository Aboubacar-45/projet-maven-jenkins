package bf.ujkz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatriceTest {

    @Test
    void testerAddition() {
        Calculatrice calculatrice = new Calculatrice();
        assertEquals(10, calculatrice.additionner(4, 6));
    }

    @Test
    void testerSoustraction() {
        Calculatrice calculatrice = new Calculatrice();
        assertEquals(2, calculatrice.soustraire(6, 4));
    }
}
