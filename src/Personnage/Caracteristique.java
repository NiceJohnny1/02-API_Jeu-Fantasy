package Personnage;

public abstract class Caracteristique {
    private static int IdCaracteristique;
    private static String nom;
    private int valeur;
    private int modificateur;

    public Caracteristique(int valeur) {
        this(valeur, null);
    }

    public Caracteristique(int valeur, Espece espece) {
        if (valeur < 3 || valeur > 18) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Valeur de caractéristique invalide");
        }

        if (espece != null) {
            // À implémenter après l'implémentation des espèces
            // valeur += espece.bonus(nom);

            if (valeur < 3 || valeur > 20) {
                // envoyer erreur personnalisée
                return;
            }
        }

        this.valeur = valeur;
        setModificateur();
    }

    private void setModificateur() {
        this.modificateur = (int) Math.floor((valeur - 10) / 2.0);
    }

    public static int getIdCaracteristique() {
        return IdCaracteristique;
    }

    public static String getNom() {
        return nom;
    }

    public final int getValeur() {
        return valeur;
    }

    public final int getModificateur() {
        return modificateur;
    }
}
