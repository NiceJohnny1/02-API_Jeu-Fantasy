package Personnage;

public abstract class Caracteristique {
    private int IdCaracteristique;
    private String nom;
    private int valeur;
    private int modificateur;

    public Caracteristique(int IdCaracteristique, String nom) {
        this.IdCaracteristique = IdCaracteristique;
        this.nom = nom;
    }

    public Caracteristique(int IdCaracteristique, String nom, int valeur) {
        this(IdCaracteristique, nom, valeur, null);
    }

    public Caracteristique(int IdCaracteristique, String nom, int valeur, Espece espece) {
        if (valeur < 3 || valeur > 18) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Valeur de caractéristique invalide");
        }

        if (espece != null) {
            valeur += espece.getBonusCarateristique(nom);

            if (valeur < 3 || valeur > 20) {
                // envoyer erreur personnalisée
                return;
            }
        }

        this.IdCaracteristique = IdCaracteristique;
        this.nom = nom;
        this.valeur = valeur;
        setModificateur();
    }

    private void setModificateur() {
        this.modificateur = (int) Math.floor((valeur - 10) / 2.0);
    }

    public final int getIdCaracteristique() {
        return IdCaracteristique;
    }

    public final String getNom() {
        return nom;
    }

    public final int getValeur() {
        return valeur;
    }

    public final int getModificateur() {
        return modificateur;
    }
}
