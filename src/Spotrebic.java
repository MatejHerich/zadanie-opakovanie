public class Spotrebic extends Zariadenie{
    private String typ;
    private int kap;
    public Spotrebic(String znacka, String model, int prikon, int rok_vyroby, double cena, String typ,int kap){
        super(znacka, model, prikon, rok_vyroby, cena);
        this.typ = typ;
        if((kap>0)&&(kap<1000))
            this.kap = kap;
        else
            this.kap = 10;
    }
}
