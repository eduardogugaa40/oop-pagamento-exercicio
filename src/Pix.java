public class Pix extends Pagamento{


    Pix(double valor) {
        super(valor);
    }

    @Override
    void processar() {
        System.out.printf("R$%.2f\n", this.valor);
    }
}
