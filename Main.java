public class Main {
    public static void main(String[]args){

        Cliente maria = new Cliente("Maria");

        Conta corrente = new ContaCorrente(maria);
        Conta poupanca = new ContaPoupanca(maria);

        corrente.depositar(1000);
        corrente.transferir(200, poupanca);
        corrente.transferir(900, poupanca);

        corrente.imprimirExtrato();
        poupanca.imprimirExtrato();
        

    }
}
