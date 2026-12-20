package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rezervacija {
    private static int brojac = 1;

    private final int id;
    private final Gost gost;
    private final Soba soba;
    private final LocalDate dolazak;
    private final LocalDate odlazak;
    private final int brojGostiju;
    private boolean otkazana;

    public Rezervacija(Gost gost, Soba soba, LocalDate dolazak, LocalDate odlazak, int brojGostiju) {
        if (gost == null || soba == null) {
            throw new IllegalArgumentException("Gost i soba su obavezni.");
        }
        if (dolazak == null || odlazak == null) {
            throw new IllegalArgumentException("Datumi su obavezni.");
        }
        if (dolazak.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Datum dolaska ne može biti u prošlosti.");
        }
        if (!odlazak.isAfter(dolazak)) {
            throw new IllegalArgumentException("Odlazak mora biti posle dolaska.");
        }
        if (brojGostiju < 1 || brojGostiju > soba.getKapacitet()) {
            throw new IllegalArgumentException("Broj gostiju mora biti između 1 i " + soba.getKapacitet() + ".");
        }
        this.gost = gost;
        this.soba = soba;
        this.dolazak = dolazak;
        this.odlazak = odlazak;
        this.brojGostiju = brojGostiju;
        this.id = brojac++;
    }

    public int getId() { return id; }
    public Gost getGost() { return gost; }
    public Soba getSoba() { return soba; }
    public LocalDate getDolazak() { return dolazak; }
    public LocalDate getOdlazak() { return odlazak; }
    public boolean isOtkazana() { return otkazana; }

    public int brojNoci() { return (int) ChronoUnit.DAYS.between(dolazak, odlazak); }

    /** Cena se računa polimorfno - zavisi od vrste sobe. */
    public double ukupnaCena() { return soba.cenaZaNoci(brojNoci()); }

    public boolean preklapa(LocalDate od, LocalDate doDatuma) {
        return dolazak.isBefore(doDatuma) && od.isBefore(odlazak);
    }

    public void otkazi() {
        if (otkazana) {
            throw new IllegalStateException("Rezervacija je već otkazana.");
        }
        otkazana = true;
    }

    @Override
    public String toString() {
        return "#" + id + " " + gost.getImePrezime() + " | soba " + soba.getBroj()
                + " (" + soba.tip() + ") | " + dolazak + " -> " + odlazak
                + " | " + brojNoci() + " noći | " + brojGostiju + " gost(a) | "
                + String.format("%.2f", ukupnaCena()) + " EUR"
                + (otkazana ? " [OTKAZANA]" : "");
    }
}
