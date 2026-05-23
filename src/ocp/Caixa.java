package ocp;

public class Caixa {
    public void realizarPagamento(Pagamento pagamento, double valor){
        pagamento.pagar(valor);
    }
}