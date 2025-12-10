package gestQuizz;

import java.util.HashMap;
import java.util.ArrayList;

public class Quiz {
    private String theme; // Le thème du Quiz
    private String auteur; // Auteur du Quiz
    private String groupe; // Groupe concerné
    private String code; // Code unique du Quiz
    private HashMap<Integer, QCM> qcms; // HashMap des QCMs avec le numéro de question comme clé
    private FeuilleDeScores feuille; // Feuille associée au Quiz

    // Constructeur
    public Quiz(String theme, String auteur, String groupe, String code, HashMap<Integer, QCM> qcms, FeuilleDeScores feuille) {
        this.theme = theme;
        this.auteur = auteur;
        this.groupe = groupe;
        this.code = code;
        this.qcms = new HashMap<>(); // Initialisation du HashMap des QCMs
        this.feuille = feuille; // Lier la feuille au quiz
    }
    
 // Constructeur non paramétré (nouveau)
    public Quiz() {
        this.theme = "Inconnu"; // Valeur par défaut
        this.auteur = "Inconnu"; // Valeur par défaut
        this.groupe = "Inconnu"; // Valeur par défaut
        this.code = "XXXX"; // Valeur par défaut
        this.qcms = new HashMap<>(); // Initialisation du HashMap des QCMs
        this.feuille = new FeuilleDeScores(new ArrayList<>()); // Créer une feuille de scores vide
    }

    // Getters
    public String getTheme() {
        return theme;
    }
    
    public String getAuteur() {
        return auteur;
    }
    
    public String getGroupe() {
        return groupe;
    }
    
    public String getCode() {
        return code;
    }
    
    
 // Setters
    public void setTheme(String theme) {
        this.theme = theme;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setGroupe(String groupe) {
        this.groupe = groupe;
    }

    public void setCode(String code) {
        this.code = code;
    }
    
    public void setQCMs(HashMap<Integer, QCM> qcms) {
        this.qcms = qcms;
    }

    public void setFeuille(FeuilleDeScores feuille) {
        this.feuille = feuille;
    }

    // Méthode pour ajouter un QCM
    public void ajouterQCM(QCM qcm) {
        this.qcms.put(qcm.getNumero(), qcm); // Ajoute le QCM avec son numéro comme clé
    }

    // Méthode pour supprimer un QCM (par son numéro)
    public void supprimerQCM(int numero) {
        qcms.remove(numero); // Supprime le QCM correspondant au numéro
    }

    // Méthode pour modifier un QCM (par son numéro)
    public void modifierQCM(int numero, QCM nouveauQCM) {
        if (qcms.containsKey(numero)) {
            qcms.put(numero, nouveauQCM); // Remplace l'ancien QCM par le nouveau
        }
    }

    // Getter pour accéder aux QCMs
    public HashMap<Integer, QCM> getQCMs() {
        return qcms;
    }

    // Getter pour accéder à la feuille
    public FeuilleDeScores getFeuille() {
        return feuille;
    }

    // Afficher les détails du Quiz
    public void afficherQuiz() {
        System.out.println("Thème : " + theme);
        System.out.println("Auteur : " + auteur);
        System.out.println("Groupe concerné : " + groupe);
        System.out.println("Code : " + code);
        System.out.println("Liste des QCMs : ");
        for (QCM qcm : qcms.values()) {
            qcm.afficherQCM(); // Appelle une méthode dans QCM pour afficher ses détails
        }
        feuille.afficherFeuille(); // Afficher la feuille associée
    }
}

