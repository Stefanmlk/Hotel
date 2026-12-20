package hotel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private final String naziv;
    private final List<Soba> sobe = new ArrayList<>();
    private final List<Gost> gosti = new ArrayList<>();
    private final List<Rezervacija> rezervacije = new ArrayList<>();

    public Hotel(String naziv) { this.naziv = naziv; }

    public String getNaziv() { return naziv; }

    public void dodajSobu(Soba s) {
        if (nadjiSobu(s.getBroj()) != null) {
            throw new IllegalArgumentException("Soba sa brojem " + s.getBroj() + " već postoji.");
        }
        sobe.add(s);
    }

    public void dodajGosta(Gost g) { gosti.add(g); }

    public Soba nadjiSobu(int broj) {
        for (Soba s : sobe) if (s.getBroj() == broj) return s;
        return null;
    }

    public Gost nadjiGosta(int id) {
        for (Gost g : gosti) if (g.getId() == id) return g;
        return null;
    }

    public Rezervacija nadjiRezervaciju(int id) {
        for (Rezervacija r : rezervacije) if (r.getId() == id) return r;
        return null;
    }

    public String rezervisi(int gostId, int brojSobe, LocalDate dolazak, LocalDate odlazak, int brojGostiju) {
        Gost g = nadjiGosta(gostId);
        Soba s = nadjiSobu(brojSobe);
        if (g == null) return "Gost ne postoji.";
        if (s == null) return "Soba ne postoji.";

        Rezervacija r = new Rezervacija(g, s, dolazak, odlazak, brojGostiju); // validira podatke
        if (!s.jeSlobodna(dolazak, odlazak)) {
            return "Soba " + brojSobe + " je zauzeta u tom periodu.";
        }
        s.dodajRezervaciju(r);
        rezervacije.add(r);
        return "Rezervacija uspešna!\n" + r;
    }

    public String otkazi(int rezervacijaId) {
        Rezervacija r = nadjiRezervaciju(rezervacijaId);
        if (r == null) return "Rezervacija ne postoji.";
        r.otkazi();
        r.getSoba().ukloniRezervaciju(r);
        return "Rezervacija #" + rezervacijaId + " je otkazana.";
    }

    public void ispisiSobe() {
        if (sobe.isEmpty()) System.out.println("(nema soba)");
        for (Soba s : sobe) System.out.println(s); // polimorfizam
    }

    public void ispisiSlobodneSobe(LocalDate od, LocalDate doDatuma) {
        if (od == null || doDatuma == null || !doDatuma.isAfter(od)) {
            throw new IllegalArgumentException("Period nije ispravan.");
        }
        int broj = 0;
        int noci = (int) java.time.temporal.ChronoUnit.DAYS.between(od, doDatuma);
        for (Soba s : sobe) {
            if (s.jeSlobodna(od, doDatuma)) {
                System.out.println(s + " -> ukupno " + String.format("%.2f", s.cenaZaNoci(noci)) + " EUR");
                broj++;
            }
        }
        if (broj == 0) System.out.println("Nema slobodnih soba u tom periodu.");
    }

    public void ispisiGoste() {
        if (gosti.isEmpty()) System.out.println("(nema gostiju)");
        for (Gost g : gosti) System.out.println(g);
    }

    public void ispisiRezervacije() {
        if (rezervacije.isEmpty()) System.out.println("(nema rezervacija)");
        for (Rezervacija r : rezervacije) System.out.println(r);
    }
}
