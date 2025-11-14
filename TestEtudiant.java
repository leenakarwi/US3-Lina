package tn.us3;

/**
 * Classe principale pour tester l'US3.
 */
public class TestEtudiant {

    public static void main(String[] args) {

        // 1. Création d'un étudiant
        Etudiants etu = new Etudiants("Karoui", "Lina");

        // 2. Ajout de quelques notes
        etu.ajouterNote(15.5);
        etu.ajouterNote(18.0);
        etu.ajouterNote(12.75);

        // 3. Calcul de la moyenne
        etu.calculerMoyenne();

        // 4. Affichage des résultats
        etu.afficher();
    }
}