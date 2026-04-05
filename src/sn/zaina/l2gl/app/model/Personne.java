package sn.zaina.l2gl.app.model;

/**
 * Classe abstraite Personne : représente une personne avec un nom et un email.
 *
 * Pourquoi abstract ?
 * - Personne est abstraite car elle ne représente pas une entité concrète du domaine.
 *   On ne crée jamais "une personne" seule, mais toujours un Etudiant ou un Enseignant.
 * - Cela empêche concrètement d'écrire : new Personne("nom", "email") — le compilateur refuse.
 * - Elle sert de socle commun pour factoriser nom, email, et imposer un contrat (role()).
 */
public abstract class Personne {

    // Nom de la personne, immuable après construction
    private final String nom;

    // Email de la personne, immuable après construction
    private final String email;

    /**
     * Constructeur avec validations robustes.
     *
     * @param nom   le nom de la personne (non null, non vide)
     * @param email l'email de la personne (non null, non vide, doit contenir '@')
     * @throws IllegalArgumentException si un paramètre est invalide
     */
    public Personne(String nom, String email) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être null ou vide.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("L'email ne peut pas être null ou vide.");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("L'email doit contenir le caractère '@'.");
        }
        this.nom = nom;
        this.email = email;
    }

    // ---- Getters uniquement (pas de setters : immuabilité) ----

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    // ---- Méthode abstraite : chaque sous-classe doit définir son rôle ----

    /**
     * Retourne le rôle de la personne (ex: "Étudiant", "Enseignant").
     * @return le rôle sous forme de chaîne
     */
    public abstract String role();

    // ---- Méthode concrète identite() : redéfinissable par les sous-classes ----

    /**
     * Retourne une chaîne lisible représentant l'identité de la personne.
     * @return nom + email
     */
    public String identite() {
        return nom + " <" + email + ">";
    }

    // ---- Méthode template final : carte() ----

    /**
     * Construit une carte d'identité officielle en format texte standard.
     * Cette méthode est final : aucun enfant ne peut la redéfinir.
     * Elle utilise role() (abstraite) et identite() (redéfinissable) pour personnaliser le contenu,
     * tout en imposant un format fixe.
     *
     * Image : "vous pouvez décorer (via role/identite), pas toucher aux fondations (le format carte)".
     *
     * @return la carte formatée
     */
    public final String carte() {
        return "ROLE: " + role() + "\n"
             + "IDENTITE: " + identite() + "\n"
             + "CONTACT: " + email;
    }

    @Override
    public String toString() {
        return role() + "{nom=" + nom + ", email=" + email + "}";
    }
}

