package Lobby.domain;

public class IdLobby {
    private String id;
    private static int nextIntId = 0;

    public IdLobby() {
        this.id = "l-" + nextIntId++;
    }

    public IdLobby(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }
}
