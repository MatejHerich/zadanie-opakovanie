public class Zariadenie {
    private String typ;
    private String znacka;
    private String model;
    private int prikon;
    private int rok_vyroby;
    private double cena;

    public Zariadenie(String znacka, String model, int prikon, int rok_vyroby, double cena) {
        setZnacka(znacka);
        setModel(model);
        setPrikon(prikon);
        setRok_vyroby(rok_vyroby);
        setCena(cena);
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
    public String getTyp() {return typ;}
    public String getZnacka() {return znacka;}
    public String getModel() {return model;}
    public int getPrikon() {return prikon;}
    public int getRok_vyroby() {return rok_vyroby;}

    public void setCena(double cena) {
        if(cena>0)
            this.cena = cena;
        else
            this.cena = 1.0;
    }
    public void setTyp(String typ) {this.typ = typ;}
    public void setModel(String model) {this.model = model;}
    public void setPrikon(int prikon) {
        if((prikon>=1)&&(prikon<=1000))
            this.prikon = prikon;
        else
            this.prikon = 50;
    }
    public void setZnacka(String znacka) {this.znacka = znacka;}
    public void setRok_vyroby(int rok_vyroby) {
        if((rok_vyroby>=1900)&&(rok_vyroby<=2025))
            this.rok_vyroby = rok_vyroby;
        else
            this.rok_vyroby = 2020;
    }
    public String toString(){
        return "Zariadenie {" +
                "typ='" + typ + '\'' +
                ", znacka='" + znacka + '\'' +
                ", model='" + model + '\'' +
                ", prikon=" + prikon + " W" +
                ", rok_vyroby=" + rok_vyroby +
                ", cena=" + cena + " €" +
                '}';
    }
}
