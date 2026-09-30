package Items.TypeArme;

public class Baton {
    private final String Degats;
    private final String Caracteristique;
    private final String TypeArme;
    private Boolean ArmePossedeParJoueur;

    public Baton(){
        this.Degats = "1d6";
        this.Caracteristique = "Force";
        this.TypeArme = "ArmeDeMelee";
        this.ArmePossedeParJoueur = (Boolean) false;
    }

    public String getDegats() {
        return Degats;
    }


    public String getCaracteristique() {
        return Caracteristique;
    }

    public String getTypeArme() {
        return TypeArme;
    }

}
