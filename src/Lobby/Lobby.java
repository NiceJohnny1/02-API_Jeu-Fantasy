package Lobby;

public class Lobby {
    private IdLobby id;
    private EtatsLobby etat;
    private String idJoueurHote;

    public Lobby(IdLobby id, EtatsLobby etat, String idJoueurHote) {
        this.id = id;
        this.etat = etat;
        this.idJoueurHote = idJoueurHote;
    }
}
