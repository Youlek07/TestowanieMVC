package Cwiczenie;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ManagerListyTest {

    private ManagerListy managerListy;

    @BeforeEach
    void setUp() {
        managerListy = new ManagerListy();
    }

    @Test
    void testPustaListaNaPoczatku() {
        int rozmiar = managerListy.pobierzRozmiar();

        assertEquals(0, rozmiar, "Wymiar listy na początku ma wynosić 0");
    }

    @Test
    void testDodajElementPoprawnie() {
        managerListy.dodajElement("A");
        managerListy.dodajElement("B");
        managerListy.dodajElement("C");

        int rozmiar = managerListy.pobierzRozmiar();

        assertEquals(3, rozmiar, "Po dodaniu 3 elementów rozmiar listy ma wynosić 3");
    }
}