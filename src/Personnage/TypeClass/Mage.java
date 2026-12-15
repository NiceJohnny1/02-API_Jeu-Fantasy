package Personnage.TypeClass;

import java.util.List;

public class Mage {
    private static final String heroClass = "Mage";

    private static int pvBase;
    private static int pMagie;
    private static String aptDominant;
    private static List<String> equipementPermit;
    private static List<String> equipementInitial;

    public Mage(){
        this.pvBase = 6;
        this.pMagie = 10;
        this.aptDominant = "intelligence";
        this.equipementPermit = List.of("baton", "dague");
        this.equipementInitial = List.of("baton");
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
