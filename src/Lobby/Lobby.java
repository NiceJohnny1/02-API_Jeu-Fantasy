package Lobby;

public class Lobby {
    private IdLobby id;
    private String etat;

    public Lobby() {
        this.id = new IdLobby();
        this.etat = EtatsLobby.OPEN.name();
    }

    public Lobby(String id, String etat) {
        this.id = new IdLobby(id);
        this.etat = etat;
    }
}
