package Zakladni_vypocty;

import java.util.ArrayList;

/**
 * Created by Kazan on 16. 12. 2016.
 */
public class Zakladni_vypocty {
    public Zakladni_vypocty(String tabulka_s[][]){

        //vytvoreni listu pro instance adultu
        ArrayList<Adult> adults_list = new ArrayList<Adult>();
        int otaznik = 0,pocet_otazniku = 0, prumer_age = 0, pocet_muzu = 0, pocet_zen = 0, pocet_black = 0, pocet_white = 0, pocet_other = 0;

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

            //zacatek zjisteni otazniku
            if(pomocny_adult.getWorkclass().equals("?") || pomocny_adult.getOccupation().equals("?") || pomocny_adult.getNative_country().equals("?") )
            {otaznik++;}

            if(pomocny_adult.getWorkclass().equals("?"))
            {pocet_otazniku++;}
            if(pomocny_adult.getOccupation().equals("?"))
            {pocet_otazniku++;}
            if(pomocny_adult.getNative_country().equals("?") )
            {pocet_otazniku++;}

            prumer_age += pomocny_adult.getAge();

            if(pomocny_adult.getSex().equals("Male"))
            {pocet_muzu++;}
            else
            {pocet_zen++;}

            if(pomocny_adult.getRace().equals("White"))
            {pocet_white++;}
            else if(pomocny_adult.getRace().equals("Black"))
            {pocet_black++;}
            else
            {pocet_other++;}
        }


        System.out.println("Pocet instanci s chybejicimi atributy je " + otaznik + " coz je zhruba " + Math.round(((float)otaznik/32561)*100) + "%.");
        System.out.println("Celkovy pocet chybejicich hodnot je " + pocet_otazniku + ".");
        System.out.println("Prumerny vek osob je " + prumer_age/32561 + ".");
        System.out.println("Databaze obsahuje " + pocet_muzu + " muzu a " + pocet_zen + " zen.");
        System.out.println("Databaze obsahuje " + pocet_white + " lidi bile pleti, " + pocet_black + " cerne pleti a " + pocet_other + " jine pleti.");
    }

}