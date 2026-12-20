package hotel;

public class JednokrevetnaSoba extends Soba {
    public JednokrevetnaSoba(int broj, double cenaPoNoci) {
        super(broj, 1, cenaPoNoci);
    }

    /** 5% popusta za boravak od 5 i više noći. */
    @Override
    public double cenaZaNoci(int brojNoci) {
        double ukupno = getCenaPoNoci() * brojNoci;
        return brojNoci >= 5 ? ukupno * 0.95 : ukupno;
    }

    @Override
    public String tip() { return "Jednokrevetna"; }
}
