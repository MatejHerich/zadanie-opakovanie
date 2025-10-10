import java.io.BufferedWriter;
import java.io.FileWriter;

public class Objednavky {
    private static int pocet = 0;
    private Zakaznik zakaznik;
    private int id;
    private Sklad sklad;
    private double celkova_cena;
    private double zlava;
    private BufferedWriter br;

    public Objednavky(Zakaznik zakaznik, Sklad sklad) {
        setZakaznik(zakaznik);
        pocet++;
        this.id = pocet;
        setSklad(sklad);
        this.celkova_cena = 0.0;
        zlava = vypocetZlavy();
        try{
            br = new BufferedWriter(new FileWriter("objednavky.csv"));
            br.write("Polozka,Pocet_ks,Celkova_cena");
            br.newLine();
        }catch(Exception e){
            System.out.println(e);
        }
    }

    public void pridajPolozky(Zariadenie polozka,int pocet_ks) {
        String meno = polozka.getClass().getSimpleName();
       boolean vys =  sklad.vykup(meno,pocet_ks);
       if((vys)&&(zakaznik.getUcet().vyber(polozka.getCena()*pocet_ks))){
           try {
               br.write( meno + "," + pocet_ks + "," + polozka.getCena() * pocet_ks);
               br.newLine();
               celkova_cena += polozka.getCena() * pocet_ks;
           }catch(Exception e){
               System.out.println(e);}
       }
    }

    public void ukonciNakup(){
        try{
            zlava = celkova_cena*zlava;
            br.write("ID nakupu: "+this.id+",Cena pred zľavou: "+celkova_cena+",Cena po zľave: "+(celkova_cena-zlava));
            br.close();
        }catch(Exception e){
            System.out.println(e);
        }
    }

    public Zakaznik getZakaznik() {
        return zakaznik;
    }
    public void setZakaznik(Zakaznik zakaznik) {
        this.zakaznik = zakaznik;
    }
    public int getId() {
        return id;
    }
    public Sklad getSklad() {
        return sklad;
    }
    public void setSklad(Sklad sklad) {
        this.sklad = sklad;
    }
    public double getCelkova_cena() {
        return celkova_cena;
    }
    private double vypocetZlavy(){
        String cif_sucet = Integer.toString(pocet);
        for(int i=0;i<cif_sucet.length();i++){
            zlava += Character.getNumericValue(cif_sucet.charAt(i));
        }return zlava/100;
    };




}
