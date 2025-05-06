package SAE202;

import java.time.LocalDate;
import java.util.Map;

public class Adolescent {
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String genre;
    private String pays;
    private Map<Critere, String> critere;

    public Adolescent(String nom, String prenom, LocalDate dateNaissance, String genre, String pays, Map<Critere, String> critere) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.genre = genre;
        this.pays = pays;
        this.critere = critere;
    }

    public long getAge() {
        return this.dateNaissance.until(LocalDate.now()).toTotalMonths();
    }
    public Map<Critere, String> getCritere() {
        return this.critere;
    }

    public boolean estCompatibleAvec(Adolescent a) {
        return this.calculAffinite(a)<=5;
    }

    public int calculAffinite(Adolescent a) {
        int scoreAffinite=0;
        if(this.getAge()-a.getAge() > 18 || this.getAge()-a.getAge() < -18) {
            scoreAffinite++;
        }
        if(this.critere.get("GUEST_ANIMAL_ALLERGY").equals("true")) {
            if(a.critere.get("HOST_HAS_ANIMAL").equals("true")) {
                scoreAffinite += 100;
            }
        }
        if(this.critere.get("Guest_FOOD")!=null && a.critere.get("HOST_FOOD")!=null) {
            if(!this.critere.get("GUEST_FOOD").equals(a.critere.get("HOST_FOOD"))) {
                scoreAffinite += 100;
            }
        }
        if(!this.critere.get("HOBBIES").equals(a.critere.get("HOBBIES"))) {
            scoreAffinite += 2;
        }
        if(!this.critere.get("PAIR_GENDER").equals(a.critere.get("GENDER"))) {
            scoreAffinite += 2;
        }
        if(this.critere.get("GENDER").equals(a.critere.get("PAIR_GENDER"))) {
            scoreAffinite += 2;
        }
        return scoreAffinite;
    }
}