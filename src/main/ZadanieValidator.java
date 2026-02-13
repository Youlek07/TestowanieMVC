package main;

public class ZadanieValidator {

    public static void walidujTresc(String tresc) {
        if (tresc == null || tresc.isBlank()) {
            throw new IllegalArgumentException("Treść nie może być pusta!");
        }
        if (tresc.length() < 3) {
            throw new IllegalArgumentException("Treść musi mieć min. 3 znaki!");
        }
    }
}
