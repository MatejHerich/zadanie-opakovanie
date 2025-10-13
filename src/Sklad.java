import java.util.*;
public class Sklad {
    private TreeMap<String,PolozkaSkladu> sklad;
    private PolozkaSkladu prvok;

    public Sklad() {
        this.sklad = new TreeMap<>();
    }

    public void pridajPolozku(Zariadenie zariadenie,int pocet_ks) {
        String meno = zariadenie.getClass().getSimpleName();
        this.prvok = new PolozkaSkladu(pocet_ks);
        sklad.put(meno,prvok);
    }

    public boolean vykup(String polozka, int pocet_ks) {
        if(sklad.containsKey(polozka)){
            if(sklad.get(polozka).getPocet()>=pocet_ks){
                sklad.get(polozka).setPocet(sklad.get(polozka).getPocet()-pocet_ks);
                if(sklad.get(polozka).getPocet()==0)
                    sklad.remove(polozka);
            }return true;

        }
        return false;
    }

    public PolozkaSkladu getPolozkaSkladu(String polozka) {
        return sklad.get(polozka);
    }

    public String toString() {
        if (sklad.isEmpty()) {
            return "Sklad je prázdny.";
        }

        String vystup = "Obsah skladu:\n";
        for (Map.Entry<String, PolozkaSkladu> entry : sklad.entrySet()) {
            vystup += "- " + entry.getKey() + ": " + entry.getValue() + "\n";
        }
        return vystup;
    }




}
