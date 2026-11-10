package player.domain.exception;

import player.domain.MotDePasse;

public class MotDePasseException extends RuntimeException{
    private MotDePasseException(String message){
        super(message);
    }

    public MotDePasseException(){
        super("Votre mot de passe ne suit pas les règles de création");
    }

    public static MotDePasseException InvalidCaracterLength(){
        return new MotDePasseException( "422 - Longueur est trop court");
    }
}
