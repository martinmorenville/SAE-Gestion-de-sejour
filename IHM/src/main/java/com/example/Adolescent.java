package com.example;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Map;
import java.util.ArrayList;

    /**
     * Représente un adolescent avec ses informations personnelles et critères de compatibilité.
     * Permet d'évaluer la compatibilité entre deux adolescents selon divers critères.
     * @version 1.0
     * @since 2025
     */
public class Adolescent implements Serializable {
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String genre;
    private String pays;
    private Map<Critere, String> critere;

    /**
     * Constructeur de la classe Adolescent.
     * @param nom Nom de l'adolescent
     * @param prenom Prénom de l'adolescent
     * @param dateNaissance Date de naissance
     * @param genre Genre
     * @param pays Pays d'origine
     * @param critere Map contenant les critères personnels
     */
    public Adolescent(String nom, String prenom, LocalDate dateNaissance, String genre, String pays, Map<Critere, String> critere) {
        boolean critereValide = true;
        try {
            controleCritere(critere);
        } catch(CritereInvalideException e) {
            System.out.println("CritereInvalideException " + e);
            critereValide = false;
        }
        if(critereValide == true) {
            this.nom = nom;
            this.prenom = prenom;
            this.dateNaissance = dateNaissance;
            this.genre = genre;
            this.pays = pays;
            this.critere = critere;
        }
    }

    //renvoie le Prenom.
    public String getPrenom() {
        return this.prenom;
    }

    //renvoie le Nom.
    public String getNom() {
        return this.prenom;
    }

    //renvoie le Pays.
    public String getPays() {
        return this.pays;
    }

    //Calcule l'âge en mois.
    public long getAge() {
        return this.dateNaissance.until(LocalDate.now()).toTotalMonths();
    }

    public LocalDate getDateNaissance() {
        return this.dateNaissance;
    }

    public String getGenre() {
        return this.genre;
    }

    /**
     * Retourne les critères de l’adolescent.
     * @return Map des critères
     */
    public Map<Critere, String> getCritere() {
        return this.critere;
    }

    /**
     * Vérifie la compatibilité avec un autre adolescent.
     * @param a l'autre adolescent
     * @return true si le score d’affinité est inférieur ou égal à 5
     * @see #calculAffinite(Adolescent)
     */
    public boolean estCompatibleAvec(Adolescent a) {
        int[] importanceCritere = new int[]{10, 100, 100, 10, 20, 20};
        return this.calculAffinite(a, importanceCritere)>0;
    }

    /**
     * Calcule un score d’affinité avec un autre adolescent selon les critères.
     * @param a l'autre adolescent
     * @param importanceCritere le tableau définissant le niveau d'importance du critère
     * @return score d'affinité, un int qui permet de savoir si il sont compatible
     */
    public int calculAffinite(Adolescent a, int[] importanceCritere) {
        int scoreAffinite = 100;

        // Vérification de la différence d'âge
        if (this.getAge() - a.getAge() > 18 || this.getAge() - a.getAge() < -18) {
            scoreAffinite -= importanceCritere[0];
        }

        // Gestion des allergies aux animaux
        if ("true".equals(this.critere.get("GUEST_ANIMAL_ALLERGY"))) {
            if ("true".equals(a.critere.get("HOST_HAS_ANIMAL"))) {
                scoreAffinite -= importanceCritere[1];
            }
        }

        // Comparaison des préférences alimentaires
        if (this.critere.get("GUEST_FOOD") != null && a.critere.get("HOST_FOOD") != null) {
            if (!this.critere.get("GUEST_FOOD").equals(a.critere.get("HOST_FOOD"))) {
                scoreAffinite -= importanceCritere[2];
            }
        }

        // Gestion des hobbies
        ArrayList<String> tabHobbies1 = new ArrayList<>();
        int debut = 0;
        String hobbiesThis = this.critere.get("HOBBIES");
        if (hobbiesThis != null) {
            for (int i = 0; i < hobbiesThis.length(); i++) {
                if (hobbiesThis.charAt(i) == ',') {
                    tabHobbies1.add(hobbiesThis.substring(debut, i).trim());
                    debut = i + 1;
                }
            }
            tabHobbies1.add(hobbiesThis.substring(debut).trim());
        }

        ArrayList<String> tabHobbies2 = new ArrayList<>();
        debut = 0;
        String hobbiesA = a.critere.get("HOBBIES");
        if (hobbiesA != null) {
            for (int i = 0; i < hobbiesA.length(); i++) {
                if (hobbiesA.charAt(i) == ',') {
                    tabHobbies2.add(hobbiesA.substring(debut, i).trim());
                    debut = i + 1;
                }
            }
            tabHobbies2.add(hobbiesA.substring(debut).trim());
        }

        int nbHobbiesCommun = 0;
        for (String h1 : tabHobbies1) {
            for (String h2 : tabHobbies2) {
                if (h1.equalsIgnoreCase(h2)) {
                    nbHobbiesCommun++;
                }
            }
        }

        // Gestion du score basé sur les hobbies en commun
        if (nbHobbiesCommun == 0) {
            if ("France".equals(this.pays)) {
                scoreAffinite -= 100;
            } else {
                scoreAffinite -= importanceCritere[3] * 2;
            }
        } else if (nbHobbiesCommun == 1) {
            scoreAffinite -= importanceCritere[3];
        }

        // Comparaison des genres
        if (!this.critere.getOrDefault("PAIR_GENDER", "").equals(a.critere.getOrDefault("GENDER", ""))) {
            scoreAffinite -= importanceCritere[4];
        }

        if (this.critere.getOrDefault("GENDER", "").equals(a.critere.getOrDefault("PAIR_GENDER", ""))) {
            scoreAffinite -= importanceCritere[5];
        }

        return scoreAffinite;
    }

    /**
     * Calcule un score d’affinité avec un autre adolescent selon les critères.
     * @param a l'autre adolescent
     * @return score d'affinité, un int qui permet de savoir si il sont compatible
     */
    public int calculAffinite(Adolescent a) {
        return this.calculAffinite(a, new int[]{10, 100, 100, 10, 20, 20});
    }

    /**
     * Vérifie la validité des critères fournis dans une carte de critères.
     * Les valeurs doivent correspondre à des choix pré-définis pour être valides.
     *
     * @param critereMap Une carte contenant les critères à valider.
     * @throws CritereInvalideException Si l'un des critères est invalide.
     */

    public static void controleCritere(Map<Critere, String> critereMap) throws CritereInvalideException {
        if(critereMap == null) {
            throw new CritereInvalideException("Critere invalide : critere null");
        } else {
            if (critereMap.get(Critere.GUEST_FOOD_CONSTRAINT) == null ||
                !critereMap.get(Critere.GUEST_FOOD_CONSTRAINT).equals("vegetarien") &&
                !critereMap.get(Critere.GUEST_FOOD_CONSTRAINT).equals("sans gluten") &&
                !critereMap.get(Critere.GUEST_FOOD_CONSTRAINT).equals("sans lactose") &&
                !critereMap.get(Critere.GUEST_FOOD_CONSTRAINT).equals("vegan") &&
                !critereMap.get(Critere.GUEST_FOOD_CONSTRAINT).equals("sans noix") &&
                !critereMap.get(Critere.GUEST_FOOD_CONSTRAINT).equals("")) {
                throw new CritereInvalideException("Critere Invalide : critere GUEST_FOOD_CONSTRAINT invalide");
            }
            if (critereMap.get(Critere.GENDER) == null ||
                !critereMap.get(Critere.GENDER).equals("femme") &&
                !critereMap.get(Critere.GENDER).equals("homme") &&
                !critereMap.get(Critere.GENDER).equals("autre")) {
                throw new CritereInvalideException("Critere invalide : critere GENDER invalide");
            }
            if (critereMap.get(Critere.GUEST_ANIMAL_ALLERGY) == null ||
                !critereMap.get(Critere.GUEST_ANIMAL_ALLERGY).equals("oui") &&
                !critereMap.get(Critere.GUEST_ANIMAL_ALLERGY).equals("non")) {
                throw new CritereInvalideException("Critere invalide : critere GUEST_ANIMAL_ALLERGY invalide");
            }
            if (critereMap.get(Critere.HOST_HAS_ANIMAL) == null ||
                !critereMap.get(Critere.HOST_HAS_ANIMAL).equals("oui") &&
                !critereMap.get(Critere.HOST_HAS_ANIMAL).equals("non")) {
                throw new CritereInvalideException("Critere invalide : critere HOST_HAS_ANIMAL invalide");
            }
            if (critereMap.get(Critere.HOST_FOOD) == null ||
                !critereMap.get(Critere.HOST_FOOD).equals("vegetarien") &&
                !critereMap.get(Critere.HOST_FOOD).equals("sans gluten") &&
                !critereMap.get(Critere.HOST_FOOD).equals("sans lactose") &&
                !critereMap.get(Critere.HOST_FOOD).equals("vegan") &&
                !critereMap.get(Critere.HOST_FOOD).equals("sans noix") &&
                !critereMap.get(Critere.HOST_FOOD).equals("")) {
                throw new CritereInvalideException("Critere Invalide : critere HOST_FOOD invalide");
            }
            if (critereMap.get(Critere.PAIR_GENDER) == null ||
                !critereMap.get(Critere.PAIR_GENDER).equals("femme") &&
                !critereMap.get(Critere.PAIR_GENDER).equals("homme") &&
                !critereMap.get(Critere.PAIR_GENDER).equals("other") &&
                !critereMap.get(Critere.PAIR_GENDER).equals("")) {
                throw new CritereInvalideException("Critere invalide : critere PAIR_GENDER invalide");
            }
            if (critereMap.get(Critere.HISTORY) == null ||
                !critereMap.get(Critere.HISTORY).equals("same") &&
                !critereMap.get(Critere.HISTORY).equals("other") &&
                !critereMap.get(Critere.HISTORY).equals("")) {
                throw new CritereInvalideException("Critere invalide : critere HISTORY invalide");
            }
        }
    }
    /**
     * Sérialise l'objet courant dans un fichier.
     * Le fichier est nommé d'après le prénom et le nom de l'adolescent.
     */
    public void serialisation() {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("../res/Object/"+this.prenom+" "+this.nom+".java")))) {
            oos.writeObject(this);
        } catch(Exception e) {e.printStackTrace();}
    }

    /**
     * Désérialise un objet Adolescent depuis un fichier.
     *
     * @param prenom Le prénom de l'adolescent.
     * @param nom Le nom de l'adolescent.
     * @return L'objet Adolescent désérialisé, ou null en cas d'erreur.
     */
    public static Adolescent deserialisation(String prenom, String nom) {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("../res/Object/"+prenom+" "+nom+".java")))) {
            Adolescent tmp = (Adolescent)ois.readObject();
            return tmp;
        } catch(Exception e) {e.printStackTrace();}
        return null;
    }
}