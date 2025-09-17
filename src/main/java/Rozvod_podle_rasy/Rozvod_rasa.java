package Rozvod_podle_rasy;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Created by Kazan on 8. 12. 2016.
 * Tento algoritmus by mel resit druhy bod ze tri cilu v prezentaci a tedy - "Souvisi s rozvodovosti vzdelani?"
 * Rozdelim zde lidi do skupin podle jejich vzdelani a u kazde skupiny zjistim kolik z nich bylo rozvedenych a kolik ne.
 */

public class Rozvod_rasa {

    public Rozvod_rasa(String tabulka_s[][]){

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
 *  Zacatek hlavniho algoritmu teto tridy. Vygeneruji skupiny lidi pro kazdy vzdelani a pridam do seznamu.
 *  Pocita se zde pocet lidi s danym vzdelanim.
 *  Dale se pocita pocet lidi, s danym vzdelanim, kteri jsou stale v manzelskem stavu.
 *  A take pocet lidi, s danym vzdelanim, kteri jsou rozvedeni.
 */
        // vytvoreni tri skupin s danou rasou

        Rasova_skupina white = new Rasova_skupina();
        Rasova_skupina black = new Rasova_skupina();
        Rasova_skupina other = new Rasova_skupina();


        for (int i = 0; i < 32561; i++) {
            Adult pomocny_adult = adults_list.get(i); //pomocna promenna/prvek z hlavniho listu adults

            if (pomocny_adult.getRace().equals("White"))
            {

                white.setCount_of_them(white.getCount_of_them() + 1);

                if(pomocny_adult.getMarital_status().equals("Married-civ-spouse") || pomocny_adult.getMarital_status().equals("Married-spouse-absent") || pomocny_adult.getMarital_status().equals("Married-AF-spouse"))
                {// zvyseni poctu lidi v manzelstvi, dane rasy
                    white.setStill_married(white.getStill_married() + 1);
                }

                else if(pomocny_adult.getMarital_status().equals("Divorced") || pomocny_adult.getMarital_status().equals("Separated"))
                {// zvyseni poctu rozvedenych lidi, dane rasy
                    white.setDivorced(white.getDivorced() + 1);
                }

            }

            else if (pomocny_adult.getRace().equals("Black"))
            {
                black.setCount_of_them(black.getCount_of_them() + 1);

                if(pomocny_adult.getMarital_status().equals("Married-civ-spouse") || pomocny_adult.getMarital_status().equals("Married-spouse-absent") || pomocny_adult.getMarital_status().equals("Married-AF-spouse"))
                {// zvyseni poctu lidi v manzelstvi, dane rasy
                    black.setStill_married(black.getStill_married() + 1);
                }

                else if(pomocny_adult.getMarital_status().equals("Divorced") || pomocny_adult.getMarital_status().equals("Separated"))
                {// zvyseni poctu rozvedenych lidi, dane rasy
                    black.setDivorced(black.getDivorced() + 1);
                }

            }

            else
            {
                other.setCount_of_them(other.getCount_of_them() + 1);

                if(pomocny_adult.getMarital_status().equals("Married-civ-spouse") || pomocny_adult.getMarital_status().equals("Married-spouse-absent") || pomocny_adult.getMarital_status().equals("Married-AF-spouse"))
                {// zvyseni poctu lidi v manzelstvi, dane rasy
                    other.setStill_married(other.getStill_married() + 1);
                }

                else if(pomocny_adult.getMarital_status().equals("Divorced") || pomocny_adult.getMarital_status().equals("Separated"))
                {// zvyseni poctu rozvedenych lidi, dane rasy
                    other.setDivorced(other.getDivorced() + 1);
                }

            }

        }

        try {
            PrintWriter soubor_csv = new PrintWriter(new FileWriter("Cetnost_rozvodu_dle_rasy.csv"));
            soubor_csv.println("Rasa;Pocet lidi v manzelstvi;Pocet z nich rozvedenych;Rozvodovost v procentech");

        int v_manzelstvi_white = 0;
        v_manzelstvi_white = white.getStill_married() + white.getDivorced();
        Float rozvod_procenta_white = 0.0f;
        rozvod_procenta_white = (float) white.getDivorced()/((float) v_manzelstvi_white);
        rozvod_procenta_white *= 100;
        int rozvod_procenta_white_i = Math.round(rozvod_procenta_white);

        int v_manzelstvi_black = 0;
        v_manzelstvi_black = black.getStill_married() + black.getDivorced();
        Float rozvod_procenta_black = 0.0f;
        rozvod_procenta_black = (float) black.getDivorced()/((float) v_manzelstvi_black);
        rozvod_procenta_black *= 100;
        int rozvod_procenta_black_i = Math.round(rozvod_procenta_black);

        int v_manzelstvi_other = 0;
        v_manzelstvi_other = other.getStill_married() + other.getDivorced();
        Float rozvod_procenta_other = 0.0f;
        rozvod_procenta_other = (float) other.getDivorced()/((float) v_manzelstvi_other);
        rozvod_procenta_other *= 100;
        int rozvod_procenta_other_i = Math.round(rozvod_procenta_other);

        System.out.print("Bila plet: " + v_manzelstvi_white + " lidi vstoupilo do manzelstvi a z nich se ");
        System.out.print(white.getDivorced() + " rozvedlo. ");
        System.out.println("To cini: " + rozvod_procenta_white_i + " %. ");
        soubor_csv.println("Bila;" + v_manzelstvi_white + ";" + white.getDivorced() + ";" + rozvod_procenta_white);

        System.out.print("Tmava plet: " + v_manzelstvi_black + " lidi vstoupilo do manzelstvi a z nich se ");
        System.out.print(black.getDivorced() + " rozvedlo. ");
        System.out.println("To cini: " + rozvod_procenta_black_i + " %. ");
        soubor_csv.println("Tmava;" + v_manzelstvi_black + ";" + black.getDivorced() + ";" + rozvod_procenta_black);

        System.out.print("Ostatni pleti: " + v_manzelstvi_other + " lidi vstoupilo do manzelstvi a z nich se ");
        System.out.print(other.getDivorced() + " rozvedlo. ");
        System.out.println("To cini: " + rozvod_procenta_other_i + " %. ");
        soubor_csv.println("Ostatni pleti;" + v_manzelstvi_other + ";" + other.getDivorced() + ";" + rozvod_procenta_other);

            soubor_csv.close();
        }catch (IOException e) {
            System.out.println("Chyba se souborem.");
        }


    }
}