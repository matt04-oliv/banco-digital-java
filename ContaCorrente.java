public class ContaCorrente extends Conta{

    private static final double LIMITE_CHEQUE_ESPECIAL = 500;

    public ContaCorrente(Cliente cliente){
        super(cliente);
    }

    private double getSaldoDisponivel(double saldo){
        return getSaldo();
    }


@Override
public void imprimirExtrato(){
    System.out.println("=== EXTRATO CONTA CORRENTE ===");
    imprimirInfosComuns();
    System.out.println(LIMITE_CHEQUE_ESPECIAL);
    getSaldoDisponivel();
}

}