public class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(double saldo, double valor){
        super("Saldo insuficiente. Saldo Disponível: " + saldo + ", valor solicitado: " + valor);
    }
}
