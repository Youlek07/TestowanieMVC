package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import main.ZadanieValidator;

class ZadanieValidatorTest {

    @Test
    void testWalidacjaPoprawna() {
        assertDoesNotThrow(() -> ZadanieValidator.walidujTresc("Poprawna treść"));
    }

    @Test
    void testWalidacjaPusta() {
        assertThrows(IllegalArgumentException.class, () -> ZadanieValidator.walidujTresc(""));
    }

    @Test
    void testWalidacjaZaKrotka() {
        assertThrows(IllegalArgumentException.class, () -> ZadanieValidator.walidujTresc("ab"));
    }
}
