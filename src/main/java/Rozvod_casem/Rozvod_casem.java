package Rozvod_casem;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Created by Kazan on 8. 12. 2016.
 * Tento algoritmus by mel resit prvni bod ze tri cilu v prezentaci a tedy - "Zvysovala se postupem casu rozvodovost?"
 * Rozdelim zde lidi do skupin podle jejich roku narozeni a u kazde skupiny zjistim kolik z nich bylo rozvedenych a kolik ne.
 */

public class Rozvod_casem {

    public Rozvod_casem(String tabulka_s[][]) throws IOException {

        //vytvoreni listu pro instance adultu
        ArrayList<Adult> adults_list = new ArrayList<Adult>();

        //nastaveni vlastnosti adultu podle tabulky a naplneni listu temito adulty
        for (int i = 0; i < 32561; i++) {
            Adult pomocny_adult = new Adult(i);

            pomocny_adult.setID(i);
            pomocny_adult.setAge(Integer.parseInt(tabulka_s[i][0]));
            pomocny_adult.setWorkclass(tabulka_s[i][1]);
            pomocny_adult.setEducation(tabulka_s[i][3]);
            pomocny_adult.setEducation_num(Integer.parseInt(tabulka_s[i][4]));
            pomocny_adult.setMarital_status(tabulka_s[i][5]);
            pomocny_adult.setOccupation(tabulka_s[i][6]);
            pomocny_adult.setRelationship(tabulka_s[i][7]);
            pomocny_adult.setRace(tabulka_s[i][8]);
            pomocny_adult.setSex(tabulka_s[i][9]);
            pomocny_adult.setCapital_gain(Integer.parseInt(tabulka_s[i][10]));
            pomocny_adult.setCapital_loss(Integer.parseInt(tabulka_s[i][11]));
            pomocny_adult.setHours_per_week(Integer.parseInt(tabulka_s[i][12]));
            pomocny_adult.setNative_country(tabulka_s[i][13]);

            adults_list.add(i,pomocny_adult);
        }

/**
 *  Zacatek hlavniho algoritmu teto tridy. Vygeneruji skupiny lidi pro kazdy rok narozeni a pridam do seznamu-
 *  Pocita se zde pocet lidi narozenych v kazdem roce.
 *  Dale se pocita pocet lidi, narozenych v danem roce, kteri jsou stale v manzelskem stavu.
 *  A take pocet lidi, narozenych v danem roce, kteri jsou rozvedeni.
 */
        // vytvoreni skupin s danymi roky narozeni a naplneni listu jimi
        ArrayList<Vekova_skupina> skupiny_dle_roku_narozeni = new ArrayList<Vekova_skupina>();
        for (int i = 0; i < 100; i++) {
            Vekova_skupina pomocna_skupina = new Vekova_skupina();
            pomocna_skupina.setBirth_year(1900 + i);
            skupiny_dle_roku_narozeni.add(i,pomocna_skupina);
        }

        for (int i = 0; i < 32561; i++) {
            Adult pomocny_adult = adults_list.get(i); //pomocna promenna/prvek z hlavniho listu adults
            Vekova_skupina pomocna_skupina = null; //pomocna promenna/prvek z listu skupin rozdelenych podle roku narozeni

            // cyklus je od 6 do 80, jelikoz v databazi jsou pouze lide s rokem narozeni od 1906 do 1980
            for (int j = 6; j < 80; j++) {

                pomocna_skupina = skupiny_dle_roku_narozeni.get(j);

                if(pomocny_adult.getBirth_year() == pomocna_skupina.getBirth_year())
                {// zvyseni poctu lidi narozenych v danem roce
                    pomocna_skupina.setCount_of_them(pomocna_skupina.getCount_of_them() + 1);

                    if(pomocny_adult.getMarital_status().equals("Married-civ-spouse") || pomocny_adult.getMarital_status().equals("Married-spouse-absent") || pomocny_adult.getMarital_status().equals("Married-AF-spouse") || pomocny_adult.getMarital_status().equals("Widowed"))
                        {// zvyseni poctu lidi v manzelstvi, narozenych v danem roce
                            pomocna_skupina.setStill_married(pomocna_skupina.getStill_married() + 1);
                        }

                    else if(pomocny_adult.getMarital_status().equals("Divorced") || pomocny_adult.getMarital_status().equals("Separated"))
                        {// zvyseni poctu rozvedenych lidi, narozenych v danem roce
                            pomocna_skupina.setDivorced(pomocna_skupina.getDivorced() + 1);
                        }

                    else
                        {
                            pomocna_skupina.setNever_married(pomocna_skupina.getNever_married() + 1);
                        }

                    skupiny_dle_roku_narozeni.set(j,pomocna_skupina);
                    break;
                }
            }
        }


        try {
            PrintWriter soubor_csv = new PrintWriter(new FileWriter("Cetnost_rozvodu_casem.csv"));
            soubor_csv.println("Rok;Pocet lidi v manzelstvi;Pocet z nich rozvedenych;Rozvodovost v procentech");

            for (int i = 16; i < 78; i++) {
                Vekova_skupina pomocna_skupina = skupiny_dle_roku_narozeni.get(i);
                int v_manzelstvi = 0;
                v_manzelstvi = pomocna_skupina.getStill_married() + pomocna_skupina.getDivorced();

                Float rozvod_procenta = 0.0f;
                rozvod_procenta = (float) pomocna_skupina.getDivorced()/((float) v_manzelstvi);
                rozvod_procenta *= 100;
                int rozvod_procenta_i = Math.round(rozvod_procenta);

                System.out.print("Rok " + pomocna_skupina.getBirth_year() + ": ");
                System.out.print(v_manzelstvi + " lidi v manzelstvi a z nich se " + pomocna_skupina.getDivorced() + " rozvedlo.");
                System.out.println(" To cini " + rozvod_procenta_i + "% rozvedenych.");

                soubor_csv.println(pomocna_skupina.getBirth_year() + ";" + v_manzelstvi + ";" + pomocna_skupina.getDivorced() + ";" + rozvod_procenta);
            }
            soubor_csv.close();
        }catch (IOException e) {
            System.out.println("Chyba se souborem.");
        }
    }
}
