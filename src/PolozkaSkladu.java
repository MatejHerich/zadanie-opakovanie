public class PolozkaSkladu {
    private int pocet;

    public PolozkaSkladu(int pocet) {
        setPocet(pocet);
    }

    public int getPocet() {
        return pocet;
    }

    public void setPocet(int pocet) {
        if(pocet < 0)
            throw new RuntimeException("Chybný vstup");
        this.pocet = pocet;
    }

    public void odpocet(int pocet) {
        this.pocet -= pocet;
    }

    public String toString() {
        return "počet kusov: " + pocet;
    }

}
