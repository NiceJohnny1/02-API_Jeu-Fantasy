package player.domain;

import player.domain.exception.PseudonymeException;

import java.util.Objects;
import java.util.regex.Pattern;

public class Pseudonyme {
    private static final Pattern PATTERN_PSEUDO = Pattern.compile("^[A-Za-z0-9_]{3,20}$");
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pseudonyme other)) return false;
        return Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
