public class CartaoCredito extends Pagamento {

    int parcelas = 1;

    CartaoCredito(double valor, int parcelas) {
        super(valor);
        this.parcelas = parcelas;
    }

    @Override
    void processar() {
        System.out.printf("R$%.2f em %dx parcelas \n", valor, this.parcelas);
    }
}
