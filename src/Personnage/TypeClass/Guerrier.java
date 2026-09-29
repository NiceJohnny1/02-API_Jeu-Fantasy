package Personnage.TypeClass;

import java.util.List;

public class Guerrier {
    private static final String heroClass = "Guerrier";

    private static int pvBase;
    private static int pMagie;
    private static String aptDominant;
    private static List<String> equipementPermit;
    private static List<String> equipementInitial;

    public Guerrier(){
        this.pvBase = 12;
        this.pMagie = 0;
        this.aptDominant = "force";
        this.equipementPermit = List.of("melee", "armureLegere", "armureLourde");
        this.equipementInitial = List.of("epeeLongue", "armureMailles");
    }

    public int getPvBase(){
        return pvBase;
    }

    public int getPMagie(){
        return pMagie;
    }

    public String getAptDominant(){
        return aptDominant;
    }

    public List<String> getEquipementPermit(){
        return equipementPermit;
    }
    public static List<String> getEquipementInitial() {
        return equipementInitial;
    }
}
