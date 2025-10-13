public class Spotrebic extends Zariadenie{
    private String typ;
    private int kap;
    public Spotrebic(String znacka, String model, int prikon, int rok_vyroby, double cena, String typ,int kap){
        super(znacka, model, prikon, rok_vyroby, cena);
        setTyp(typ);
        setKap(kap);
    }

    public String getTyp(){
        return typ;
    }
    public int getKap(){
        return kap;
    }
    public void setTyp(String typ){
        this.typ = typ;
    }
    public void setKap(int kap){
        if((kap>0)&&(kap<1000))
            this.kap = kap;
        else
            this.kap = 10;
    }
    public String toString() {
        return super.toString() +
                ", typ='" + typ + '\'' +
                ", kapacita=" + kap + " l";
    }
}
