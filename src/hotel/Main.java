package hotel;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        Hotel h = new Hotel("Hotel Dunav");
        ubaciPocetnePodatke(h);

        int izbor;
        do {
            System.out.println("\n=== " + h.getNaziv() + " ===");
            System.out.println("1. Prikaži sobe");
            System.out.println("2. Prikaži slobodne sobe za period");
            System.out.println("3. Prikaži goste");
            System.out.println("4. Dodaj gosta");
            System.out.println("5. Dodaj sobu");
            System.out.println("6. Napravi rezervaciju");
            System.out.println("7. Otkaži rezervaciju");
            System.out.println("8. Prikaži rezervacije");
            System.out.println("0. Izlaz");
            izbor = citajInt("Izbor: ");
            try {
                obradi(h, izbor);
            } catch (IllegalArgumentException | IllegalStateException | DateTimeParseException e) {
                System.out.println("Greška: " + (e instanceof DateTimeParseException
                        ? "datum mora biti u formatu GGGG-MM-DD (npr. 2027-07-15)." : e.getMessage()));
            }
        } while (izbor != 0);
        System.out.println("Doviđenja!");
    }

    private static void obradi(Hotel h, int izbor) {
        switch (izbor) {
            case 1: h.ispisiSobe(); break;
            case 2:
                h.ispisiSlobodneSobe(citajDatum("Dolazak (GGGG-MM-DD): "), citajDatum("Odlazak (GGGG-MM-DD): "));
                break;
            case 3: h.ispisiGoste(); break;
            case 4:
                h.dodajGosta(new Gost(citajTekst("Ime i prezime: "), citajTekst("Email: "), citajTekst("Telefon: ")));
                System.out.println("Gost dodat."); break;
            case 5: dodajSobu(h); break;
            case 6:
                System.out.println(h.rezervisi(citajInt("ID gosta: "), citajInt("Broj sobe: "),
                        citajDatum("Dolazak (GGGG-MM-DD): "), citajDatum("Odlazak (GGGG-MM-DD): "),
                        citajInt("Broj gostiju: ")));
                break;
            case 7: System.out.println(h.otkazi(citajInt("ID rezervacije: "))); break;
            case 8: h.ispisiRezervacije(); break;
            case 0: break;
            default: System.out.println("Nepoznata opcija.");
        }
    }

    private static void dodajSobu(Hotel h) {
        System.out.println("Tip sobe: 1 - jednokrevetna, 2 - dvokrevetna, 3 - apartman");
        int tip = citajInt("Tip: ");
        int broj = citajInt("Broj sobe: ");
        double cena = citajDouble("Cena po noći (EUR): ");
        switch (tip) {
            case 1: h.dodajSobu(new JednokrevetnaSoba(broj, cena)); break;
            case 2: h.dodajSobu(new DvokrevetnaSoba(broj, cena, citajTekst("Francuski ležaj (da/ne): ").equalsIgnoreCase("da"))); break;
            case 3: h.dodajSobu(new Apartman(broj, cena, citajTekst("Jacuzzi (da/ne): ").equalsIgnoreCase("da"))); break;
            default: throw new IllegalArgumentException("Nepoznat tip sobe.");
        }
        System.out.println("Soba dodata.");
    }

    private static void ubaciPocetnePodatke(Hotel h) {
        h.dodajSobu(new JednokrevetnaSoba(101, 45));
        h.dodajSobu(new JednokrevetnaSoba(102, 50));
        h.dodajSobu(new DvokrevetnaSoba(201, 75, true));
        h.dodajSobu(new DvokrevetnaSoba(202, 70, false));
        h.dodajSobu(new Apartman(301, 140, true));
        h.dodajGosta(new Gost("Marko Marković", "marko@primer.rs", "064 123 4567"));
        h.dodajGosta(new Gost("Ana Anić", "ana@primer.rs", "063 765 4321"));
    }

    private static String citajTekst(String poruka) {
        System.out.print(poruka);
        return in.nextLine();
    }

    private static LocalDate citajDatum(String poruka) {
        return LocalDate.parse(citajTekst(poruka).trim());
    }

    private static int citajInt(String poruka) {
        while (true) {
            try {
                return Integer.parseInt(citajTekst(poruka).trim());
            } catch (NumberFormatException e) {
                System.out.println("Unesite ceo broj.");
            }
        }
    }

    private static double citajDouble(String poruka) {
        while (true) {
            try {
                return Double.parseDouble(citajTekst(poruka).trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Unesite broj.");
            }
        }
    }
}
