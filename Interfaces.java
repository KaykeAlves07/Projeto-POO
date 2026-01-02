/**
 * Arquivo para guardar as interfaces
*/

interface Jogo {
    void play();
    void iniciar();
    void rodada();
    void finalizar();
    Player getPlayer();
    boolean verificaSaldo(Player player);
}

interface Transferencias{
    void receber(double valor);
    void pagar(double valor);
}