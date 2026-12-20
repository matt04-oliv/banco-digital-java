import java.util.Scanner;

public class Menu {

    private final Banco banco;
    private final Scanner scanner = new Scanner(System.in);

    public Menu(Banco banco){
        this.banco = banco;
    }

    public void iniciar(){
        int opcao;

        do{
            exibirOpcoes();
            opcao = lerInt("Escolha uma opção: ");
            executar(opcao);
        } while(opcao != 0);
        System.out.println("Até logo!");
    }

    private void exibirOpcoes() {
        System.out.println();
        System.out.println("===== BANCO DIGITAL =====");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Transferir");
        System.out.println("5 - Listar contas");
        System.out.println("6 - Consultar contas");
        System.out.println("7 - Aplicar rendimento nas poupanças");
        System.out.println("0 - Sair");
    }

    private void executar(int opcao){
        try{
            switch(opcao){
                case 1 -> criarConta();
                case 2 -> depositar();
                case 3 -> sacar();
                case 4 -> transferir();
                case 5 -> banco.listarContas();
                case 6 -> consultarConta();
                case 7 -> aplicarRendimento();
                case 0 -> {}

                default -> System.out.println("Opção inválida!");
            }
        } catch (BancoException e){
            System.out.println("ERRO: " + e.getMessage());
        }
    }

    private void consultarConta(){
        int numeroContaConsulta = (lerInt("Número da conta: "));
        banco.buscarPorNumero(numeroContaConsulta).imprimirExtrato();
    }

    private void depositar(){
        int numero = lerInt("Número da conta: ");
        double valor = lerDouble("Valor do depósito:");
        banco.buscarPorNumero(numero).depositar(valor);
        System.out.println("Depósito concluído!");
    }

    private void sacar(){
        int numero = lerInt("Número da conta: ");
        double valor = lerDouble("Valor dos saque: ");
        banco.buscarPorNumero(numero).sacar(valor);
        System.out.println("Saque concluído!");
    }

   private void criarConta() {
    String nome = lerTexto("Nome do cliente: ");

    System.out.println("Tipo de conta:");
    System.out.println("1 - Conta Corrente");
    System.out.println("2 - Conta Poupança");
    int tipo = lerInt("Escolha o tipo: ");

    Cliente cliente = new Cliente(nome);   // o cliente nasce ANTES da conta

    Conta conta = switch (tipo) {
        case 1 -> new ContaCorrente(cliente);
        case 2 -> new ContaPoupanca(cliente);
        default -> throw new CriarContaException(tipo);
    };

    banco.adicionarConta(conta);
    System.out.println("Conta criada! Número: " + conta.getNumero());
}

    private void transferir(){
        int contaOrigem = lerInt("Número da conta origem: ");
        int contaDestino = lerInt("Número da conta destino: ");
        double valorTransferir = lerDouble("Valor de transferência: ");

        Conta origem = banco.buscarPorNumero(contaOrigem);
        Conta destino = banco.buscarPorNumero(contaDestino);

        origem.transferir(valorTransferir, destino);
        
        System.out.println("Transferência concluída!");
    }

    private void aplicarRendimento(){
        double taxaEmPorcentagem = lerDouble("Taxa de rendimento (%): ");
        banco.aplicarRendimentoPoupancas(taxaEmPorcentagem / 100);
        System.out.println("Rendimento aplicado!");
    }

    private String lerTexto(String mensagem){
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private int lerInt(String mensagem){
        while(true){
            System.out.print(mensagem);
            try{
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e){
                System.out.println("Digite um número inteiro válido.");
            } 
        }
    }

    private double lerDouble(String mensagem){
        while(true){
            System.out.print(mensagem);
            try{
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e){
                System.out.println("Digite um valor numérico válido.");
            }
        }
    }


}
