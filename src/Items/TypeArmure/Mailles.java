package Items.TypeArmure;

public class Mailles {
    private static String typeInventaire;
    private static String typeArmure;
    private static int classeArmure;

    public Mailles(){
        this.typeInventaire = "armure";
        this.typeArmure = "mailles";
        this.classeArmure = 16;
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
