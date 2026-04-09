/**
 * Classe représentant une case de la grille de Sudoku.
 * Chaque case possède une valeur (0 à 9) et un état (fixe ou modifiable).
 */
public class Case {

    // La valeur de la case (0 = vide, 1 à 9 = chiffre)
    private int valeur;

    // True si la case fait partie des données initiales (non modifiable)
    private boolean estFixe;

    /**
     * Constructeur : crée une case avec sa valeur initiale.
     * Si la valeur est différente de 0, la case est fixe.
     */
    public Case(int valeur) {
        this.valeur = valeur;
        this.estFixe = (valeur != 0);
    }

    /**
     * Retourne la valeur de la case.
     */
    public int getValeur() {
        return valeur;
    }

    /**
     * Modifie la valeur de la case.
     * On ne peut modifier que les cases non fixes.
     */
    public void setValeur(int valeur) {
        if (!estFixe) {
            this.valeur = valeur;
        }
    }

    /**
     * Indique si la case est fixe (donnée initiale).
     */
    public boolean estFixe() {
        return estFixe;
    }

    /**
     * Indique si la case est vide (valeur = 0).
     */
    public boolean estVide() {
        return valeur == 0;
    }
}