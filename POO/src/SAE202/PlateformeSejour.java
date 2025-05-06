package SAE202;

import java.util.ArrayList;

public class PlateformeSejour {
    private ArrayList<Adolescent> adolescents;

    public PlateformeSejour(ArrayList<Adolescent> adolescents) {
        this.adolescents = adolescents;
    }

    public boolean addAdolescent(Adolescent a) {
        return this.adolescents.add(a);
    }
    public boolean addAdolescent(ArrayList<Adolescent> adolescents) {
        return this.adolescents.addAll(adolescents);
    }

    public boolean removeAdolescent(Adolescent a) {
        return this.adolescents.remove(a);
    }
    public Adolescent removeAdolescent(int i) {
        return this.adolescents.remove(i);
    }
    public boolean removeAdolescent(ArrayList<Adolescent> adolescents) {
        return this.adolescents.removeAll(adolescents);
    }
}
