package gestQuizz;

import java.util.Scanner;

public class Etudiant {
    private String nom;
    private String prenom;
    private String groupe;
    private String ncin; // Numéro de carte d'identité nationale
    private String motDePasse; // Mot de passe de l'étudiant

    // Constructeur
    public Etudiant(String nom, String prenom, String groupe, String ncin, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.groupe = groupe;
        this.ncin = ncin;
        this.motDePasse = motDePasse;
    }

    public Etudiant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        
    }

    // Getters et Setters
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getGroupe() {
        return groupe;
    }

    public String getNcin() {
        return ncin;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    // Vérification étape 1 : nom, prénom, groupe, ncin
    public boolean verifierIdentite(String nom, String prenom, String groupe, String ncin) {
        return this.nom.equals(nom) && this.prenom.equals(prenom) 
            && this.groupe.equals(groupe) && this.ncin.equals(ncin);
    }

    // Vérification étape 2 : mot de passe
    public boolean verifierMotDePasse(String motDePasse) {
        return this.motDePasse.equals(motDePasse);
    }
}
