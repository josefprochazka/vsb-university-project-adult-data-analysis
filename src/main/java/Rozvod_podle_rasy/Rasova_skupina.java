package Rozvod_podle_rasy;

/**
 * Created by Kazan on 8. 12. 2016.
 * Skupina lidi, dane rasy, u kterych budu zjistivat kolik z nich bylo rozvedeno atd.
 * Lidi rozdelim na tri skupiny - tedy white, black a ostatni.
 */
public class Rasova_skupina {

    private String race = "unknown"; //rasa dane skupiny lidi
    private int count_of_them = 0; //udava ciste pocet lidi teto rasy
    private int still_married = 0; //zahrnuje lidi, jejichz stav je v manzelskem svazku a povazuje se za trvajici
    private int divorced = 0; //zahrnuje lidi, kteri jsou bud rozvedeni, nebo ziji oddelene a s velkou pravdepodobnosti dojde k rozvodu

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public int getStill_married() {
        return still_married;
    }

    public void setStill_married(int still_married) {
        this.still_married = still_married;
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

}
