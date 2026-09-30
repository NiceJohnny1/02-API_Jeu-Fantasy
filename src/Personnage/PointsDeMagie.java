package Personnage;

/**
 * Points de magie d'un héros.
 * Invariant : 0 <= actuels <= max.
 * Différence clé avec les PV : une dépense impossible est REFUSÉE, pas tronquée.
 */
public class PointsDeMagie {
    private int pointsMagieActuels;
    private final int pointsMax;

    public PointsDeMagie(int pointsMax) {
        // 0 est valide : Guerrier et Rôdeur n'ont pas de magie.
        if (pointsMax < 0) {
            throw new IllegalArgumentException("Le nombre de points de magie maximum ne peut pas être négatif.");
        }
        this.pointsMax = pointsMax;
        this.pointsMagieActuels = pointsMax;
    }

    // Vérification AVANT la soustraction : si on refuse, rien ne change.
    // IllegalStateException : l'argument est correct, c'est l'état qui empêche l'action.
    public void depenser(int cout) {
        if (cout < 0) {
            throw new IllegalArgumentException("Le coût de magie doit être positif.");
        }
        if (this.pointsMagieActuels < cout) {
            throw new IllegalStateException("Magie insuffisante.");
        }
        this.pointsMagieActuels -= cout;
    }

    public void restaurer(int montant) {
        if (montant < 0) {
            throw new IllegalArgumentException("Le montant de restauration doit être positif.");
        }
        this.pointsMagieActuels += montant;
        if (this.pointsMagieActuels > this.pointsMax) {
            this.pointsMagieActuels = this.pointsMax;
        }
    }

    // Permet à l'appelant de vérifier avant de tenter une dépense.
    public boolean peutDepenser(int cout) {
        return this.pointsMagieActuels >= cout;
    }

    // Utilisé par le repos (section 15).
    public void restaurerTout() {
        this.pointsMagieActuels = this.pointsMax;
    }

    public int pointsMagieActuels() {
        return this.pointsMagieActuels;
    }

    public int pointsMagieMax() {
        return this.pointsMax;
    }
}
