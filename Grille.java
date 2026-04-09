/**
 * Classe représentant la grille complète de Sudoku (9x9).
 * Elle gère l'affichage et la validation des chiffres.
 */
public class Grille {

    // Le tableau 9x9 de cases
    private Case[][] cases;

    // Taille de la grille
    public static final int TAILLE = 9;

    /**
     * Constructeur : crée la grille à partir d'un tableau 9x9 d'entiers.
     */
    public Grille(int[][] valeurs) {
        cases = new Case[TAILLE][TAILLE];
        for (int ligne = 0; ligne < TAILLE; ligne++) {
            for (int colonne = 0; colonne < TAILLE; colonne++) {
                cases[ligne][colonne] = new Case(valeurs[ligne][colonne]);
            }
        }
    }

    /**
     * Retourne la valeur d'une case à la position (ligne, colonne).
     */
    public int getValeur(int ligne, int colonne) {
        return cases[ligne][colonne].getValeur();
    }

    /**
     * Modifie la valeur d'une case à la position (ligne, colonne).
     */
    public void setValeur(int ligne, int colonne, int valeur) {
        cases[ligne][colonne].setValeur(valeur);
    }

    /**
     * Vérifie si une case est vide.
     */
    public boolean estVide(int ligne, int colonne) {
        return cases[ligne][colonne].estVide();
    }

    /**
     * Vérifie si une case est fixe.
     */
    public boolean estFixe(int ligne, int colonne) {
        return cases[ligne][colonne].estFixe();
    }

    /**
     * Vérifie si un chiffre est valide à une position donnée.
     */
    public boolean estValide(int ligne, int colonne, int chiffre) {
        return !existeDansLigne(ligne, chiffre)
            && !existeDansColonne(colonne, chiffre)
            && !existeDansSousGrille(ligne, colonne, chiffre);
    }

    /**
     * Vérifie si un chiffre existe déjà dans la ligne donnée.
     */
    private boolean existeDansLigne(int ligne, int chiffre) {
        for (int col = 0; col < TAILLE; col++) {
            if (cases[ligne][col].getValeur() == chiffre) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si un chiffre existe déjà dans la colonne donnée.
     */
    private boolean existeDansColonne(int colonne, int chiffre) {
        for (int lig = 0; lig < TAILLE; lig++) {
            if (cases[lig][colonne].getValeur() == chiffre) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si un chiffre existe déjà dans la sous-grille 3x3.
     */
    private boolean existeDansSousGrille(int ligne, int colonne, int chiffre) {
        int debutLigne   = (ligne / 3) * 3;
        int debutColonne = (colonne / 3) * 3;

        for (int l = debutLigne; l < debutLigne + 3; l++) {
            for (int c = debutColonne; c < debutColonne + 3; c++) {
                if (cases[l][c].getValeur() == chiffre) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Affiche la grille en console avec les caractères de dessin de boîte.
     */
    public void afficher() {
        for (int ligne = 0; ligne < TAILLE; ligne++) {

            if (ligne == 0) {
                System.out.println("╔═══╤═══╤═══╦═══╤═══╤═══╦═══╤═══╤═══╗");
            } else if (ligne % 3 == 0) {
                System.out.println("╠═══╪═══╪═══╬═══╪═══╪═══╬═══╪═══╪═══╣");
            } else {
                System.out.println("╟───┼───┼───╫───┼───┼───╫───┼───┼───╢");
            }

            for (int colonne = 0; colonne < TAILLE; colonne++) {

                if (colonne == 0 || colonne % 3 == 0) {
                    System.out.print("║");
                } else {
                    System.out.print("│");
                }

                int valeur = cases[ligne][colonne].getValeur();
                if (valeur == 0) {
                    System.out.print("   ");
                } else {
                    System.out.print(" " + valeur + " ");
                }
            }

            System.out.println("║");
        }

        System.out.println("╚═══╧═══╧═══╩═══╧═══╧═══╩═══╧═══╧═══╝");
    }
}