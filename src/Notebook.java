public class Notebook extends Zariadenie{
    private int pamat;
    private String graf;
    public Notebook( String znacka, String model, int prikon, int rok_vyroby, double cena, int pamat, String graf){
        super(znacka,model,prikon,rok_vyroby,cena);
        this.pamat = pamat;
        this.graf = graf;
    }

    public int getPamat(){
        return pamat;
    }
    public String getGraf(){
        return graf;
    }
    public void setPamat(int pamat){
        this.pamat = pamat;
    }
    public void setGraf(String graf){
        this.graf = graf;
    }
    public String toString(){
        return super.toString() + "\nPamat: " + pamat + "\nGraf: " + graf;
    }
    }


