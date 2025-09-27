public class Zariadenie {
    private String typ;
    private String znacka;
    private String model;
    private int prikon;
    private int rok_vyroby;
    private double cena;

    public Zariadenie(String znacka, String model, int prikon, int rok_vyroby, double cena) {
        this.znacka = znacka;
        this.model = model;
        if((prikon>=1)&&(prikon<=1000))
            this.prikon = prikon;
        else
            this.prikon = 50;
        if((rok_vyroby>=1900)&&(rok_vyroby<=2025))
            this.rok_vyroby = rok_vyroby;
        else
            this.rok_vyroby = 2020;
        if(cena>0)
            this.cena = cena;
        else
            this.cena = 1.0;
    }

    public void vypocetVeku(){
        System.out.println(2025-this.rok_vyroby);
    }

    public void vypocetSpotreby(int hodiny){
        System.out.println(this.prikon*hodiny/1000);
    }

    public double getCena() {
        return cena;
    }
}
