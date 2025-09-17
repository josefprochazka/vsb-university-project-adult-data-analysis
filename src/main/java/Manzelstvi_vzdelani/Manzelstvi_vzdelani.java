package Manzelstvi_vzdelani;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Created by Kazan on 8. 12. 2016.
 * Tento algoritmus by mel resit prvni bod ze tri cilu v prezentaci a tedy - "Zvysovala se postupem casu rozvodovost?"
 * Rozdelim zde lidi do skupin podle jejich roku narozeni a u kazde skupiny zjistim kolik z nich bylo rozvedenych a kolik ne.
 */

public class Manzelstvi_vzdelani {

    public Manzelstvi_vzdelani(String tabulka_s[][])  {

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
        ArrayList<Vzdelani_skupina> skupiny_dle_vzdelani = new ArrayList<Vzdelani_skupina>();
        for (int i = 0; i < 16; i++) {
            Vzdelani_skupina pomocna_skupina = new Vzdelani_skupina();
            pomocna_skupina.setEducation_num(i+1);
            skupiny_dle_vzdelani.add(i,pomocna_skupina);
        }

        for (int i = 0; i < 32561; i++) {
            Adult pomocny_adult = adults_list.get(i); //pomocna promenna/prvek z hlavniho listu adults
            Vzdelani_skupina pomocna_skupina = null; //pomocna promenna/prvek z listu skupin rozdelenych podle roku narozeni

            // cyklus je od 6 do 80, jelikoz v databazi jsou pouze lide s rokem narozeni od 1906 do 1980
            for (int j = 0; j < 16; j++) {

                pomocna_skupina = skupiny_dle_vzdelani.get(j);

                if(pomocny_adult.getEducation_num() == pomocna_skupina.getEducation_num())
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

                    skupiny_dle_vzdelani.set(j,pomocna_skupina);
                    break;
                }
            }
        }

        // zapsani textove formy vzdelani do kazde skupiny
        for (int i = 0; i < 16; i++) {
            Vzdelani_skupina pomocna_skupina = skupiny_dle_vzdelani.get(i);

            switch (pomocna_skupina.getEducation_num()){
                case 1:
                    pomocna_skupina.setEducation("Preschool");
                    break;
                case 2:
                    pomocna_skupina.setEducation("1st-4th");
                    break;
                case 3:
                    pomocna_skupina.setEducation("5th-6th");
                    break;
                case 4:
                    pomocna_skupina.setEducation("7th-8th");
                    break;
                case 5:
                    pomocna_skupina.setEducation("9th");
                    break;
                case 6:
                    pomocna_skupina.setEducation("10th");
                    break;
                case 7:
                    pomocna_skupina.setEducation("11th");
                    break;
                case 8:
                    pomocna_skupina.setEducation("12th");
                    break;
                case 9:
                    pomocna_skupina.setEducation("HS-grad");
                    break;
                case 10:
                    pomocna_skupina.setEducation("Some-college");
                    break;
                case 11:
                    pomocna_skupina.setEducation("Assoc-voc");
                    break;
                case 12:
                    pomocna_skupina.setEducation("Assoc-acdm");
                    break;
                case 13:
                    pomocna_skupina.setEducation("Bachelors");
                    break;
                case 14:
                    pomocna_skupina.setEducation("Masters");
                    break;
                case 15:
                    pomocna_skupina.setEducation("Prof-school");
                    break;
                case 16:
                    pomocna_skupina.setEducation("Doctorate");
                    break;
            }

        }

        try {
            PrintWriter soubor_csv = new PrintWriter(new FileWriter("Cetnost_manzelstvi_podle_vzdelani.csv"));
            soubor_csv.println("Druh vzdelani;Celkovy pocet lidi;Pocet z nich v manzelstvi;Pocet lidi v manzelstvi v procentech");

            for (int i = 0; i < 16; i++) {
                Vzdelani_skupina pomocna_skupina = skupiny_dle_vzdelani.get(i);
                int v_manzelstvi = 0;
                v_manzelstvi = pomocna_skupina.getStill_married() + pomocna_skupina.getDivorced();

                Float manzelstvi_procenta = 0.0f;
                manzelstvi_procenta = (float) v_manzelstvi/((float) pomocna_skupina.getCount_of_them());
                manzelstvi_procenta *= 100;
                int rozvod_procenta_i = Math.round(manzelstvi_procenta);

                System.out.print("Vzdelani " + pomocna_skupina.getEducation() + ": ");
                System.out.print("celkem " + pomocna_skupina.getCount_of_them() + " lidi a z nich " + pomocna_skupina.getStill_married() + " vstoupilo do manzelstvi.");
                System.out.println(" To cini " + rozvod_procenta_i + "% lidi, kteri vstoupili do manzelstvi");

                soubor_csv.println(pomocna_skupina.getEducation() + ";" + pomocna_skupina.getCount_of_them() + ";" +
                v_manzelstvi + ";" + manzelstvi_procenta);
            }
            soubor_csv.close();
        }catch (IOException e) {
            System.out.println("Chyba se souborem.");
        }
    }
}
