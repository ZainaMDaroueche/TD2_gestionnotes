package sn.zaina.l2gl.app;

import sn.zaina.l2gl.app.model.Etudiant;
import sn.zaina.l2gl.app.model.Module;
import sn.zaina.l2gl.app.model.Note;
import sn.zaina.l2gl.app.model.MathUtils;

public class Main {
    static void main() {
        // Création d'étudiants
        Etudiant e1 = new Etudiant("MAT001", "Zaina Mohamed");
        Etudiant e2 = new Etudiant("MAT002"); // constructeur surchargé (nom = "Inconnu")

        // Affichage
        e1.afficher();
        e2.afficher();

        // Utilisation de getNom, setNom, getCompteur
        System.out.println("Nom de e2 : " + e2.getNom());
        e2.setNom("Zaida Ben Daoud");
        System.out.println("Nom modifié de e2 : " + e2.getNom());
        System.out.println("Nombre total d'étudiants créés : " + Etudiant.getCompteur());

        // Création de modules
        Module m1 = new Module("INF101", "Programmation Java", 3.0);
        Module m2 = new Module("MAT201", "Algèbre linéaire", 2.0);
        Module m3 = new Module("Pyt101", "Python");  // constructeur surchargé (coefficient = 1.0)

        System.out.println(m1);
        System.out.println(m2);
        System.out.println("Libellé de m3 : " + m3.getLibelle());

        // Création de notes
        Note n1 = new Note(e1, m1, 15.0);
        Note n2 = new Note(e1, m2, 12.5);

        System.out.println(n1);
        System.out.println(n2);

        // Utilisation de getEtudiant(), getValeur(), setValeur()
        System.out.println("Étudiant de n1 : " + n1.getEtudiant());
        System.out.println("Valeur de n1 : " + n1.getValeur());
        n2.setValeur(14.0);
        System.out.println("Nouvelle valeur de n2 : " + n2.getValeur());

        // Calcul de la moyenne pondérée
        Note[] notesE1 = { n1, n2 };
        double moyenne = MathUtils.moyennePonderee(notesE1);
        System.out.println("Moyenne pondérée de " + e1.getMatricule() + " : " + moyenne);

        // toString
        System.out.println(e1);
        System.out.println(e2);
    }
}

