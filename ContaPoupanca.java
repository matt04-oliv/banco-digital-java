public class ContaPoupanca extends Conta{

    public ContaPoupanca(Cliente cliente){
        super(cliente);
    }

public void aplicarRendimento(double taxa){
        if (taxa <= 0) {
            throw new ValorInvalidoException(taxa);
        }
        double rendimento = getSaldo() * taxa;
            if (rendimento > 0) {
                depositar(rendimento);
            }      
    } 


@Override
public void imprimirExtrato(){
    System.out.println("=== EXTRATO CONTA POUPANÇA ===");
    imprimirInfosComuns();
}


}