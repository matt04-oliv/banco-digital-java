public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Digital");

        Cliente maria = new Cliente("Maria");
        Cliente joao = new Cliente("João");

        Conta mariaCorrente = new ContaCorrente(maria);
        Conta mariaPoupanca = new ContaPoupanca(maria);
        Conta joaoCorrente = new ContaCorrente(joao);

        banco.adicionarConta(mariaCorrente);
        banco.adicionarConta(mariaPoupanca);
        banco.adicionarConta(joaoCorrente);

        mariaCorrente.depositar(100);
        joaoCorrente.depositar(50);

        System.out.println("Saldo total antes: " + banco.calcularSaldoTotal());

        banco.buscarPorNumero(1).transferir(30, banco.buscarPorNumero(2));  // válida
        banco.buscarPorNumero(1).transferir(500, banco.buscarPorNumero(3)); // recusada

        System.out.println("Saldo total depois: " + banco.calcularSaldoTotal());
        banco.listarContas();
    }
}