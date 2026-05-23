package dip;

public class SmsNotificacao implements CanalNotificacao{
    @Override
    public void enviar(String mensagem){
        System.out.println("SMS enviado: " + mensagem);
    }
}