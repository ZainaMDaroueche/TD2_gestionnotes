package sn.zaina.l2gl.app.model;

/**
 * Classe Note : représente la note obtenue par un étudiant dans un module.
 * Elle associe un Etudiant à un Module avec une valeur comprise entre 0 et 20.
 */
public class Note {

    // L'étudiant concerné par cette note (final car il ne change jamais après création)
    private final Etudiant etudiant;

    // Le module concerné par cette note (final car il ne change jamais après création)
    private final Module module;

    // La valeur de la note (entre 0 et 20), modifiable via le setter
    private double valeur;

    /**
     * Constructeur avec validation.
     * Vérifie que l'étudiant et le module ne sont pas null,
     * et que la valeur est comprise entre 0 et 20.
     *
     * @param e      l'étudiant associé à cette note
     * @param m      le module associé à cette note
     * @param valeur la valeur de la note (entre 0 et 20)
     * @throws IllegalArgumentException si un paramètre est invalide
     */
    public Note(Etudiant e, Module m, double valeur) {
        if (e == null) {
            throw new IllegalArgumentException("L'étudiant ne peut pas être null.");
        }
        if (m == null) {
            throw new IllegalArgumentException("Le module ne peut pas être null.");
        }
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La valeur de la note doit être comprise entre 0 et 20.");
        }
        this.etudiant = e;
        this.module = m;
        this.valeur = valeur;
    }

    // ---- Getters ----

    /**
     * Retourne l'étudiant associé à cette note.
     * @return l'objet Etudiant
     */
    public Etudiant getEtudiant() {
        return etudiant;
    }

    /**
     * Retourne le module associé à cette note.
     * @return l'objet Module
     */
    public Module getModule() {
        return module;
    }

    /**
     * Retourne la valeur de la note (entre 0 et 20).
     * @return la valeur de la note
     */
    public double getValeur() {
        return valeur;
    }

    // ---- Setter uniquement pour valeur (même validation que le constructeur) ----

    /**
     * Modifie la valeur de la note.
     * La même validation que le constructeur est appliquée (entre 0 et 20).
     *
     * @param valeur la nouvelle valeur de la note
     * @throws IllegalArgumentException si la valeur n'est pas entre 0 et 20
     */
    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La valeur de la note doit être comprise entre 0 et 20.");
        }
        this.valeur = valeur;
    }

    // ---- Méthode points() ----

    /**
     * Calcule les points obtenus pour cette note.
     * Points = valeur de la note × coefficient du module.
     * Exemple : note = 15, coefficient = 3 → points = 45.
     *
     * @return le nombre de points (valeur * coefficient)
     */
    public double points() {
        return valeur * module.getCoefficient();
    }

    // ---- toString() ----

    /**
     * Retourne une représentation textuelle de la note.
     * Affiche le matricule de l'étudiant, le code du module,
     * la valeur de la note et les points calculés.
     *
     * @return une chaîne décrivant la note
     */
    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant.getMatricule()
                + ", module=" + module.getCode()
                + ", valeur=" + valeur
                + ", points=" + points() + "}";
    }
}

