package tn.us3;

import java.util.ArrayList;

/**
 * Classe Etudiant : contient nom, prénom, liste de notes 
 * et méthodes de calcul de la moyenne.
 */
public class Etudiants {

    private String nom;
    private String prenom;
    private ArrayList<Notation> notes;
    private double moyenne;

    public Etudiants(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.notes = new ArrayList<>();
        this.moyenne = 0;
    }

    /**
     * Ajouter une note à l'étudiant.
     */
    public void ajouterNote(double n) {
        notes.add(new Notation(n));
    }

    /**
     * Calculer la moyenne de toutes les notes.
     */
    public void calculerMoyenne() {
        if (notes.isEmpty()) {
            moyenne = 0;
            return;
        }

        double somme = 0;
        for (Notation n : notes) {
            somme += n.getNote();
        }

        moyenne = somme / notes.size();
    }

    /**
     * Afficher les informations de l'étudiant.
     */
    public void afficher() {
        System.out.println("Étudiant : " + nom + " " + prenom);
        System.out.println("Notes :");

        if (notes.isEmpty()) {
            System.out.println(" - Aucune note pour le moment.");
        } else {
            for (Notation n : notes) {
                System.out.println(" - " + n.getNote());
            }
        }

        System.out.println("Moyenne : " + moyenne);
    }

    // Getters (optionnels si ton enseignant les demande)
    public double getMoyenne() {
        return moyenne;
    }
}