package Lobby.api;

public enum CodesErreursApi {
    UNPROCESSABLE_CONTENT(422),
    ALREADY_IN_LOBBY(409),
    LOBBY_NOT_FOUND(404),
    LOBBY_FULL(409),
    ALREADY_MEMBER(409),
    GAME_ALREADY_STARTED(409);

    private final int numero;

    CodesErreursApi(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return this.numero;
    }
}
