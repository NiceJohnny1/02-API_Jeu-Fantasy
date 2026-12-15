package Items.TypeArme;
 public class Arc {
     private final String Degats;
     private final String Caracteristique;
     private final String TypeArme;
     private Boolean ArmePossedeParJoueur;

     public Arc() {
         Degats = "1d8";
         Caracteristique = "Dexterite";
         TypeArme = "ArmeADistance";
         ArmePossedeParJoueur = (Boolean) true;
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
