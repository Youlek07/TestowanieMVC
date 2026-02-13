package test;

import main.Zadanie;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ZadanieTest {

    @Test
    void testUstawWykonane() {
        Zadanie z = new Zadanie(1, "Test", false);

        z.setWykonane(true);

        Assertions.assertTrue(z.isWykonane());
    }
}
