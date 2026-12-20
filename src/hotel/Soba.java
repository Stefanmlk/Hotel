package hotel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Apstraktna roditeljska klasa za sve vrste soba. */
public abstract class Soba implements Rezervabilno {
    private final int broj;
    private final int kapacitet;
    private double cenaPoNoci;
    private final List<Rezervacija> rezervacije = new ArrayList<>();

    public Soba(int broj, int kapacitet, double cenaPoNoci) {
        if (broj <= 0) {
            throw new IllegalArgumentException("Broj sobe mora biti pozitivan.");
        }
        if (kapacitet < 1 || kapacitet > 10) {
            throw new IllegalArgumentException("Kapacitet mora biti između 1 i 10.");
        }
        this.broj = broj;
        this.kapacitet = kapacitet;
        setCenaPoNoci(cenaPoNoci);
    }

    public int getBroj() { return broj; }
    public int getKapacitet() { return kapacitet; }
    public double getCenaPoNoci() { return cenaPoNoci; }

    public void setCenaPoNoci(double cenaPoNoci) {
        if (cenaPoNoci <= 0) {
            throw new IllegalArgumentException("Cena mora biti pozitivna.");
        }
        this.cenaPoNoci = cenaPoNoci;
    }

    // Svaka vrsta sobe ove metode definiše na svoj način
    public abstract double cenaZaNoci(int brojNoci);
    public abstract String tip();

    @Override
    public boolean jeSlobodna(LocalDate od, LocalDate doDatuma) {
        for (Rezervacija r : rezervacije) {
            if (!r.isOtkazana() && r.preklapa(od, doDatuma)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void dodajRezervaciju(Rezervacija rezervacija) { rezervacije.add(rezervacija); }

    @Override
    public void ukloniRezervaciju(Rezervacija rezervacija) { rezervacije.remove(rezervacija); }

    @Override
    public String toString() {
        return "Soba " + broj + " [" + tip() + ", kapacitet: " + kapacitet
                + ", " + cenaPoNoci + " EUR/noć]";
    }
}
