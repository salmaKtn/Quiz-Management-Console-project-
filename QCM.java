package gestQuizz;

import java.util.ArrayList;


public class QCM {
    private int numero; // Numéro du QCM
    private String question; // Texte de la question
    private ArrayList<Option> options; // Liste dynamique des options
    private double taux; // Taux de réponses correctes

    // Constructeur
    public QCM(int numero, String question, ArrayList<Option> options) {
        this.numero = numero;
        this.question = question;
        this.options = options; 
        this.taux = 0.0; // Par défaut
    }

    // Getters et setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public ArrayList<Option> getOptions() {
        return options;
    }

    public double getTaux() {
        return taux;
    }

    public void setTaux(double taux) {
        this.taux = taux;
    }

    // Méthode pour remplacer une question et ses options
    public void modifierQuestion(String nouvelleQuestion, ArrayList<Option> nouvellesOptions) {
        this.question = nouvelleQuestion;
        this.options = nouvellesOptions; // Remplace la liste d'options existante
    }
    public void afficherQCM() {
        System.out.println("Question " + numero + ": " + question);
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i).toString());
        }
    }
}
