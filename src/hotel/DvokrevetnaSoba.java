package hotel;

public class DvokrevetnaSoba extends Soba {
    private boolean francuskiLezaj;

    public DvokrevetnaSoba(int broj, double cenaPoNoci, boolean francuskiLezaj) {
        super(broj, 2, cenaPoNoci);
        this.francuskiLezaj = francuskiLezaj;
    }

    public boolean isFrancuskiLezaj() { return francuskiLezaj; }
    public void setFrancuskiLezaj(boolean francuskiLezaj) { this.francuskiLezaj = francuskiLezaj; }

    /** Nema popusta, ali je doručak za dvoje uključen u cenu. */
    @Override
    public double cenaZaNoci(int brojNoci) {
        return getCenaPoNoci() * brojNoci;
    }

    @Override
    public String tip() { return "Dvokrevetna"; }

    @Override
    public String toString() {
        return super.toString() + (francuskiLezaj ? " francuski ležaj" : " dva odvojena kreveta");
    }
}
