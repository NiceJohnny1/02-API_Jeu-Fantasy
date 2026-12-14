package Lobby.api;

public enum CodesErreursApi {
    UNPROCESSABLE_CONTENT(422),
    ALREADY_IN_LOBBY(409);

    private final int numero;

    CodesErreursApi(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return this.numero;
    }
}
