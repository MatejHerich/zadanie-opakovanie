import java.io.BufferedWriter;
import java.io.FileWriter;

public class Objednavky {
    private static int pocet = 0;
    private String zakaznik;
    private int id;
    private Sklad sklad;
    private double celkova_cena;
    private double zlava;
    private BufferedWriter br;

    public Objednavky(String zakaznik, Sklad sklad) {
        this.zakaznik = zakaznik;
        pocet++;
        this.id = pocet;
        this.sklad = sklad;
        this.celkova_cena = 0.0;
        String cif_sucet = Integer.toString(pocet);
        for(int i=0;i<cif_sucet.length();i++){
            zlava += Character.getNumericValue(cif_sucet.charAt(i));
        }
        zlava = zlava/100;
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
       if(vys){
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



}
