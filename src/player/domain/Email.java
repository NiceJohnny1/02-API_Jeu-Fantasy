package player.domain;

import player.domain.exception.EmailException;

import java.util.Objects;
import java.util.regex.Pattern;

public class Email {
    private static final Pattern PATTERN_EMAIL = Pattern.compile("^(?i)[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$");
    String value;

    public Email(String email){
        if(!PATTERN_EMAIL.matcher(email).matches()){
            throw new EmailException("L'adresse couriel n'est pas valide");
        }

        value = email.toLowerCase();
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Email email)) return false;
        return Objects.equals(this.value, email.value);
    }

    @Override
    public int hashCode(){
        return Objects.hash(value);
    }
}
