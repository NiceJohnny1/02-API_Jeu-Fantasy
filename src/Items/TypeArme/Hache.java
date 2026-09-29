package Items.TypeArme;

public class Hache {
    private final String Degats;
    private final String caracteristique;
    private final String TypeArme;
    private Boolean ArmePossedeParJoueur;

    public Hache(){
        this.Degats = "1d8";
        this.caracteristique = "Force";
        this.TypeArme = "ArmeDeMelee";
        this.ArmePossedeParJoueur = false;
    }


    public String getDegats() {
        return Degats;
    }

    public String getCaracteristique() {
        return caracteristique;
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
