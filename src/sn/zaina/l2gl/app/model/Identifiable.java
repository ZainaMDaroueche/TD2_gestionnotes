package sn.zaina.l2gl.app.model;

/**
 * Interface Identifiable : contrat pour les objets ayant une identité métier unique.
 * Utilisée par le Registre pour gérer les doublons.
 */
public interface Identifiable {

    /**
     * Retourne l'identifiant unique de l'objet.
     * @return l'identifiant sous forme de chaîne
     */
    String identifiant();
}

