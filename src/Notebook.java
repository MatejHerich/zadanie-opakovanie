public class Notebook extends Zariadenie{
    private int pamat;
    private String graf;
    public Notebook( String znacka, String model, int prikon, int rok_vyroby, double cena, int pamat, String graf){
        super(znacka,model,prikon,rok_vyroby,cena);
        this.pamat = pamat;
        this.graf = graf;
    }
    }


