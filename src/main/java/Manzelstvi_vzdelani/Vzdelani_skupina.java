package Manzelstvi_vzdelani;

/**
 * Created by Kazan on 8. 12. 2016.
 * Skupina lidi, kteri se narodili ve stejnem roce a u kterych budu zjistivat kolik z nich bylo rozvedeno atd.
 */
public class Vzdelani_skupina {

    private String education = "unknown"; //vzdelani
    private int education_num = 0; //vzdelani vyjadrene cislem pro zjedoduseni
    private int birth_year = 0; //rok narozeni dane skupiny lidi
    private int count_of_them = 0; //udava ciste pocet lidi narozenych v tomto roce
    private int still_married = 0; //zahrnuje lidi, jejichz stav je v manzelskem svazku a povazuje se za trvajici
    private int divorced = 0; //zahrnuje lidi, kteri jsou bud rozvedeni, nebo ziji oddelene a s velkou pravdepodobnosti dojde k rozvodu
    private int never_married = 0; // zahrnuje lidi, kteri nikdy nevstoupili do manzelstvi

    public int getBirth_year() {
        return birth_year;
    }

    public void setBirth_year(int birth_year) {
        this.birth_year = birth_year;
    }

    public int getStill_married() {
        return still_married;
    }

    public void setStill_married(int still_married) {
        this.still_married = still_married;
    }

    public int getNever_married() {
        return never_married;
    }

    public void setNever_married(int never_married) {
        this.never_married = never_married;
    }

    public int getDivorced() {
        return divorced;
    }

    public void setDivorced(int divorced) {
        this.divorced = divorced;
    }

    public int getCount_of_them() {
        return count_of_them;
    }

    public void setCount_of_them(int count_of_them) {
        this.count_of_them = count_of_them;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public int getEducation_num() {
        return education_num;
    }

    public void setEducation_num(int education_num) {
        this.education_num = education_num;
    }

}
