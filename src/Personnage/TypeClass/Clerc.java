package Personnage.TypeClass;

import java.util.List;

public class Clerc {
    private static final String heroClass = "Clerc";

    private static int pvBase;
    private static int pMagie;
    private static String aptDominant;
    private static List<String> equipementPermit;
    private static List<String> equipementInitial;

    public Clerc(){
        this.pvBase = 10;
        this.pMagie = 8;
        this.aptDominant = "sagesse";
        this.equipementPermit = List.of("masse", "baton", "armureLegere", "armureLourde");
        this.equipementInitial = List.of("masse", "armureMailles");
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
