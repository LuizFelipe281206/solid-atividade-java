package srp;

public class pedidoService {
    public Pedido criarPedido(int id, String cliente, double valor){
        return new Pedido(id, cliente, valor);
    }
}
