public class Smartfone extends Zariadenie{
    private int pamat;
    private boolean patg;
    public Smartfone( String znacka, String model, int prikon, int rok_vyroby, double cena, int pamat, boolean patg){
        super(znacka,model,prikon,rok_vyroby,cena);
        if((pamat>=4)&&(pamat<=512))
            this.pamat = pamat;
        else
            this.pamat = 8;
        this.patg = patg;
    }
}

