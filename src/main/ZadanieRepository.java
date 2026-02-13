package main;

import java.util.List;

public interface ZadanieRepository {
    void dodajZadanie(String tresc);
    void usunZadanie(int id);
    void ustawWykonane(int id, boolean wykonane);
    List<Zadanie> pobierzWszystkie();
}
