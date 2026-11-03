package Lobby;

public class Lobby {
    private IdLobby id;
    private String etat;
    private String idJoueurHote;

    public Lobby(String idJoueurHote) {
        this.id = new IdLobby();
        this.etat = EtatsLobby.OPEN.name();
        this.idJoueurHote = idJoueurHote;
    }

    public Lobby(String id, String etat, String idJoueurHote) {
        this.id = new IdLobby(id);
        this.etat = etat;
        this.idJoueurHote = idJoueurHote;
    }
}
