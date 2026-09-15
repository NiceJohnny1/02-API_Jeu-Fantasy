package Personnage.TypeClass;

import java.util.List;

public class Rodeur {
    private static final String heroClass = "Rodeur";

    private static int pvBase;
    private static int pMagie;
    private static String aptDominant;
    private static List<String> equipementPermit;

    public Rodeur(){
        this.pvBase = 10;
        this.pMagie =   0;
        this.aptDominant = "Dexterite";
        this.equipementPermit = List.of("Arc", "armureCuir");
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
