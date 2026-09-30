package Items.TypeArmure;

public class SansArmure {
    private static String typeInventaire;
    private static String typeArmure;
    private static int classeArmure;

    public SansArmure(){
        this.typeInventaire = "armure";
        this.typeArmure = "sansArmure";
        this.classeArmure = 10;
    }

    public String getTypeInventaire(){
        return typeInventaire;
    }
    public String getTypeArmure(){
        return typeArmure;
    }
    public int getClasseArmure(){
        return classeArmure;
    }
}
