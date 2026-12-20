public class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(double saldo, double valor){
        super("Saldo insuficiente. Saldo Atual: " + saldo + ", valor solicitado: " + valor);
    }
}
