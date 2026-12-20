public class ContaCorrente extends Conta{

    private static final double LIMITE_CHEQUE_ESPECIAL = 500;

    public ContaCorrente(Cliente cliente){
        super(cliente);
    }

@Override
protected  double getSaldoDisponivel(){
    return getSaldo() + LIMITE_CHEQUE_ESPECIAL;
}


@Override
public void imprimirExtrato(){
    System.out.println("=== EXTRATO CONTA CORRENTE ===");
    imprimirInfosComuns();
    System.out.printf("Limite cheque especial: R$ %.2f%n", LIMITE_CHEQUE_ESPECIAL);
    System.out.printf("Disponível para saque: R$ %.2f%n", getSaldoDisponivel());
}

}