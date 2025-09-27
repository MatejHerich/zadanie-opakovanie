public class PolozkaSkladu {
    private int pocet;

    public PolozkaSkladu(int pocet) {
        if(pocet < 0)
            throw new RuntimeException("Chybný vstup");
        this.pocet = pocet;
    }

    public int getPocet() {
        return pocet;
    }

    public void odpocet(int pocet) {
        this.pocet -= pocet;
    }

}
