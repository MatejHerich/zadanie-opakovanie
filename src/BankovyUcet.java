public class BankovyUcet {
    private Zakaznik zakaznik;
    private static int pocitadlo = 0;
    private int bankovy_ucet;
    private double stav_uctu;
    private String vypis_uctu;
    private static double provizia = 1.1;

    public BankovyUcet(Zakaznik zakaznik,double stav_uctu) {
        this.zakaznik = zakaznik;
        bankovy_ucet = ++pocitadlo;
        setStav_uctu(stav_uctu);
        this.vypis_uctu = "Učet bol úspešne založený a jeho aktuálny stav je "+this.stav_uctu+" EUR \n";
    }

    public void odpocet(){
        this.stav_uctu -= provizia;
        this.vypis_uctu += "Odpočet z účtu "+ this.bankovy_ucet+ " vo výške "+provizia+" EUR \n";
    }

    public void vklad(double suma){
        if(suma>0){
            this.stav_uctu += suma;
            this.vypis_uctu += "Na účet "+ this.bankovy_ucet+ " bol vykonaný vklad  vo výške "+suma+" EUR \n";}
        else
            throw new RuntimeException("Nesprávny vklad");
    }

    public boolean vyber(double suma){
        if((suma>0)&&(this.stav_uctu-suma>=0)){
            this.stav_uctu -= suma;
            this.vypis_uctu += "Z účetu "+ this.bankovy_ucet+ " bol vykonaný výber  vo výške "+suma+" EUR \n";
            return true;}
        else{
            return false;}
    }

    public static void zmenaProvizie(double provizia){
        if(provizia>0)
            BankovyUcet.provizia = provizia;
        else
            BankovyUcet.provizia = 1.1;
    }

    public Zakaznik getZakaznik() {
        return zakaznik;
    }
    public void setZakaznik(Zakaznik zakaznik) {
        this.zakaznik = zakaznik;
    }
    public double getStav_uctu() {
        return stav_uctu;
    }
    public void setStav_uctu(double stav_uctu) {
        if(stav_uctu>0)
            this.stav_uctu = stav_uctu;
        else
            this.stav_uctu = 0;
    }
    public String getVypis_uctu() {
        vypis_uctu += "Aktuálny stav vášho účtu: "+this.stav_uctu+" EUR \n";
        return vypis_uctu;
    }
    public String toString(){
        return getVypis_uctu();
    }
}
