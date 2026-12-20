public class ValorInvalidoException extends RuntimeException {
    public ValorInvalidoException(double valor){
        super("Valor inválido: " + valor + " (deve ser maior que zero)");
    }
}
