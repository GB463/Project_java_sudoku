/**
 * Classe principale du programme.
 * Chef d'orchestre : coordonne le chargement, l'affichage et la résolution.
 * Le fichier grille.txt est chargé automatiquement.
 */
public class Main {

    public static void main(String[] args) {

        // Nom du fichier fixe
        String nomFichier = "grille.txt";

        // -------------------------------------------------------
        // ÉTAPE 1 : Charger la grille depuis grille.txt
        // -------------------------------------------------------

        System.out.println("Chargement de la grille depuis : " + nomFichier);
        int[][] valeurs = Chargeur.chargerDepuisFichier(nomFichier);

        // -------------------------------------------------------
        // ÉTAPE 2 : Créer la grille
        // -------------------------------------------------------

        Grille grille = new Grille(valeurs);

        // -------------------------------------------------------
        // ÉTAPE 3 : Afficher la grille initiale
        // -------------------------------------------------------

        System.out.println("\n=== GRILLE INITIALE ===\n");
        grille.afficher();

        // -------------------------------------------------------
        // ÉTAPE 4 : Résoudre la grille
        // -------------------------------------------------------

        Solveur solveur = new Solveur(grille);

        System.out.println("\nRésolution en cours...\n");

        if (solveur.resoudre()) {

            // -------------------------------------------------------
            // ÉTAPE 5 : Afficher la solution
            // -------------------------------------------------------

            System.out.println("=== GRILLE RÉSOLUE ===\n");
            grille.afficher();

        } else {
            System.out.println("Mauvais format du fichier");
        }
    }
}