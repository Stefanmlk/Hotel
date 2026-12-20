package hotel;

import java.time.LocalDate;

/** Interfejs za sve što može da se rezerviše za određeni period. */
public interface Rezervabilno {
    boolean jeSlobodna(LocalDate od, LocalDate doDatuma);
    void dodajRezervaciju(Rezervacija rezervacija);
    void ukloniRezervaciju(Rezervacija rezervacija);
}
