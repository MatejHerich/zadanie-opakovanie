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
    private double cenaBezZlavy;

    public Objednavky(Zakaznik zakaznik, Sklad sklad) {
        setZakaznik(zakaznik);
        pocet++;
        this.id = pocet;
        setSklad(sklad);
        this.celkova_cena = 0.0;
        zlava = vypocetZlavy();
        cenaBezZlavy = 0.0;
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
       if((vys)&&(zakaznik.getUcet().vyber(polozka.getCena()*pocet_ks-zlava))){
           try {
               br.write( meno + "," + pocet_ks + "," + polozka.getCena() * pocet_ks);
               br.newLine();
               cenaBezZlavy += polozka.getCena() * pocet_ks;
               celkova_cena += polozka.getCena() * pocet_ks-zlava;
           }catch(Exception e){
               System.out.println(e);}
       }
    }

    public void ukonciNakup(){
        try{
            zlava = celkova_cena*zlava;
            br.write("ID nakupu: "+this.id+",Cena pred zľavou: "+cenaBezZlavy+",Cena po zľave: "+(celkova_cena));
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
    }
    public String toString() {
        return "Objednávka č. " + id +
                "\nZákazník: " + zakaznik.getMeno() +
                "\nCena bez zľavy: " + String.format("%.2f", cenaBezZlavy) + " €" +
                "\nZľava: " + String.format("%.2f", zlava * 100) + " %" +
                "\nCena po zľave: " + String.format("%.2f", celkova_cena) + " €";
    }





}
