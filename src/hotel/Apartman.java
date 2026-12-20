package hotel;

public class Apartman extends Soba {
    private static final double CENA_CISCENJA = 30.0;
    private boolean jacuzzi;

    public Apartman(int broj, double cenaPoNoci, boolean jacuzzi) {
        super(broj, 4, cenaPoNoci);
        this.jacuzzi = jacuzzi;
    }

    public boolean isJacuzzi() { return jacuzzi; }
    public void setJacuzzi(boolean jacuzzi) { this.jacuzzi = jacuzzi; }

    /** Fiksna naknada za završno čišćenje, 10% popusta za 7 i više noći. */
    @Override
    public double cenaZaNoci(int brojNoci) {
        double ukupno = getCenaPoNoci() * brojNoci;
        if (brojNoci >= 7) {
            ukupno *= 0.90;
        }
        return ukupno + CENA_CISCENJA;
    }

    @Override
    public String tip() { return "Apartman"; }

    @Override
    public String toString() {
        return super.toString() + (jacuzzi ? " + jacuzzi" : "");
    }
}
