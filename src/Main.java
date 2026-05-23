import srp.*;
import ocp.*;
import lsp.*;
import isp.*;
import dip.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("SRP:\n");
        pedidoService service = new pedidoService();
        Pedido pedido = service.criarPedido(1, "Luiz", 59.90);

        pedidoRepository repository = new pedidoRepository();
        repository.salvar(pedido);

        pedidoView view = new pedidoView();
        view.exibir(pedido);

        System.out.println("\nOCP:\n");

        Caixa caixa = new Caixa();
        caixa.realizarPagamento(new PagamentoPix(),50);
        caixa.realizarPagamento(new PagamentoCartao(), 80);
        caixa.realizarPagamento(new PagamentoDinheiro(), 20);

        System.out.println("\nLSP\n");
        Produto pizza = new Pizza("Pizza Calabresa", 45);
        Produto hamburguer = new Hamburguer("X-Burguer", 30);
        Produto bebida = new Bebida("Refrigerante", 8);

        pizza.exibirProduto();
        hamburguer.exibirProduto();
        bebida.exibirProduto();

        System.out.println("\nISP:\n");
        SistemaPedido sistemaPedido = new SistemaPedido();
        sistemaPedido.gerenciarPedido();

        SistemaEntrega sistemaEntrega = new SistemaEntrega();
        sistemaEntrega.gerenciarEntrega();

        SistemaRelatorio sistemaRelatorio = new SistemaRelatorio();
        sistemaRelatorio.gerarRelatorio();

        SistemaNotificacao sistemaNotificacao = new SistemaNotificacao();
        sistemaNotificacao.enviarNotificacao();

        System.out.println("\nDIP\n");
        ServicoNotificacao email = new ServicoNotificacao(new EmailNotificacao());
        email.notificar("Pedido saiu para entrega.");

        ServicoNotificacao sms = new ServicoNotificacao(new SmsNotificacao());
        sms.notificar("Seu pedido chegou. ");

        ServicoNotificacao whatsapp = new ServicoNotificacao(new WhatsAppNotificacao());
        whatsapp.notificar("Pagamento aprovado. ");
    }
}
