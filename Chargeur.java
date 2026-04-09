import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Classe responsable du chargement de la grille de Sudoku depuis un fichier texte.
 */
public class Chargeur {

    /**
     * Charge une grille depuis un fichier texte.
     * @param cheminFichier le chemin vers le fichier
     * @return un tableau 9x9 d'entiers représentant la grille
     */
    public static int[][] chargerDepuisFichier(String cheminFichier) {

        int[][] valeurs = new int[9][9];

        try {
            BufferedReader lecteur = new BufferedReader(
                new FileReader(cheminFichier)
            );

            int numeroLigne = 0;
            String ligne;

            while ((ligne = lecteur.readLine()) != null) {

                // Vérifier qu'on ne dépasse pas 9 lignes
                if (numeroLigne >= 9) {
                    lecteur.close();
                    throw new Exception(
                        "Erreur : le fichier contient plus de 9 lignes."
                    );
                }

                // Découper la ligne en valeurs séparées par des espaces
                String[] parties = ligne.trim().split("\\s+");

                // Vérifier qu'il y a exactement 9 valeurs par ligne
                if (parties.length != 9) {
                    lecteur.close();
                    throw new Exception(
                        " nombre incorrect de lignes ou de colonnes"
                    );
                }

                // Convertir chaque valeur en entier
                for (int col = 0; col < 9; col++) {
                    int valeur = Integer.parseInt(parties[col]);

                    // Vérifier que la valeur est entre 0 et 9
                    if (valeur < 0 || valeur > 9) {
                        lecteur.close();
                        throw new Exception(
                            "Erreur : valeur invalide '" + valeur
                            + "' à la ligne " + (numeroLigne + 1)
                            + ", colonne " + (col + 1) + "."
                        );
                    }

                    valeurs[numeroLigne][col] = valeur;
                }

                numeroLigne++;
            }

            lecteur.close();

            // Vérifier qu'on a bien 9 lignes au total
            if (numeroLigne < 9) {
                throw new Exception(
                    "Erreur : le fichier contient seulement "
                    + numeroLigne + " ligne(s) au lieu de 9."
                );
            }

        } catch (java.io.FileNotFoundException e) {
            System.out.println("Erreur : fichier introuvable → " + cheminFichier);
            System.exit(1);

        } catch (NumberFormatException e) {
            System.out.println("Erreur : le fichier contient une valeur non numérique.");
            System.exit(1);

        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier : " + e.getMessage());
            System.exit(1);

        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.exit(1);
        }

        return valeurs;
    }
}