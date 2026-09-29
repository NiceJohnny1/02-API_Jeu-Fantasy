package Items.TypeArme;

public class EpeeLongue {
    private final String Degats;
    private final String Caracteristique;
    private final String TypeArme;
    private Boolean ArmePossedeParJoueur;

    public EpeeLongue(){
        this.Degats = "1d8";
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

    public Boolean getArmePossedeParJoueur() {
        return ArmePossedeParJoueur;
    }

    public void setArmePossedeParJoueur(Boolean armePossedeParJoueur) {
        ArmePossedeParJoueur = armePossedeParJoueur;
    }
}
