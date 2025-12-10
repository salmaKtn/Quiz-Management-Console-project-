package gestQuizz;

import java.util.ArrayList;

public class FeuilleDeScores {
    private ArrayList<Etudiant> etudiants; // Liste des étudiants
    private ArrayList<Integer> scores;    // Liste des scores correspondants

    // Constructeur
    public FeuilleDeScores(ArrayList<Etudiant> etudiants) {
        this.etudiants = etudiants;
        this.scores = new ArrayList<>();
        for (int i = 0; i < etudiants.size(); i++) {
            this.scores.add(-1); // Initialisation des scores à -1
        }
    }

    // Getter pour la liste des étudiants
    public ArrayList<Etudiant> getEtudiants() {
        return etudiants;
    }

    // Getter pour la liste des scores
    public ArrayList<Integer> getScores() {
        return scores;
    }

    // Méthode pour attribuer un score à un étudiant
    public void setScore(String nom, String prenom, int score) {
        // Recherche de l'étudiant par nom et prénom
        Etudiant etudiantTrouve = null;
        for (Etudiant e : etudiants) {
            if (e.getNom().equals(nom) && e.getPrenom().equals(prenom)) {
                etudiantTrouve = e;  // Étudiant trouvé
                break;  // On arrête la recherche dès qu'on a trouvé l'étudiant
            }
        }

        // Si l'étudiant a été trouvé, on met à jour son score
        if (etudiantTrouve != null) {
            int index = etudiants.indexOf(etudiantTrouve);  // Trouver l'index de l'étudiant trouvé
            scores.set(index, score);  // Mettre à jour le score à l'index correspondant
        }
    }

    // Méthode pour récupérer le score d'un étudiant
    public int getScore(Etudiant etudiant) {
        int index = etudiants.indexOf(etudiant);
        return (index != -1) ? scores.get(index) : -1;
    }

    // Méthode pour afficher la feuille des scores
    public void afficherFeuille() {
        System.out.println("Feuille des scores :");
        for (int i = 0; i < etudiants.size(); i++) {
            System.out.println("Étudiant : " + etudiants.get(i).getNom() + " " + etudiants.get(i).getPrenom() +
                    " - Score : " + scores.get(i));
        }
    }
    
    
}

