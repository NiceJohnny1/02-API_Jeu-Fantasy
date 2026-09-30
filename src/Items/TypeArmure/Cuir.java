package Items.TypeArmure;

public class Cuir {
    private static String typeInventaire;
    private static String typeArmure;
    private static int classeArmure;

    public Cuir(){
        this.typeInventaire = "armure";
        this.typeArmure = "cuir";
        this.classeArmure = 11;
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
