public class Zakaznik {
    private static int cislo_zakaznika = 0;
    private static double provizia = 1.1;
    private int bankovy_ucet;
    private double stav_uctu;
    private String vypis_uctu;

    public Zakaznik(double stav_uctu){
        cislo_zakaznika++;
        this.bankovy_ucet = cislo_zakaznika;
        if(stav_uctu>0)
            this.stav_uctu = stav_uctu;
        else
            this.stav_uctu = 0;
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

    public void vyber(double suma){
        if((suma>0)&&(this.stav_uctu-suma>=0)){
            this.stav_uctu -= suma;
            this.vypis_uctu += "Z účetu "+ this.bankovy_ucet+ " bol vykonaný výber  vo výške "+suma+" EUR \n";}
        else
            throw new RuntimeException("Nesprávny výber");
    }

    public static void zmenaProvizie(double provizia){
        if(provizia>0)
            Zakaznik.provizia = provizia;
        else
            Zakaznik.provizia = 1.1;
    }

}
