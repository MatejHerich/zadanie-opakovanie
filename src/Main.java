import java.util.*;
public class Main {
    public static void main(String[] args) {
        Notebook lenovo = new Notebook("Lenovo","GX3000", 500,2021,999.99,512,"RTX");
        Smartfone samsung = new Smartfone("Samsung","Galaxy",32,2025,700.00,256,true);
        Spotrebic pracka = new Spotrebic("BOSCH","4",250,2012,200,"pracka",50);
        Zakaznik palo = new Zakaznik("Palo");
        BankovyUcet ucet = new BankovyUcet(palo,500.00);
        palo.setUcet(ucet);
        Sklad sklad = new Sklad();
        sklad.pridajPolozku(lenovo,4);
        sklad.pridajPolozku(samsung,4);
        sklad.pridajPolozku(pracka,4);
        ucet.vklad(200);
        Objednavky objednavka = new Objednavky(palo,sklad);
        objednavka.pridajPolozky(samsung,1);
        objednavka.ukonciNakup();
        System.out.println(ucet.getVypis_uctu());
    }
}
