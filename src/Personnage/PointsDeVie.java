package Personnage;

/**
 * Points de vie d'un héros.
 * Invariant : 0 <= actuels <= max, et max >= 1.
 * Reçoit le maximum, ne le calcule pas.
 */
public class PointsDeVie {
    private int pointsVieActuels;
    private final int pointsMax;

    public PointsDeVie(int pointsMax) {
        if (pointsMax < 1) {
            throw new IllegalArgumentException("Le nombre de points de vie maximum doit être d'au moins 1.");
        }
        this.pointsMax = pointsMax;
        this.pointsVieActuels = pointsMax; // PV pleins à la création
    }

    // Les dégâts se TRONQUENT à 0 : jamais de PV négatifs.
    public void subirDegats(int montant) {
        if (montant < 0) {
            throw new IllegalArgumentException("Le montant des dégâts doit être positif.");
        }
        this.pointsVieActuels -= montant;
        if (this.pointsVieActuels < 0) {
            this.pointsVieActuels = 0;
        }
    }

    // Les soins sont plafonnés au maximum.
    // Aucune garde "hors combat" : un héros à 0 PV peut être soigné (spec, sections 6 et 12).
    public void soigner(int montant) {
        if (montant < 0) {
            throw new IllegalArgumentException("Le montant des soins doit être positif.");
        }
        this.pointsVieActuels += montant;
        if (this.pointsVieActuels > this.pointsMax) {
            this.pointsVieActuels = this.pointsMax;
        }
    }

    public boolean estHorsCombat() {
        return this.pointsVieActuels == 0;
    }

    public int pointsVieActuels() {
        return this.pointsVieActuels;
    }

    public int pointsVieMax() {
        return this.pointsMax;
    }
}
