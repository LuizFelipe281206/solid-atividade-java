package dip;

public class WhatsAppNotificacao implements CanalNotificacao{
    @Override
    public void enviar(String mensagem){
        System.out.println("WhatsApp enviado: " + mensagem);
    }
}