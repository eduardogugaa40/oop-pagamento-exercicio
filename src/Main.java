public class Main {
    public static void main(String[] args) {

        CartaoCredito cartao = new CartaoCredito(120.99, 3);
        Pix pix = new Pix(120.99);
        Boleto boleto = new Boleto(120.99);

        cartao.processar();
        pix.processar();
        boleto.processar();

    }
}