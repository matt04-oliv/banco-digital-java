public class ContaNaoEncontradaException extends RuntimeException {
    public ContaNaoEncontradaException(int numeroDaConta){
        super("Conta " + numeroDaConta + " não encontrada no sistema bancário!");
    }
}
