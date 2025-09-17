package Pravdepodobnost_alg;
import java.util.ArrayList;
/**
 * Created by Kazan on 14. 12. 2016.
 */
public class Vypocet_pravdepodobnosti {
    public Vypocet_pravdepodobnosti(String tabulka_s[][])  {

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
            pomocny_adult.setGain_over_50K(tabulka_s[i][14]);

            adults_list.add(i,pomocny_adult);
        }
        //do promenne float bude vydy ulozena pravdepobobnost pro dany stav atributu, ze tento clovek vydelava vice nez $50K
        //v tomto pripade vydelim pocet osob, ktere jsou muzi a zaroven vydelavaji vice nez $50K celkovym poctem muzu v databazi
        Float Sex_Male = 0f;
        // promenna s pismenem "c" na konci znaci pocet hodnot v danem atributu u kterych budu zjistovat pravdepodobnost vydelku nad $50K
        //v tomto pripadetato promenna bude jednoduse obsahovat pocet muzu v databazi
        int Sex_M_c = 0;
        // promenna s cislem "50" na konci znaci pocet hodnot z predchozi promenne v danem atributu pro ktere zaroven dana osoba vydelava vice, nez $50K
        // v tomto pripade tato hodnota obsahuje pocet muzu v databazi, kteri vydelavaji vice nez $50K
        int Sex_M_c_50 = 0;

        Float Sex_Female = 0f;
        int Sex_F_c = 0;
        int Sex_F_c_50 = 0;

        Float Race_White = 0f;
        int Race_W_c = 0;
        int Race_W_c_50 = 0;

        Float Race_Black = 0f;
        int Race_B_c = 0;
        int Race_B_c_50 = 0;

        Float Race_Other = 0f;
        int Race_O_c = 0;
        int Race_O_c_50 = 0;

        //education_num > 9 = lide, kteri jsou minimalne vysokoskolskeho vzdelani
        Float Edu_univerzity = 0f;
        int Edu_u_c = 0;
        int Edu_u_c_50 = 0;

        //education_num <= 9 = lide, kteri maji nizsi vzdelani, nez vysokoskolske
        Float Edu_not_univerzity = 0f;
        int Edu_nu_c = 0;
        int Edu_nu_c_50 = 0;

        Float Work_private = 0f;
        int Work_p_c = 0;
        int Work_p_c_50 = 0;

        Float Work_Sei = 0f;
        int Work_Sei_c = 0;
        int Work_Sei_c_50 = 0;

        for (int i = 0; i < 32561; i++) {
            Adult pomocny_adult = adults_list.get(i);

            if(pomocny_adult.getSex().equals("Male"))
            {
                Sex_M_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Sex_M_c_50++;}
            }
            else
            {
                Sex_F_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Sex_F_c_50++;}
            }

            if(pomocny_adult.getRace().equals("White"))
            {
                Race_W_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Race_W_c_50++;}
            }
            else if(pomocny_adult.getRace().equals("Black"))
            {
                Race_B_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Race_B_c_50++;}
            }
            else
            {
                Race_O_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Race_O_c_50++;}
            }

            if(pomocny_adult.getEducation_num() > 11)
            {
                Edu_u_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Edu_u_c_50++;}
            }
            else
            {
                Edu_nu_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Edu_nu_c_50++;}
            }

            if(pomocny_adult.getWorkclass().equals("Private"))
            {
                Work_p_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Work_p_c_50++;}
            }
            else if(pomocny_adult.getWorkclass().equals("Self-emp-inc"))
            {
                Work_Sei_c++;
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {Work_Sei_c_50++;}
            }
        }

        int spravne_zvoleno = 0;

        Sex_Male = (float) Sex_M_c_50 / Sex_M_c;
        Sex_Female = (float) Sex_F_c_50 / Sex_F_c;
        Race_White = (float) Race_W_c_50 / Race_W_c;
        Race_Black = (float) Race_B_c_50 / Race_B_c;
        Race_Other = (float) Race_O_c_50 / Race_O_c;
        Edu_univerzity = (float) Edu_u_c_50 / Edu_u_c;
        Edu_not_univerzity = (float) Edu_nu_c_50 / Edu_nu_c;
        Work_private = (float) Work_p_c_50 / Work_p_c;
        Work_Sei = (float) Work_Sei_c_50 / Work_Sei_c;

        /*
        System.out.println("Sex_Male pravdepodobnost je " + Sex_Male);
        System.out.println("Sex_Female pravdepodobnost je " + Sex_Female);
        System.out.println("Rasa White pravdepodobnost je " + Race_White);
        System.out.println("Rasa Black pravdepodobnost je " + Race_Black);
        System.out.println("Rasa Other pravdepodobnost je " + Race_Other);
        System.out.println("Lide s vysokoskoloskym vzdelanim pravdepodobnost je " + Edu_univerzity);
        System.out.println("Lide bez vysokoskolskeho vzdelani pravdepodobnost je " + Edu_not_univerzity);
        System.out.println("Lide s workclass Private pravdepodobnost je " + Work_private);
        System.out.println("Lide s workclass Self-emp-inc pravdepodobnost je " + Work_Sei);
*/
        for (int i = 0; i < 32561; i++) {
            Float pravdepodobnost = 0f;
            Adult pomocny_adult = adults_list.get(i);

            if(pomocny_adult.getSex().equals("Male"))
            {pravdepodobnost += Sex_Male;}
            else
            {pravdepodobnost += Sex_Female;}

            if(pomocny_adult.getRace().equals("White"))
            {pravdepodobnost += Race_White;}
            else if(pomocny_adult.getRace().equals("Black"))
            {pravdepodobnost += Race_Black;}
            else
            {pravdepodobnost += Race_Other;}

            if(pomocny_adult.getEducation_num() > 11)
            {pravdepodobnost += Edu_univerzity;}
            else
            {pravdepodobnost += Edu_not_univerzity;}

            if(pomocny_adult.getWorkclass().equals("Private"))
            {pravdepodobnost += Work_private;}
            else if(pomocny_adult.getWorkclass().equals("Self-emp-inc"))
            {pravdepodobnost += Work_Sei;}

            pravdepodobnost /= 4;

            //hodnoty atributu u kterych je zhruba 90% osob s vydelkem mensim, nez $50.000
            if(pomocny_adult.getEducation_num() < 10 || pomocny_adult.getAge() < 32 || pomocny_adult.getMarital_status().equals("Never-married") || pomocny_adult.getOccupation().equals("Handlers-cleaners") || pomocny_adult.getOccupation().equals("Farming-fishing") || pomocny_adult.getHours_per_week() < 15) // 10 || 32 = 25854
            {
                pravdepodobnost = 0f;
            }

            //porovnani vypoctene pravdepodobosti s prumernou pravdepodobnosti a klasifikace podle vydelku za mesic
            if(pravdepodobnost > 0.30904455f) // 0.30904455
            {
                //System.out.println("  Zvolene: >50K");
                if(pomocny_adult.getGain_over_50K().equals(">50K"))
                {spravne_zvoleno++;}
            }
            else
            {
                //System.out.println("  Zvolene: <=50K");
                if(pomocny_adult.getGain_over_50K().equals("<=50K"))
                {spravne_zvoleno++;}
            }
        }

        // zaokrouhleni uspesnosti
        Float procenta = (float) spravne_zvoleno / 32561;
        procenta *= 100;
        int p = Math.round(procenta);

        System.out.println("Spravne urcenych je " + spravne_zvoleno + " z 32561 instanci, coz je " + p + "% uspesnost algoritmu.");
        Float prumer_pravdepodobnosti = (((Sex_Male + Sex_Female)/2) + ((Race_White + Race_Black + Race_Other)/2) + ((Edu_univerzity + Edu_not_univerzity)/2) + ((Work_private + Work_Sei)/2))/4;
        //System.out.print("Prumerna pravdepobobnost je: " + prumer_pravdepodobnosti);
    }
}
