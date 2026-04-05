package sn.zaina.l2gl.app.model;

/**
 * Interface Affichable : contrat de "capacité" d'affichage.
 *
 * Différence d'intention :
 * - "est un" (héritage) : Etudiant EST UNE Personne → partage de structure/état.
 * - "sait faire" (interface) : Etudiant SAIT s'afficher, Module aussi → contrat de comportement.
 *   Des types sans aucun lien hiérarchique peuvent implémenter la même interface.
 */
public interface Affichable {

    /**
     * Retourne une représentation lisible de l'objet.
     * @return une chaîne d'affichage
     */
    String afficher();
}

