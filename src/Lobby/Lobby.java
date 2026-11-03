package Lobby;

public class Lobby {
    private IdLobby id;

    public Lobby() {
        this.id = new IdLobby();
    }

    public Lobby(String id) {
        this.id = new IdLobby(id);
    }
}
