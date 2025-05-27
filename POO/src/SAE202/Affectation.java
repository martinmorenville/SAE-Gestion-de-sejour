package SAE202;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;



/**
 * Classe d’affectation d’adolescents à une plateforme.
 * @version 1.0
 * @since 2025
 */
public class Affectation {
    //info pour l'import du fichier CSV
    static int nbAdo = 0;
    static char separator = '/';
    static String chemin = "../res/donnees.csv";

    //tableaux d'ado pour les affectation
    public String[][] plateforme_Affectation;
    
    public Affectation() {
        Affectation.nbAdo = this.calculNombreAdo();
        this.plateforme_Affectation = Affectation.importer();
    }

    public int calculNombreAdo() {
        int compteur = 0;
        try(BufferedReader br = new BufferedReader(new FileReader(new File(chemin)))) {
            br.readLine();
            while(br.ready()) {
                compteur++;
                br.readLine();
            }
        } catch(IOException e) {
            System.err.println("IO failure");
            e.printStackTrace();
        }
        return compteur;
    }

    public static String[][] importer() {
        try(BufferedReader br = new BufferedReader(new FileReader(new File(chemin)))) {
            String[][] tab = new String[Affectation.nbAdo][12];
            String line;
            br.readLine(); 
            int k = 0;
            while(br.ready()) { 
                line = br.readLine();
                System.out.println(line);
                int j = 0;
                tab[k][j] = "";
                for(int i=0; i<line.length(); i++) {
                    if(line.charAt(i) != Affectation.separator) {
                        tab[k][j] = "" + tab[k][j] + line.charAt(i);
                    } else {
                        j++;
                        tab[k][j] = "";
                    }
                }
                k++;
            }
            for(String s : tab[0]) {
                System.out.println(s);
            }
            return tab;
        } catch(IOException e) {
            System.err.println("IO failure");
            e.printStackTrace();
        }
        return null;
    }

    public void exporter() {
        File f = new File("../res/donnees.csv");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            bw.write("FORENAME/NAME/COUNTRY/BIRTH_DATE/GUEST_ANIMAL_ALLERGY/HOST_HAS_ANIMAL/GUEST_FOOD_CONSTRAINT/HOST_FOOD/HOBBIES/GENDER/PAIR_GENDER/HISTORY\n");
            String chaine;
            for(int i=0; i<this.plateforme_Affectation.length; i++) {
                chaine = this.plateforme_Affectation[i][0];
                for(int j=1; j<this.plateforme_Affectation[i].length; j++) {
                    chaine += '/' + this.plateforme_Affectation[i][j];
                }
                bw.write(chaine + "\n");
            }
            f.createNewFile();
        } catch (IOException e) {
            System.err.println("IO failure");
            e.printStackTrace();
        }
    }
}