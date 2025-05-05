package SAE202;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public enum Critere {
    BIRTH_DATE('d'),
    GUEST_ANIMAL_ALLERGY('b'),
    HOST_HAS_ANIMAL('b'),
    GUEST_FOOD_CONSTRAINT('t'),
    HOST_FOOD('t'),
    HOBBIES('t'),
    GENDER('t'),
    PAIR_GENDER('t'),
    HISTORY('t');

    private char type;

    private Critere(char type) {
        this.type = type;
    }

    private char getType() {
        return this.type;
    }
}