package Pravdepodobnost_alg;

/**
 * Created by Kazan on 8. 12. 2016.
 */
public class Adult {

    private int ID = 0; //jednoznacny identifikator jedince, ktery je roven poradi v seznamu
    private int age = 0; //vek
    private String workclass = "unknown"; //druh prace
    private String education = "unknown"; //vzdelani
    private int education_num = 0; //vzdelani vyjadrene cislem pro zjedoduseni
    private String marital_status = "unknown"; //stav svobodny/zenaty/vdana....
    private String occupation = "unknown"; //povolani
    private String relationship = "unknown"; //rodinny stav/vztah (manzel, manzelka, s ditetem, bez rodiny aj.
    private String race = "unknown"; //rasa
    private String sex = "unknown"; //pohlavi
    private int capital_gain = 0; //prijem (vetsina atributu je prazdna - nepouziji)
    private int capital_loss = 0; //vydej (vetsina atributu je prazdna - nepouziji)
    private int hours_per_week = 0; //odpracovane hodiny za tyden
    private String native_country = "unknown"; //rodna zeme
    private int birth_year = 0; //rok narozeni dopocitam odectenim veku od data vzniku databaze (1996)
    private String gain_over_50K = "unknown"; //urcuje, zda/li dana osoba vydelava vice, nez $50K

    public Adult(int ID){
        ID = this.ID;
    }

    public int getID() {
        return ID;
    }

    public int getAge() {
        return age;
    }

    public String getWorkclass() {
        return workclass;
    }

    public String getEducation() {
        return education;
    }

    public int getEducation_num() {
        return education_num;
    }

    public String getMarital_status() {
        return marital_status;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getRelationship() {
        return relationship;
    }

    public String getRace() {
        return race;
    }

    public String getSex() {
        return sex;
    }

    public int getCapital_gain() {
        return capital_gain;
    }

    public int getCapital_loss() {
        return capital_loss;
    }

    public int getHours_per_week() {
        return hours_per_week;
    }

    public String getNative_country() {
        return native_country;
    }

    public int getBirth_year() {
        return 1996 - age;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWorkclass(String workclass) {
        this.workclass = workclass;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public void setEducation_num(int education_num) {
        this.education_num = education_num;
    }

    public void setMarital_status(String marital_status) {
        this.marital_status = marital_status;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setCapital_gain(int capital_gain) {
        this.capital_gain = capital_gain;
    }

    public void setCapital_loss(int capital_loss) {
        this.capital_loss = capital_loss;
    }

    public void setHours_per_week(int hours_per_week) {
        this.hours_per_week = hours_per_week;
    }

    public void setNative_country(String native_country) {
        this.native_country = native_country;
    }

    public String getGain_over_50K() {
        return gain_over_50K;
    }

    public void setGain_over_50K(String gain_over_50K) {
        this.gain_over_50K = gain_over_50K;
    }

}
