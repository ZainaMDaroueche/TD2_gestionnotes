// Déclaration du package : cette classe appartient au package model
package sn.zaina.l2gl.app.model;

/**
 * Classe Module : représente un module (matière) d'enseignement.
 * Chaque module a un code, un libellé et un coefficient.
 * Les champs sont final car un module ne change pas après sa création.
 */
public class Module {

    // Code unique du module (ex: "INF101"), ne peut pas être modifié après création
    private final String code;

    // Nom complet du module (ex: "Programmation Java"), ne peut pas être modifié après création
    private final String libelle;

    // Coefficient du module utilisé pour le calcul de la moyenne pondérée, ne peut pas être modifié après création
    private final double coefficient;

    /**
     * Constructeur complet avec validation.
     * Vérifie que le code et le libellé ne sont ni null ni vides,
     * et que le coefficient est strictement positif.
     *
     * @param code        le code unique du module
     * @param libelle     le nom complet du module
     * @param coefficient le coefficient du module (doit être > 0)
     * @throws IllegalArgumentException si un paramètre est invalide
     */
    public Module(String code, String libelle, double coefficient) {
        // Vérification : le code ne doit pas être null ni vide (espaces seuls = vide)
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Le code du module ne peut pas être null ou vide.");
        }
        // Vérification : le libellé ne doit pas être null ni vide
        if (libelle == null || libelle.isBlank()) {
            throw new IllegalArgumentException("Le libellé du module ne peut pas être null ou vide.");
        }
        // Vérification : le coefficient doit être strictement positif (> 0)
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Le coefficient doit être strictement positif.");
        }
        // Affectation des valeurs aux attributs
        this.code = code;
        this.libelle = libelle;
        this.coefficient = coefficient;
    }

    /**
     * Constructeur surchargé : crée un module avec un coefficient par défaut de 1.0.
     * Appelle le constructeur complet via this(...) pour réutiliser la validation.
     *
     * @param code    le code unique du module
     * @param libelle le nom complet du module
     */
    public Module(String code, String libelle) {
        // Appel du constructeur complet avec coefficient = 1.0 par défaut
        this(code, libelle, 1.0);
    }

    // ---- Getters ----

    /**
     * Retourne le code du module.
     * @return le code (ex: "INF101")
     */
    public String getCode() {
        return code;
    }

    /**
     * Retourne le libellé (nom) du module.
     * @return le libellé (ex: "Programmation Java")
     */
    public String getLibelle() {
        return libelle;
    }

    /**
     * Retourne le coefficient du module.
     * @return le coefficient (ex: 3.0)
     */
    public double getCoefficient() {
        return coefficient;
    }

    // ---- toString() ----

    /**
     * Retourne une représentation textuelle du module.
     * Affiche le code, le libellé et le coefficient.
     *
     * @return une chaîne décrivant le module
     */
    @Override
    public String toString() {
        return "Module{code=" + code + ", libelle=" + libelle + ", coefficient=" + coefficient + "}";
    }
}

