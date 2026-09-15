package Personnage.TypeClass;

import java.util.List;

public class Clerc {
    private static final String heroClass = "Clerc";

    private static int pvBase;
    private static int pMagie;
    private static String aptDominant;
    private static List<String> equipementPermit;

    public Clerc(){
        this.pvBase = 10;
        this.pMagie = 8;
        this.aptDominant = "Sagesse";
        this.equipementPermit = List.of("arc", "dague", "epee", "armureLegere");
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
}
