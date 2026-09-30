package Items.TypeArme;

public class Masse {
    private final String Degats;
    private final String caracteristique;
    private final String TypeArme;
    private Boolean ArmePossedeParJoueur;

    public Masse(){
        this.Degats = "1d6";
        this.caracteristique = "Force";
        this.TypeArme = "ArmeDeMelee";
        this.ArmePossedeParJoueur = (Boolean) false;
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
