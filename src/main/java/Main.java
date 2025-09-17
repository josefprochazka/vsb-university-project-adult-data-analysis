import Pravdepodobnost_alg.Vypocet_pravdepodobnosti;
import Rozvod_podle_rasy.Rozvod_rasa;
import Cetnost_vek.*;
import Manzelstvi_vzdelani.*;
import Rozvod_casem.*;
import Zakladni_vypocty.Zakladni_vypocty;

import java.io.*;
import java.util.ArrayList;

/**
 * Created by Kazan on 8. 12. 2016.
 */
public class Main {

    public static void main(String[] args) {

        //vytvoreni tabulky
        String[][] tabulka_s = new String[32561][15];

        //nacteni souboru
        try (BufferedReader br = new BufferedReader(new FileReader("adults.txt"))) {

            String radek;
            int pocet_radku = 0;

            while ((radek = br.readLine()) != null) {

                String[] slova = radek.split(";");
                for (int i = 0; i < slova.length; i++) {
                    //naplneni tabulky
                    tabulka_s[pocet_radku][i] = slova[i];
                }
                pocet_radku++;
            }
            br.close();

        } catch (Exception e) {
            System.err.println("Chyba pri cteni ze souboru.");
        }

        //osetreni prebytecnych carek ve slovech
        for (int i = 0; i < 32561; i++) {
            for (int j = 0; j < 15; j++) {
                String slovo = tabulka_s[i][j];
                slovo = slovo.replace(",", "");
                tabulka_s[i][j] = slovo;
            }
        }

        // KONSTRUKTORY PRO VYTVORENE ALGORITMY


        try{
            new Rozvod_casem(tabulka_s);
        }catch(IOException e){
            e.printStackTrace();
        }


        new Rozvod_rasa(tabulka_s);

        new Manzelstvi_vzdelani(tabulka_s);

        new Cetnost_vek(tabulka_s);

        new Vypocet_pravdepodobnosti(tabulka_s);

        new Zakladni_vypocty(tabulka_s);
    }
}
