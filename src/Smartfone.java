public class Smartfone extends Zariadenie{
    private int pamat;
    private boolean patg;
    public Smartfone( String znacka, String model, int prikon, int rok_vyroby, double cena, int pamat, boolean patg){
        super(znacka,model,prikon,rok_vyroby,cena);
        setPamat(pamat);
        setPatg(patg);
    }

    public int getPamat(){
        return pamat;
    }
    public void setPamat(int pamat){
        if((pamat>=4)&&(pamat<=512))
            this.pamat = pamat;
        else
            this.pamat = 8;
    }
    public boolean isPatg(){
        return patg;
    }
    public void setPatg(boolean patg){
        this.patg = patg;
    }
    public String toString() {
        return super.toString() +
                ", pamäť=" + pamat + " GB" +
                ", podpora 5G=" + (patg ? "áno" : "nie");
    }
}

