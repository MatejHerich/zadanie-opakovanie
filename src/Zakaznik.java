public class Zakaznik {
    private String meno;
    private static int cislo_zakaznika = 0;
    private int cislo;
    private BankovyUcet ucet;

    public Zakaznik(String meno) {
        setMeno(meno);
        cislo_zakaznika++;
        this.cislo = cislo_zakaznika;
    }

    public String toString(){
        return meno+", cislo: "+cislo_zakaznika;
    }

    public String getMeno(){
        return this.meno;
    }
    public void setMeno(String meno){
        this.meno = meno;
    }
    public void setUcet(BankovyUcet ucet){
        this.ucet = ucet;
    }
    public BankovyUcet getUcet(){
        return this.ucet;
    }
}
