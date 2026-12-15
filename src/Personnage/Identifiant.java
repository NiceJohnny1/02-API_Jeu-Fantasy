package Personnage;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Identité technique d'un héros.
 * Value Object : aucune signification métier, immuable, comparé par valeur.
 */
public class Identifiant {

    // Compteur partagé par tout le système (static = un seul pour toute l'application).
    // AtomicInteger : incrémentation indivisible, deux requêtes simultanées
    // ne peuvent pas obtenir le même numéro.
    private static final AtomicInteger COMPTEUR = new AtomicInteger(0);

    // final : impossible à réassigner après construction.
    private final int valeur;

    // Sert à RECONSTRUIRE un identifiant existant.
    public Identifiant(int valeur) {
        if (valeur <= 0) {
            throw new IllegalArgumentException("Un identifiant doit être positif.");
        }
        this.valeur = valeur;
    }

    // Sert à créer un identifiant NEUF.
    public static Identifiant generer() {
        return new Identifiant(COMPTEUR.incrementAndGet());
    }

    public int valeur() {
        return valeur;
    }

    // Comparaison par valeur : nécessaire pour retrouver un héros dans une collection.
    @Override
    public boolean equals(Object autre) {
        if (this == autre) return true;
        if (!(autre instanceof Identifiant)) return false;
        return this.valeur == ((Identifiant) autre).valeur;
    }

    // Obligatoire avec equals : deux objets égaux doivent avoir le même hashCode.
    @Override
    public int hashCode() {
        return Integer.hashCode(valeur);
    }

    @Override
    public String toString() {
        return String.valueOf(valeur);
    }
}
