package gestQuizz;

public class Enseignant {
	
		private String nom;
	    private String prenom;
	    private String codeSecret; // Code secret pour l'authentification

	    // Constructeur
	    public Enseignant(String nom, String prenom, String codeSecret) {
	        this.nom = nom;
	        this.prenom = prenom;
	        this.codeSecret = codeSecret;
	    }

	    // Getters
	    public String getNom() {
	        return nom;
	    }

	    public String getPrenom() {
	        return prenom;
	    }

	    public String getCodeSecret() {
	        return codeSecret;
	    }

	    // Vérification étape 1 : nom et prénom
	    public boolean verifierIdentite(String nom, String prenom) {
	        return this.nom.equals(nom) && this.prenom.equals(prenom);
	    }

	    // Vérification étape 2 : code secret
	    public boolean verifierCodeSecret(String codeSecret) {
	        return this.codeSecret.equals(codeSecret);
	    }
	}
