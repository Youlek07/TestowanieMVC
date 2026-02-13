package main;

import java.awt.event.*;

public class Controller {

    private final ZadanieRepository model;
    private final View view;

    public Controller(ZadanieRepository model, View view) {
        this.model = model;
        this.view = view;

        view.addDodajListener(new DodajListener());
        view.addUsunListener(new UsunListener());

        odswiezListe();
    }

    private void odswiezListe() {
        view.setLista(model.pobierzWszystkie());
    }

    public class DodajListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String tresc = view.getNoweZadanieText();

                ZadanieValidator.walidujTresc(tresc);

                model.dodajZadanie(tresc);
                odswiezListe();

            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            } catch (Exception ex) {
                view.showError("Błąd połączenia z bazą!");
            }
        }
    }

    class UsunListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                Integer id = view.getSelectedId();

                if (id == null) {
                    throw new IllegalArgumentException("Zaznacz zadanie do usunięcia!");
                }

                model.usunZadanie(id);
                odswiezListe();

            } catch (IllegalArgumentException ex) {
                view.showError(ex.getMessage());
            } catch (Exception ex) {
                view.showError("Błąd połączenia z bazą!");
            }
        }
    }
}
