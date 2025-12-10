package gestQuizz;

import java.util.Scanner;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Base de données statique des étudiants
        List<Etudiant> etudiants = Arrays.asList(
        		new Etudiant("Ben Salah", "Ali", "Groupe 1", "13526477", "1234"),
        		new Etudiant("Khaled", "Sara", "Groupe 2", "25526477", "5678"),
        		new Etudiant("Saidi", "Mariam", "Groupe 3", "13526447", "91011"),
        		new Etudiant("Salah", "Ala", "Groupe 1", "155260457", "1234"),
        		new Etudiant("slouma", "Sara", "Groupe 4", "11526477", "5678"),
        		new Etudiant("amine", "Mariam", "Groupe 3", "135257577", "91011")
        );

        // Base de données statique des enseignants
        List<Enseignant> enseignants = Arrays.asList(
        		new Enseignant("Abdelkhalek", "Rihab", "azerty123"),
        		new Enseignant("Chaieb", "Fatma", "pass456"),
        		new Enseignant("Mansour", "Khalil", "key789"),
        		new Enseignant("Trabelsi", "Rim", "secret321")
        );
      
        
        // Déclaration de la HashMap pour stocker les thèmes
        HashMap<String, Theme> themes = new HashMap<>();
        themes.put("POO", new Theme("POO"));
        themes.put("COOSI", new Theme("COOSI"));
        themes.put("PWEB", new Theme("PWEB"));
        themes.put("IOT", new Theme("IOT"));
        themes.put("Fond. IA", new Theme("Fond. IA"));

        System.out.println("************************************************");
        System.out.println("* Bienvenue à la plateforme des Quizz         *");
        System.out.println("* pour les étudiants de 2ᵉ année en Business Computing ! *");
        System.out.println("************************************************");

        int choix = 0;

        // Boucle principale pour le menu
        while (choix != 3) {
            System.out.println("\n=== Menu Principal ===");
            System.out.println("1. Se connecter en tant qu'étudiant");
            System.out.println("2. Se connecter en tant qu'enseignant");
            System.out.println("3. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la ligne restante

            if (choix == 1) {
                // Authentification Étudiant
                if (authentifierEtudiant(scanner, etudiants)) {
                   menuEtudiant(scanner,themes,etudiants); // Accéder au menu étudiant si authentifié
                } else {
                    System.out.println("Retour au menu principal.");
                }
            } else if (choix == 2) {
                // Authentification Enseignant
                if (authentifierEnseignant(scanner, enseignants)) {
                   menuEnseignant(scanner, themes, etudiants,enseignants ); // Accéder au menu enseignant si authentifié
                } else {
                    System.out.println("Retour au menu principal.");
                }
            } else if (choix == 3) {
            	// Visualiser le contenu de la HashMap 'themes' avec un compteur
            	System.out.println("\n=== Liste des Thèmes et leur Contenu ===");
            	int k = 1; // Initialisation du compteur

            	for (HashMap.Entry<String, Theme> entry : themes.entrySet()) {
            	    String nomTheme = entry.getKey(); // La clé de la HashMap (nom du thème)
            	    Theme theme = entry.getValue();   // La valeur associée (objet Theme)

            	    // Afficher le numéro et le nom du thème
            	    System.out.println(k + ". Thème : " + nomTheme);

            	    // Récupérer la HashMap des quizzes
            	    HashMap<String, Quiz> quizzes = theme.getQuizzes();

            	    if (quizzes != null && !quizzes.isEmpty()) {
            	        System.out.println("   Contient les Quiz suivants :");
            	        for (HashMap.Entry<String, Quiz> quizEntry : quizzes.entrySet()) {
            	            String codeQuiz = quizEntry.getKey();
            	            Quiz quiz = quizEntry.getValue();
            	            System.out.println("      - Quiz : " + codeQuiz + " (Auteur : " + quiz.getAuteur() + ")");
            	        }
            	    } else {
            	        System.out.println("   Aucun quiz dans ce thème.");
            	    }

            	    k++; // Incrémenter le compteur
            	}

            	System.out.println("Merci d'avoir utilisé la plateforme. À bientôt !");
                }
               

                
             else {
                System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }

        scanner.close();
        
        
    }

    public static boolean authentifierEtudiant(Scanner scanner, List<Etudiant> etudiants) {
        System.out.print("Entrez votre nom : ");
        String nom = scanner.nextLine();

        System.out.print("Entrez votre prénom : ");
        String prenom = scanner.nextLine();

        System.out.print("Entrez votre groupe : ");
        String groupe = scanner.nextLine();

        System.out.print("Entrez votre numéro CIN : ");
        String ncin = scanner.nextLine();

        // Recherche de l'étudiant correspondant
        for (Etudiant etudiant : etudiants) {
            if (etudiant.verifierIdentite(nom, prenom, groupe, ncin)) {
                System.out.print("Entrez votre mot de passe : ");
                String motDePasse = scanner.nextLine();

                if (etudiant.verifierMotDePasse(motDePasse)) {
                    System.out.println("Authentification réussie. Bienvenue, " + nom + " " + prenom + " !");
                    return true; // Authentification réussie
                } else {
                    System.out.println("Mot de passe incorrect. Authentification échouée.");
                    return false; // Échec de l'authentification
                }
            }
        }

        System.out.println("Identité incorrecte. Authentification échouée.");
        return false; // Étudiant introuvable
    }

    public static boolean authentifierEnseignant(Scanner scanner, List<Enseignant> enseignants) {
        System.out.print("Entrez votre nom : ");
        String nom = scanner.nextLine();

        System.out.print("Entrez votre prénom : ");
        String prenom = scanner.nextLine();

        // Recherche de l'enseignant correspondant
        for (Enseignant enseignant : enseignants) {
            if (enseignant.verifierIdentite(nom, prenom)) {
                System.out.print("Entrez votre code secret : ");
                String codeSecret = scanner.nextLine();

                if (enseignant.verifierCodeSecret(codeSecret)) {
                    System.out.println("Authentification réussie. Bienvenue, " + nom + " " + prenom + " !");
                    return true; // Authentification réussie
                } else {
                    System.out.println("Code secret incorrect. Authentification échouée.");
                    return false; // Échec de l'authentification
                }
            }
        }

        System.out.println("Nom ou prénom incorrect. Authentification échouée.");
        return false; // Enseignant introuvable
    }
    
    public static void menuEnseignant(Scanner scanner,HashMap<String, Theme> themes, List<Etudiant> etudiants, List<Enseignant> enseignants) {
        int choix = 0;
        while (choix != 7) {
            System.out.println("\n=== Menu Enseignant ===");
            System.out.println("1. Créer un Quiz");
            System.out.println("2.Visualiser un Quiz");
            System.out.println("3.Supprimer un Quiz");
            System.out.println("4.Modifier un Quiz");
            System.out.println("5.Visualiser la liste des étudiants par scores");
            System.out.println("6.Visualiser le taux de réussite d'un Quiz");
            System.out.println("7. Retourner au menu principal");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la ligne restante

            if (choix == 1) {
            	
            	 // Demander l'identité de l'enseignant
                System.out.print("Entrez votre nom : ");
                String nom = scanner.nextLine();
                System.out.print("Entrez votre prénom : ");
                String prenom = scanner.nextLine();

                // Vérifier si l'enseignant existe
                Enseignant enseignantTrouve = null;
                int i = 0;
                while (i < enseignants.size()) {
                    Enseignant enseignant = enseignants.get(i);
                    if (enseignant.verifierIdentite(nom, prenom)) {
                        enseignantTrouve = enseignant;
                        break;
                    }
                    i++;
                }

                if (enseignantTrouve == null) {
                    System.out.println("Identité incorrecte ! Veuillez réessayer.");
                    return;
                }
             // Créer l'objet Quiz
                 Quiz quiz = new Quiz();
                 quiz.setAuteur("Dr."+nom+" "+prenom);
                
              // Afficher les thèmes disponibles avec un compteur
                 System.out.println("\n=== Thèmes disponibles ===");
                 List<String> nomsThemes = new ArrayList<>(themes.keySet()); // Récupérer les noms des thèmes (les clés de la HashMap)
                 for (int j = 0; j < nomsThemes.size(); j++) {
                     System.out.println((j + 1) + ". " + nomsThemes.get(j));
                 }

                 // Sélectionner un thème pour le Quiz
                 System.out.print("Choisissez un thème : ");
                 int choixTheme = scanner.nextInt();
                 scanner.nextLine(); // Consommer la ligne restante

                 // Ajouter directement le nom du thème sélectionné au quiz
                 quiz.setTheme(nomsThemes.get(choixTheme - 1)); // Extraire et définir le nom du thème directement


                // Demander le groupe d'étudiants concerné
                System.out.print("Quel groupe d'étudiants voulez-vous associer à ce quiz ? ");
                String groupe = "Groupe "+scanner.nextLine();
                quiz.setGroupe(groupe);
                
                // Filtrer les étudiants par groupe
                ArrayList<Etudiant> etudiantsDuGroupe = new ArrayList<>();
                for (Etudiant etudiant : etudiants) {
                    if (etudiant.getGroupe().equalsIgnoreCase(groupe)) {
                        etudiantsDuGroupe.add(etudiant);
                    }
                }
                

                // Créer la feuille de scores pour le groupe sélectionné
                FeuilleDeScores feuilleDeScores = new FeuilleDeScores(etudiantsDuGroupe);
                quiz.setFeuille(feuilleDeScores);
                System.out.println("Feuille de scores créée pour le " + groupe + " !");
               // feuilleDeScores.afficherFeuille();
                
             // Demander le code du quiz (sans vérification d'unicité pour l'instant)
                System.out.print("Entrez le code unique pour le quiz : ");
                String code = scanner.nextLine();
                quiz.setCode(code);
                
                
                
             // Ajouter des QCM au quiz
                boolean ajouterQCM = true;
                while (ajouterQCM) {
                    System.out.println("\n=== Ajouter un QCM au quiz ===");
                    System.out.print("Entrez le numéro du QCM : ");
                    int numero = scanner.nextInt();
                    scanner.nextLine(); // Consommer la ligne restante
                    System.out.print("Entrez la question du QCM : ");
                    String question = scanner.nextLine();

                    // Ajouter les options pour le QCM
                    ArrayList<Option> options = new ArrayList<>();
                    boolean ajouterOption = true;
                    while (ajouterOption) {
                        System.out.print("Entrez le texte de l'option : ");
                        String texte = scanner.nextLine();
                        System.out.print("Cette option est-elle correcte ? (true/false) : ");
                        boolean valide = scanner.nextBoolean();
                        scanner.nextLine(); // Consommer la ligne restante

                        options.add(new Option(texte, valide));

                        System.out.print("Voulez-vous ajouter une autre option ? (oui/non) : ");
                        String reponse = scanner.nextLine();
                        if (reponse.equalsIgnoreCase("non")) {
                            ajouterOption = false;
                        }
                    }
                 // Créer le QCM
                    QCM qcm = new QCM(numero, question, options);
                    quiz.ajouterQCM(qcm); // Ajouter le QCM au quiz

                    
                    ;
                    System.out.print("Voulez-vous ajouter un autre QCM ? (oui/non) : ");
                    String reponseQCM = scanner.nextLine();
                    if (reponseQCM.equalsIgnoreCase("non")) {
                        ajouterQCM = false;
                    }
                    
                }
               
                themes.get(nomsThemes.get(choixTheme - 1)).ajouterQuiz(quiz);
            
                // Confirmation
                System.out.println("\nQuiz créé avec succès !");
                //quiz.afficherQuiz();
               // themes.get(nomsThemes.get(choixTheme - 1)).afficherQuizzes();
            } else if (choix == 2) {
            	 System.out.println("Quel Quiz voulez-vous visualiser ?");
            	    String codeQ = scanner.nextLine(); // Code du quiz à rechercher

            	    boolean quizTrouve = false; // Variable pour savoir si le quiz a été trouvé

            	    // Parcourir tous les thèmes dans la HashMap 'themes'
            	    for (Theme theme : themes.values()) {
            	        // Récupérer la HashMap des quizzes associés au thème
            	        HashMap<String, Quiz> quizzes = theme.getQuizzes();

            	        // Parcourir tous les quizzes de ce thème
            	        for (Quiz quiz : quizzes.values()) {
            	            if (quiz.getCode().equals(codeQ)) {
            	                // Si le code du quiz correspond, on l'affiche
            	                quiz.afficherQuiz();
            	                quizTrouve = true; // Le quiz a été trouvé
            	                break; // Sortir de la boucle des quizzes une fois trouvé
            	            }
            	        }

            	        if (quizTrouve) {
            	            break; // Sortir de la boucle des thèmes une fois le quiz trouvé
            	        }
            	    }

            	    // Si aucun quiz n'a été trouvé avec le code donné
            	    if (!quizTrouve) {
            	        System.out.println("Aucun quiz trouvé avec ce code : " + codeQ);
            	    }
            	    
            } else if (choix == 3) {
            	System.out.println("Quel Quiz voulez-vous supprimer ?");
                String codeQ = scanner.nextLine(); // Code du quiz à supprimer

                boolean quizTrouve = false; // Variable pour savoir si le quiz a été trouvé

                // Parcourir tous les thèmes dans la HashMap 'themes'
                for (Theme theme : themes.values()) {
                    // Récupérer la HashMap des quizzes associés au thème
                    HashMap<String, Quiz> quizzes = theme.getQuizzes();

                    // Vérifier si un quiz avec ce code existe et le supprimer
                    if (quizzes.containsKey(codeQ)) {
                        quizzes.remove(codeQ); // Supprimer le quiz correspondant au code
                        System.out.println("Le quiz avec le code " + codeQ + " a été supprimé.");
                        quizTrouve = true; // Le quiz a été trouvé et supprimé
                        break; // Sortir de la boucle des thèmes une fois le quiz supprimé
                    }
                }

                // Si aucun quiz n'a été trouvé avec le code donné
                if (!quizTrouve) {
                    System.out.println("Aucun quiz trouvé avec ce code : " + codeQ);
                }
                
                
                
            }
            else if (choix == 4) { // Choix pour modifier un quiz
                System.out.println("Quel Quiz voulez-vous modifier ?");
                String codeQ = scanner.nextLine(); // Code du quiz à modifier

                boolean quizTrouve = false; // Variable pour savoir si le quiz a été trouvé

                // Parcourir tous les thèmes dans la HashMap 'themes'
                for (Theme theme : themes.values()) {
                    // Récupérer la HashMap des quizzes associés au thème
                    HashMap<String, Quiz> quizzes = theme.getQuizzes();

                    // Vérifier si un quiz avec ce code existe
                    if (quizzes.containsKey(codeQ)) {
                        quizTrouve = true; // Le quiz a été trouvé
                        Quiz quizAModifier = quizzes.get(codeQ); // Récupérer le quiz à modifier
                        
                        // Afficher les informations actuelles du quiz
                        System.out.println("Quiz trouvé :");
                        quizAModifier.afficherQuiz();

                        // Modifier les informations du quiz
                        System.out.println("Que voulez-vous modifier ? (1) Thème, (2) Auteur, (3) Groupe");
                        int choixModif = scanner.nextInt();
                        scanner.nextLine(); // Consommer la ligne restante

                        switch (choixModif) {
                            case 1:
                                // Modifier le thème du quiz
                                System.out.println("Entrez le nouveau thème : ");
                                String nouveauTheme = scanner.nextLine();
                                quizAModifier.setTheme(nouveauTheme);
                                System.out.println("Le thème a été modifié.");
                                break;
                            case 2:
                                // Modifier l'auteur du quiz
                                System.out.println("Entrez le nouveau nom de l'auteur : ");
                                String nouvelAuteur = scanner.nextLine();
                                quizAModifier.setAuteur(nouvelAuteur);
                                System.out.println("L'auteur a été modifié.");
                                break;
                            case 3:
                                // Modifier le groupe du quiz
                                System.out.println("Entrez le nouveau groupe concerné : ");
                                String nouveauGroupe = scanner.nextLine();
                                quizAModifier.setGroupe(nouveauGroupe);
                                System.out.println("Le groupe a été modifié.");
                                break;
                            default:
                                System.out.println("Choix invalide.");
                                break;
                        }

                        // Après modification, afficher les nouvelles informations du quiz
                        System.out.println("Quiz modifié :");
                        quizAModifier.afficherQuiz();
                        break; // Sortir de la boucle une fois le quiz modifié
                    }
                }

                // Si aucun quiz n'a été trouvé avec le code donné
                if (!quizTrouve) {
                    System.out.println("Aucun quiz trouvé avec ce code : " + codeQ);
                }
            }else if (choix == 5) {
                // Demander à l'utilisateur le thème et le code du quiz
                System.out.print("Entrez le thème du quiz: ");
                String themeNom = scanner.nextLine();  // Variable pour le nom du thème

                System.out.print("Entrez le code du quiz: ");
                String code = scanner.nextLine();  // Variable pour le code du quiz

                // Variable pour vérifier si le quiz est trouvé
                boolean quizTrouve = false;

                // Parcourir tous les thèmes dans le HashMap
                for (HashMap.Entry<String, Theme> entry : themes.entrySet()) {
                    Theme theme = entry.getValue();  // Récupérer l'objet Theme

                    if (theme.getNom().equalsIgnoreCase(themeNom)) {
                        // Si le thème est trouvé, chercher le quiz par code
                        Quiz quiz = theme.getQuizzes().get(code);
                        if (quiz != null) {
                            quizTrouve = true;
                            System.out.println("Liste des étudiants ayant passé le quiz avec le thème '" + themeNom + "' et le code '" + code + "':");

                            // Récupérer la feuille de scores associée à ce quiz
                            FeuilleDeScores feuille = quiz.getFeuille();
                            List<Etudiant> etudiantsVis = feuille.getEtudiants();
                            List<Integer> scoresVis = feuille.getScores();

                            // Afficher la liste des étudiants et leurs scores
                            for (int i = 0; i < etudiantsVis.size(); i++) {
                                Etudiant etudiant = etudiantsVis.get(i);
                                int score = scoresVis.get(i);
                                System.out.println("Nom : " + etudiant.getNom() + ", Prénom : " + etudiant.getPrenom() + ", Score : " + score);
                            }
                            break;  // Arrêter la boucle dès qu'on trouve le quiz
                        }
                    }
                }

                // Si aucun quiz n'a été trouvé, afficher un message
                if (!quizTrouve) {
                    System.out.println("Aucun quiz trouvé avec le thème '" + themeNom + "' et le code '" + code + "'.");
                }
            }else if (choix == 6) {
                // Demander à l'utilisateur le thème et le code du quiz
                System.out.print("Entrez le thème du quiz : ");
                String themeNom = scanner.nextLine();

                System.out.print("Entrez le code du quiz : ");
                String code = scanner.nextLine();

                // Variable pour vérifier si le quiz est trouvé
                boolean quizTrouve = false;

                // Parcourir tous les thèmes dans le HashMap
                for (HashMap.Entry<String, Theme> entry : themes.entrySet()) {
                    Theme theme = entry.getValue();

                    if (theme.getNom().equalsIgnoreCase(themeNom)) {
                        // Si le thème est trouvé, chercher le quiz par code
                        Quiz quiz = theme.getQuizzes().get(code);
                        if (quiz != null) {
                            quizTrouve = true;
                            System.out.println("Analyse des réponses pour le quiz avec le code '" + code + "' :");

                            // Récupérer la feuille de scores associée au quiz
                            FeuilleDeScores feuille = quiz.getFeuille();
                            List<Etudiant> etudiantsTx = feuille.getEtudiants();
                            List<Integer> scoresTx = feuille.getScores();

                            // Calculer le total des étudiants ayant répondu au quiz (score != -1)
                            int totalRepondants = 0;
                            for (int score : scoresTx) {
                                if (score != -1) {
                                    totalRepondants++;
                                }
                            }

                            // Vérifier qu'il y a au moins un étudiant ayant répondu
                            if (totalRepondants == 0) {
                                System.out.println("Aucun étudiant n'a répondu à ce quiz.");
                                break;
                            }

                            // Parcourir les QCMs dans le HashMap
                            HashMap<Integer, QCM> qcms = quiz.getQCMs();
                            for (HashMap.Entry<Integer, QCM> qcmEntry : qcms.entrySet()) {
                                QCM qcm = qcmEntry.getValue();
                                int reponsesJustes = (int)qcm.getTaux(); // Nombre de réponses justes (attribut taux du QCM)

                                // Calculer les taux
                                double tauxJustes = (reponsesJustes * 100.0) / totalRepondants;
                                double tauxFausses = 100.0 - tauxJustes;

                                // Afficher les résultats pour la question
                                System.out.println("Question #" + qcm.getNumero() + " : " + qcm.getQuestion());
                                System.out.printf("Taux de réponses justes : %.2f%%\n", tauxJustes);
                                System.out.printf("Taux de réponses fausses : %.2f%%\n", tauxFausses);
                            }
                            break; // Arrêter la recherche une fois le quiz trouvé
                        }
                    }
                }

                // Si aucun quiz n'a été trouvé
                if (!quizTrouve) {
                    System.out.println("Aucun quiz trouvé avec le thème '" + themeNom + "' et le code '" + code + "'.");
                }
            }

            else if (choix == 7) {
                System.out.println("Retour au menu principal...");
            } else {
                System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }
    }
    public static void menuEtudiant(Scanner scanner,HashMap<String, Theme> themes, List<Etudiant> etudiants) {
    	int choix = 0;
        while (choix != 5) 
        {
        	System.out.println("\n=== Menu Etudiant ===");
            System.out.println("1.Consuler la liste des Quiz disponibles");
            System.out.println("2.consulter les Scores par Quiz passé");
            System.out.println("3.Répondre à un Quiz d'un Thème");
            System.out.println("4.Consulter une correction d'un Quiz");
            System.out.println("5. Retourner au menu principal");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la ligne restante
            
            if (choix == 1){ // Consultation des quiz disponibles
                System.out.println("Entrez votre groupe :");
                String groupeEtudiant = scanner.nextLine(); // Groupe de l'étudiant

                System.out.println("Entrez votre nom :");
                String nomEtudiant = scanner.nextLine(); // Nom de l'étudiant

                System.out.println("Entrez votre prénom :");
                String prenomEtudiant = scanner.nextLine(); // Prénom de l'étudiant

                String nomCompletEtudiant = nomEtudiant + " " + prenomEtudiant; // Construction du nom complet

                boolean quizTrouve = false; // Indicateur si un quiz a été trouvé

                // Parcourir tous les thèmes dans la HashMap 'themes'
                for (Theme theme : themes.values()) {
                    // Récupérer la HashMap des quizzes associés au thème
                    HashMap<String, Quiz> quizzes = theme.getQuizzes();

                    // Parcourir tous les quizzes de ce thème
                    for (Quiz quiz : quizzes.values()) {
                        if (quiz.getGroupe().equalsIgnoreCase(groupeEtudiant)) { // Vérification du groupe
                            // Vérifier si l'étudiant a passé le quiz
                            FeuilleDeScores feuille = quiz.getFeuille();
                            ArrayList<Etudiant> etudiantsCons = feuille.getEtudiants();
                            ArrayList<Integer> scoresCons = feuille.getScores();

                            // Parcourir les étudiants pour trouver celui qui correspond au nom complet
                            for (int i = 0; i < etudiantsCons.size(); i++) {
                                String nomComplet = etudiantsCons.get(i).getNom() + " " + etudiantsCons.get(i).getPrenom();
                                if (nomComplet.equalsIgnoreCase(nomCompletEtudiant)) {
                                    System.out.println("Les quiz disponibles pour votre groupe :");
                                    System.out.println("Quiz  : " + quiz.getCode());
                                    System.out.println("Thème : " + quiz.getTheme());
                                    System.out.println("Auteur : " + quiz.getAuteur());

                                    if (scoresCons.get(i) == -1) {
                                        System.out.println("Score : (Non remis)");
                                    } else {
                                        System.out.println("Score : " + scoresCons.get(i));
                                    }

                                    quizTrouve = true;
                                    break; // L'étudiant a été trouvé, on arrête de chercher
                                }
                            }
                        }
                    }
                }

                if (!quizTrouve) {
                    System.out.println("Aucun quiz trouvé pour votre groupe.");
                }
            }
            
            
            else if (choix == 4) {
                System.out.println("De quel Quiz voulez-vous consulter la correction ?");
                String codeQ = scanner.nextLine(); // Code du quiz à rechercher

                System.out.println("Veuillez entrer votre nom :");
                String nom = scanner.nextLine();

                System.out.println("Veuillez entrer votre prénom :");
                String prenom = scanner.nextLine();

                boolean quizTrouve = false; // Variable pour savoir si le quiz a été trouvé

                // Parcourir tous les thèmes dans la HashMap 'themes'
                for (Theme theme : themes.values()) {
                    HashMap<String, Quiz> quizzes = theme.getQuizzes();

                    // Parcourir tous les quizzes de ce thème
                    for (Quiz quiz : quizzes.values()) {
                        if (quiz.getCode().equals(codeQ)) {
                            quizTrouve = true;

                            // Obtenir la feuille des scores associée au quiz
                            FeuilleDeScores feuille = quiz.getFeuille();

                            // Vérifier si l'étudiant est dans la feuille et a un score différent de -1
                            ArrayList<Etudiant> etudiantsTest = feuille.getEtudiants();
                            ArrayList<Integer> scoresTest = feuille.getScores();

                            boolean etudiantTrouve = false;

                            for (int i = 0; i < etudiantsTest.size(); i++) {
                                Etudiant etudiant = etudiantsTest.get(i);
                                if ((etudiant.getNom() + " " + etudiant.getPrenom()).equalsIgnoreCase(nom + " " + prenom)) {
                                    etudiantTrouve = true;
                                    if (scoresTest.get(i) > -1) {
                                        // Si l'étudiant a un score différent de -1, afficher le quiz
                                        quiz.afficherQuiz();
                                    } else {
                                        // Si l'étudiant a un score de -1
                                        System.out.println("Vous n'avez pas encore passé ce quiz.");
                                    }
                                    break;
                                }
                            }

                            if (!etudiantTrouve) {
                                System.out.println("Étudiant non trouvé dans la feuille des scores.");
                            }

                            break; // Sortir de la boucle des quizzes une fois le quiz trouvé
                        }
                    }

                    if (quizTrouve) {
                        break; // Sortir de la boucle des thèmes une fois le quiz trouvé
                    }
                }

                // Si aucun quiz n'a été trouvé avec le code donné
                if (!quizTrouve) {
                    System.out.println("Aucun quiz trouvé avec ce code : " + codeQ);
                }
            }else if ( choix==2) 
            {
            	System.out.println("Entrez votre groupe :");
                String groupeEtudiant = scanner.nextLine(); // Groupe de l'étudiant

                System.out.println("Entrez votre nom :");
                String nomEtudiant = scanner.nextLine(); // Nom de l'étudiant

                System.out.println("Entrez votre prénom :");
                String prenomEtudiant = scanner.nextLine(); // Prénom de l'étudiant

                String nomCompletEtudiant = nomEtudiant + " " + prenomEtudiant; // Construction du nom complet

                boolean quizTrouve = false; // Indicateur si un quiz a été trouvé

                // Parcourir tous les thèmes dans la HashMap 'themes'
                for (Theme theme : themes.values()) {
                    // Récupérer la HashMap des quizzes associés au thème
                    HashMap<String, Quiz> quizzes = theme.getQuizzes();

                    // Parcourir tous les quizzes de ce thème
                    for (Quiz quiz : quizzes.values()) {
                        if (quiz.getGroupe().equalsIgnoreCase(groupeEtudiant)) { // Vérification du groupe
                            // Vérifier si l'étudiant figure dans la feuille du quiz
                            FeuilleDeScores feuille = quiz.getFeuille();
                            ArrayList<Etudiant> etudiantsSc = feuille.getEtudiants();
                            ArrayList<Integer> scoresSc = feuille.getScores();

                            boolean etudiantDansFeuille = false;

                            for (int i = 0; i < etudiantsSc.size(); i++) {
                                String nomComplet = etudiantsSc.get(i).getNom() + " " + etudiantsSc.get(i).getPrenom();
                                if (nomComplet.equalsIgnoreCase(nomCompletEtudiant)&& scoresSc.get(i)!=-1) {
                                    etudiantDansFeuille = true;
                                    System.out.println("Quiz trouvé : " + quiz.getCode());
                                    System.out.println("Thème : " + quiz.getTheme());
                                    System.out.println("Auteur : " + quiz.getAuteur());
                                    System.out.println("Score : " + scoresSc.get(i));
                                    quizTrouve = true;
                                    break; // Pas besoin de continuer si l'étudiant est trouvé
                                }else 
                                	etudiantDansFeuille = true;
                                    quizTrouve = true;
                                    System.out.println("-Quiz "+quiz.getCode()+" :pas encore passé");
       
                                break;
                            }

                            if (!etudiantDansFeuille) {
                                System.out.println("Vous ne figurez pas dans la feuille pour le quiz : " + quiz.getCode());
                            }
                        }
                    }
                }

                if (!quizTrouve) {
                    System.out.println("Aucun quiz trouvé pour votre groupe ou vous ne figurez pas dans les feuilles.");
                }
            }else  if (choix == 3) {
                System.out.println("Quel thème voulez-vous passer ?");
                System.out.println("Thèmes disponibles :");

                // Afficher les thèmes disponibles
                for (String themeName : themes.keySet()) {
                    System.out.println("- " + themeName);
                }

                String themeChoisi = scanner.nextLine().trim();
                
                if (themes.containsKey(themeChoisi)) {
                    System.out.println("Entrez votre nom :");
                    String nom = scanner.nextLine().trim();

                    System.out.println("Entrez votre prénom :");
                    String prenom = scanner.nextLine().trim();

                    Etudiant etudiant = new Etudiant(nom, prenom);
                    Theme theme = themes.get(themeChoisi);

                    // Afficher les quiz disponibles où l'étudiant n'a pas encore de score
                    System.out.println("Voici les quiz disponibles dans ce thème :");
                    boolean quizDisponible = false;

                    for (Quiz quiz : theme.getQuizzes().values()) {
                        if (quiz.getFeuille().getScore(etudiant) == -1) { // Vérifier si l'étudiant n'a pas encore passé ce quiz
                            quizDisponible = true;
                            System.out.println("Code du quiz : " + quiz.getCode());
                        }
                    }

                    if (quizDisponible) {
                        System.out.println("Entrez le code du quiz que vous souhaitez passer :");
                        String codeQuiz = scanner.nextLine().trim();

                        if (theme.getQuizzes().containsKey(codeQuiz)) {
                            Quiz quizChoisi = theme.getQuizzes().get(codeQuiz);
                            int scoreQuiz = 0;

                            // Parcourir les QCMs et poser les questions
                            for (QCM qcm : quizChoisi.getQCMs().values()) { // Parcourt les valeurs du HashMap
                                System.out.println("Question " + qcm.getNumero() + ": " + qcm.getQuestion());

                                for (Option option : qcm.getOptions()) {
                                    System.out.println("Option : " + option.getTexte());
                                    System.out.print("Votre réponse (true/false) : ");
                                    boolean reponse = scanner.nextBoolean();

                                    if (reponse == option.isValide()) {
                                        scoreQuiz++;
                                        qcm.setTaux(qcm.getTaux() + 1); // Augmenter le taux de succès de la question
                                    }
                                }
                            }

                            // Mise à jour du score via la chaîne imbriquée
                            themes.get(themeChoisi)
                                  .getQuizzes()
                                  .get(codeQuiz)
                                  .getFeuille()
                                  .setScore(nom, prenom, scoreQuiz);

                            // Confirmation du score
                            System.out.println("Votre score final est : " + scoreQuiz);
                            System.out.println("Score enregistré avec succès !");
                        } else {
                            System.out.println("Code de quiz invalide.");
                        }
                    } else {
                        System.out.println("Aucun quiz disponible à passer pour ce thème.");
                    }
                } else {
                    System.out.println("Le thème choisi n'existe pas.");
                }
            }

            
                }}}
                


