import java.util.*;
public class Main {
    public static void main(String[] args) {
        Notebook lenovo = new Notebook("Lenovo","GX3000", 500,2021,999.99,512,"RTX");
        Smartfone samsung = new Smartfone("Samsung","Galaxy",32,2025,750.00,256,true);
        Sklad sklad = new Sklad();
        sklad.pridajPolozku(lenovo,30);
        sklad.pridajPolozku(samsung,3);
        Objednavky objednavka = new Objednavky("Kubko",sklad);
        objednavka.pridajPolozky(lenovo,1);
        objednavka.pridajPolozky(samsung,2);
        objednavka.ukonciNakup();
    }
}
