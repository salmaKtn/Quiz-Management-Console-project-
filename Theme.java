package gestQuizz;
import java.util.HashMap;
public class Theme {
    private String nom; // Nom du thème
    private HashMap<String, Quiz> quizzes; // Les quizzes associés au thème

    // Constructeur
    public Theme(String nom) {
        this.nom = nom;
        this.quizzes = new HashMap<>();
    }




    // Méthode pour ajouter un quiz
    public void ajouterQuiz(Quiz quiz) {
        if (quiz.getTheme().equalsIgnoreCase(this.nom)) {
            quizzes.put(quiz.getCode(), quiz);
        } else {
            System.out.println("Erreur : Le thème du Quiz ne correspond pas au thème \"" + this.nom + "\".");
        }
    }

    // Getter pour le nom du thème
    public String getNom() {
        return nom;
    }

    // Getter pour les quizzes
    public HashMap<String, Quiz> getQuizzes() {
        return quizzes;
    }

    // Méthode pour afficher tous les quizzes du thème
    public void afficherQuizzes() {
        System.out.println("Quizzes du thème \"" + nom + "\" :");
        for (Quiz quiz : quizzes.values()) {
            System.out.println("- " + quiz.getCode());
        }
    }
}
