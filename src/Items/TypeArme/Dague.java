package Items.TypeArme;

public class Dague {
    private final String Degats;
    private final String Caracteristique;
    private final String TypeArme;
    private Boolean ArmePossedeParJoueur;

    public Dague(){
        this.Degats = "1d4";
        this.Caracteristique = "Dexterite";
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

    public Boolean getArmePossedeParJoueur() {
        return ArmePossedeParJoueur;
    }

    public void setArmePossedeParJoueur(Boolean armePossedeParJoueur) {
        ArmePossedeParJoueur = armePossedeParJoueur;
    }
}
