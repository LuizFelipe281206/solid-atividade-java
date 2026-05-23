package dip;

public class ServicoNotificacao {
    private CanalNotificacao canal;
    public ServicoNotificacao(CanalNotificacao canal){
        this. canal = canal;
    }
    public void notificar(String mensagem){
        canal.enviar(mensagem);
    }
}