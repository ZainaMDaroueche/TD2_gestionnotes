// Déclaration du package : cette classe appartient au package model
package sn.zaina.l2gl.app.model;

/**
 * Classe Etudiant : représente un étudiant avec un matricule et un nom.
 * Un compteur statique permet de compter le nombre total d'étudiants créés.
 */
public class Etudiant {

    // Compteur statique : partagé par toutes les instances, compte le nombre total d'étudiants créés
    private static int compteur = 0;

    // Matricule unique de l'étudiant, final car il ne doit jamais changer après la création
    private final String matricule;

    // Nom de l'étudiant, modifiable via le setter setNom()
    private String nom;

    /**
     * Constructeur complet avec validation.
     * Vérifie que le matricule et le nom ne sont ni null ni vides.
     * Incrémente le compteur à chaque création d'étudiant.
     *
     * @param matricule le matricule unique de l'étudiant
     * @param nom       le nom de l'étudiant
     * @throws IllegalArgumentException si un paramètre est invalide
     */
    public Etudiant(String matricule, String nom) {
        // Vérification : le matricule ne doit pas être null ni vide (espaces seuls = vide)
        if (matricule == null || matricule.isBlank()) {
            throw new IllegalArgumentException("Le matricule ne peut pas être null ou vide.");
        }
        // Vérification : le nom ne doit pas être null ni vide
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être null ou vide.");
        }
        // Affectation du matricule
        this.matricule = matricule;
        // Affectation du nom
        this.nom = nom;
        // Incrémentation du compteur : un nouvel étudiant a été créé
        compteur++;
    }

    /**
     * Constructeur surchargé : crée un étudiant avec le nom "Inconnu" par défaut.
     * Appelle le constructeur complet via this(...) pour réutiliser la validation.
     *
     * @param matricule le matricule unique de l'étudiant
     */
    public Etudiant(String matricule) {
        // Appel du constructeur complet avec nom = "Inconnu" par défaut
        this(matricule, "Inconnu");
    }

    // ---- Getters ----

    /**
     * Retourne le matricule de l'étudiant.
     * @return le matricule (ex: "MAT001")
     */
    public String getMatricule() {
        return matricule;
    }

    /**
     * Retourne le nom de l'étudiant.
     * @return le nom (ex: "Zaina Mohamed")
     */
    public String getNom() {
        return nom;
    }

    // ---- Setter uniquement pour nom (pas de setter pour matricule car il est final) ----

    /**
     * Modifie le nom de l'étudiant.
     * La même validation que le constructeur est appliquée (ni null ni vide).
     *
     * @param nom le nouveau nom de l'étudiant
     * @throws IllegalArgumentException si le nom est null ou vide
     */
    public void setNom(String nom) {
        // Vérification : le nouveau nom ne doit pas être null ni vide
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être null ou vide.");
        }
        // Affectation du nouveau nom
        this.nom = nom;
    }

    // ---- Méthode statique ----

    /**
     * Retourne le nombre total d'étudiants créés depuis le début du programme.
     * Méthode statique : on l'appelle avec Etudiant.getCompteur() (pas besoin d'objet).
     *
     * @return le nombre total d'étudiants créés
     */
    public static int getCompteur() {
        return compteur;
    }

    // ---- Méthode afficher() ----

    /**
     * Affiche le matricule et le nom de l'étudiant dans la console.
     * Format : "matricule - nom"
     */
    public void afficher() {
        // Affichage du matricule suivi du nom, séparés par " - "
        System.out.println(matricule + " - " + nom);
    }

    // ---- toString() ----

    /**
     * Retourne une représentation textuelle de l'étudiant.
     * Affiche le matricule et le nom entre accolades.
     *
     * @return une chaîne décrivant l'étudiant
     */
    @Override
    public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom=" + nom + "}";
    }
}

