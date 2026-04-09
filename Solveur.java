/**
 * Classe responsable de la résolution de la grille de Sudoku.
 * Utilise l'algorithme de Backtracking (essai-erreur intelligent).
 */
public class Solveur {

    // La grille à résoudre
    private Grille grille;

    /**
     * Constructeur : reçoit la grille à résoudre.
     */
    public Solveur(Grille grille) {
        this.grille = grille;
    }

    /**
     * Lance la résolution de la grille.
     * @return true si la grille est résolue, false si aucune solution n'existe.
     */
    public boolean resoudre() {

        // Étape 1 : Chercher une case vide
        int[] caseVide = trouverCaseVide();

        // Si aucune case vide → la grille est complète → RÉSOLU !
        if (caseVide == null) {
            return true;
        }

        int ligne   = caseVide[0];
        int colonne = caseVide[1];

        // Étape 2 : Essayer les chiffres de 1 à 9
        for (int chiffre = 1; chiffre <= 9; chiffre++) {

            // Étape 3 : Vérifier si le chiffre est valide
            if (grille.estValide(ligne, colonne, chiffre)) {

                // Étape 4 : Écrire le chiffre
                grille.setValeur(ligne, colonne, chiffre);

                // Étape 5 : Appel récursif → case suivante
                if (resoudre()) {
                    return true;
                }

                // Étape 6 : Échec → on efface (backtrack)
                grille.setValeur(ligne, colonne, 0);
            }
        }

        // Aucun chiffre n'a fonctionné → on remonte
        return false;
    }

    /**
     * Cherche la première case vide dans la grille.
     * @return un tableau [ligne, colonne] ou null si aucune case vide.
     */
    private int[] trouverCaseVide() {
        for (int ligne = 0; ligne < Grille.TAILLE; ligne++) {
            for (int colonne = 0; colonne < Grille.TAILLE; colonne++) {
                if (grille.estVide(ligne, colonne)) {
                    return new int[]{ligne, colonne};
                }
            }
        }
        return null;
    }
}