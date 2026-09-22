package Personnage;

public class NomHeros {
    // Tests à faire
    private String nom;
    private int longueur;
    private static final String CARACTERES_AUTORISES = "ABCDEFGHIJKLMNOPQRSTUVWXYZ ";

    public NomHeros(String nomHeros) {
        if (nomHeros.length() < 2 || nomHeros.length() > 30) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Longueur du nom de héros invalide");
        }

        if (nomPossedeSeulementCaracteresAutorises(nomHeros)) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Caractères invalides dans le nom de héros");
        }

        if (nomHeros.startsWith(" ") || nomHeros.endsWith(" ")) {
            // envoyer erreur personnalisée ?
            throw new IllegalArgumentException("Espace invalide au début ou à la fin du nom de héros");
        }

        this.nom = nomHeros;
        this.longueur = nomHeros.length();
    }

    private boolean nomPossedeSeulementCaracteresAutorises(String nomHeros) {
        String nomHerosToutMajuscule = nomHeros.toUpperCase();

        for (int i = 0; i < nomHerosToutMajuscule.length(); i++) {
            boolean estCaractereAutorise = false;

            for (int j = 0; j < CARACTERES_AUTORISES.length(); j++) {
                if (nomHerosToutMajuscule.charAt(i) == CARACTERES_AUTORISES.charAt(j)) {
                    estCaractereAutorise = true;
                    break;
                }
            }

            if (!estCaractereAutorise) {
                return false;
            }
        }

        return true;
    }

    public String getNom() {
        return nom;
    }

    public int getLongueur() {
        return longueur;
    }
}
