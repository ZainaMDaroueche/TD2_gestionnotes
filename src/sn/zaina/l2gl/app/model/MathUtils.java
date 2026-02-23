// Déclaration du package : cette classe appartient au package model
package sn.zaina.l2gl.app.model;

/**
 * Classe utilitaire pour les calculs mathématiques sur les notes.
 * Elle ne contient que des méthodes statiques (pas besoin de créer un objet).
 */
public class MathUtils {

    // Constructeur privé : empêche l'instanciation de cette classe avec "new MathUtils()"
    // Car c'est une classe utilitaire, on utilise directement ses méthodes statiques
    private MathUtils() {
    }

    /**
     * Calcule la moyenne pondérée d'un tableau de notes.
     * Formule : Moyenne = somme(valeur × coefficient) / somme(coefficients)
     *
     * @param notes le tableau de notes à utiliser pour le calcul
     * @return la moyenne pondérée
     * @throws IllegalArgumentException si le tableau est null, vide, ou si la somme des coefficients est zéro
     */
    public static double moyennePonderee(Note[] notes) {

        // Vérification : le tableau ne doit pas être null ni vide
        if (notes == null || notes.length == 0) {
            throw new IllegalArgumentException("Le tableau de notes ne peut pas être null ou vide.");
        }

        // Variable pour accumuler la somme des points (valeur × coefficient)
        double totalPoints = 0;

        // Variable pour accumuler la somme des coefficients
        double totalCoeff = 0;

        // Parcours de chaque note du tableau avec une boucle for-each
        for (Note n : notes) {
            // On ajoute les points de cette note (valeur × coefficient du module)
            totalPoints += n.points();
            // On ajoute le coefficient du module de cette note
            totalCoeff += n.getModule().getCoefficient();
        }

        // Vérification : la somme des coefficients ne doit pas être zéro (division par zéro)
        if (totalCoeff == 0) {
            throw new IllegalArgumentException("La somme des coefficients ne peut pas être zéro.");
        }

        // On retourne la moyenne pondérée : somme des points / somme des coefficients
        return totalPoints / totalCoeff;
    }
}

