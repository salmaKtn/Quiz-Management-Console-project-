package gestQuizz;

public class Option {
	private String texte;
	private Boolean valide;
		
	//Constructeur 
	public Option(String texte, boolean valide) {
        this.texte = texte;
        this.valide = valide;
        
    }

    // Getters
    public String getTexte() {
        return texte;
    }

    public boolean isValide() {
        return valide;
    }
    
    // Setters
    public void setTexte(String texte) {
        this.texte = texte;
    }

    public void setValide(boolean valide) {
        this.valide = valide;
    }
    @Override
    public String toString() {
        return "Option: " + texte + " (Validité: " + (valide ? "Correct" : "Incorrect") + ")";
    }
}