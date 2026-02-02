public class Boleto extends Pagamento{

    double taxa = 2.5;

    Boleto(double valor) {
        super(valor);
    }

    @Override
    void processar() {
        double valorfinal = (valor / 100) * taxa + valor;
        System.out.printf("R$%.2f com a taxa de 2,5: R$%.2f\n", valor, valorfinal);
    }
}
