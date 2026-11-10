package player.domain;

import player.domain.exception.PseudonymeException;

import java.util.regex.Pattern;

public class Pseudonyme {
    private static final Pattern PATTERN_PSEUDO = Pattern.compile("[A-Za-z0-9_][3,20]");
    String value;

    public Pseudonyme(String pseudo){
        if (!PATTERN_PSEUDO.matcher(pseudo).matches()){
            throw new PseudonymeException("Pseudonyme est invalide");
        }

        value = pseudo;
    }

    public String getValue(){
        return this.value;
    }
}
