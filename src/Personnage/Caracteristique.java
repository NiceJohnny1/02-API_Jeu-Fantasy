package Personnage;

public class Caracteristique {
    private String nom;
    private int valeur;
    private int modificateur;

    /* private int force;
    private int dexterite;
    private int constitution;
    private int intelligence;
    private int sagesse;
    private int charisme; */

    public Caracteristique(String nom, int valeur, Espece espece) {
        if (valeur < 3 || valeur > 18) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Valeur de caractéristique invalide");
        }

        // valeur += espece.bonus(nom);

        if (valeur > 20) {
            // envoyer erreur personnalisée
            return;
        }

        this.nom = nom;
        this.valeur = valeur;
        setModificateur();
    }

    private void setModificateur() {
        this.modificateur = (int) Math.floor((valeur - 10) / 2.0);
    }

    public int getModificateur() {
        return modificateur;
    }
}
