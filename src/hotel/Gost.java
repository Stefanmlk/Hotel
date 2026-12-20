package hotel;

public class Gost {
    private static int brojac = 1;

    private final int id;
    private String imePrezime;
    private String email;
    private String telefon;

    public Gost(String imePrezime, String email, String telefon) {
        setImePrezime(imePrezime);
        setEmail(email);
        setTelefon(telefon);
        this.id = brojac++; // ID se dodeljuje tek kad su podaci ispravni
    }

    public int getId() { return id; }
    public String getImePrezime() { return imePrezime; }
    public String getEmail() { return email; }
    public String getTelefon() { return telefon; }

    public void setImePrezime(String imePrezime) {
        if (imePrezime == null || imePrezime.trim().length() < 3) {
            throw new IllegalArgumentException("Ime i prezime moraju imati bar 3 karaktera.");
        }
        this.imePrezime = imePrezime.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@") || email.startsWith("@") || email.endsWith("@")) {
            throw new IllegalArgumentException("Email nije ispravan.");
        }
        this.email = email.trim();
    }

    public void setTelefon(String telefon) {
        if (telefon == null || !telefon.trim().matches("\\+?[0-9 /-]{6,15}")) {
            throw new IllegalArgumentException("Telefon nije ispravan (6-15 cifara).");
        }
        this.telefon = telefon.trim();
    }

    @Override
    public String toString() {
        return "[" + id + "] " + imePrezime + " <" + email + ">, tel: " + telefon;
    }
}
