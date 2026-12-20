public class CriarContaException extends RuntimeException {
    public CriarContaException(int tipoDaConta){
        super("Insira um tipo válido!");
    }

}
