package Cetnost_vek;


import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Created by Kazan on 14. 12. 2016.
 */
public class Cetnost_vek {
    public Cetnost_vek(String tabulka_s[][])  {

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


        //vystoveri skupin pro kazdy vek
        ArrayList<Vekova_skupina> skupiny_list = new ArrayList<Vekova_skupina>();

        for (int i = 0; i < 74; i++) {
            Vekova_skupina pomocna_skupina = new Vekova_skupina();
            pomocna_skupina.setVek(i+17);
            skupiny_list.add(i,pomocna_skupina);
        }

        for (int i = 0; i < 32561; i++) {
            int pomocny_vek = 0;
            Adult pomocny_adult = adults_list.get(i);

            pomocny_vek = pomocny_adult.getAge();
            Vekova_skupina pomocna_skupina = skupiny_list.get(pomocny_vek - 17);
            pomocna_skupina.setPocet(pomocna_skupina.getPocet() + 1);

            skupiny_list.set(pomocny_vek - 17,pomocna_skupina);
        }

        try {
            PrintWriter soubor_csv = new PrintWriter(new FileWriter("Cetnost_vekovych_skupin.csv"));
            soubor_csv.println("Vek;Pocet lidi");

        for (int i = 0; i < 74; i++) {
            Vekova_skupina pomocna_skupina = skupiny_list.get(i);
            System.out.println("Ve veku: " + pomocna_skupina.getVek() + " je v databazi " + pomocna_skupina.getPocet() + " lidi.");
            soubor_csv.println(pomocna_skupina.getVek() + ";" + pomocna_skupina.getPocet());
        }
            soubor_csv.close();
        }catch (IOException e) {
            System.out.println("Chyba se souborem.");
        }
    }
}
