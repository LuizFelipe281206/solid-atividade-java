package dip;

public class EmailNotificacao implements CanalNotificacao{
    @Override
    public void enviar(String mensagem){
        System.out.println("Email enviado: " + mensagem);
    }
}