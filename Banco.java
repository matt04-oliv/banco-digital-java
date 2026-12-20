import java.util.ArrayList;
import java.util.List;

public class Banco{

    private String nome;
    private List<Conta> contas;

    public Conta buscarPorNumero(int numero){
        for (Conta conta : contas){
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        throw new ContaNaoEncontradaException(numero);
    }

    public Banco(String nome){
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta){
        contas.add(conta);
    }

    public void listarContas(){
       for(Conta conta : contas){
        conta.imprimirExtrato();
       }
    }

    public double calcularSaldoTotal(){
        double total = 0;

        for (Conta conta : contas){
            total += conta.getSaldo();
        }
        return total;
    }

    public void aplicarRendimentoPoupancas(double taxa) {
    for (Conta conta : contas) {
        if (conta instanceof ContaPoupanca poupanca) {
            poupanca.aplicarRendimento(taxa);
        }
    }
}



}