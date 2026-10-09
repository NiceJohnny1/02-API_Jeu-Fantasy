package Personnage;

public enum Caracteristique {
    FORCE("Force"),
    DEXTERITE("Dextérité"),
    CONSTITUTION("Constitution"),
    INTELLIGENCE("Intelligence"),
    SAGESSE("Sagesse"),
    CHARISME("Charisme");

    private String nom;

    Caracteristique(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }
}
