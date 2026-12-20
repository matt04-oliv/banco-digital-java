public abstract class Conta implements IConta {

private static final int AGENCIA_PADRAO = 1;
private static int sequencial = 1;

private int agencia;
private int numero;
private double saldo;
private Cliente cliente;

protected double getSaldoDisponivel(){
    return saldo;
}


public Conta(Cliente cliente){
    numero = sequencial++;
    this.agencia = AGENCIA_PADRAO;

    this.cliente = cliente;

}

@Override
public void depositar(double valor){
    validarValorPositivo(valor);
    saldo += valor;
}


@Override
public void sacar(double valor) {
    validarValorPositivo(valor);
    if (valor > getSaldoDisponivel()) {
        throw new SaldoInsuficienteException(getSaldoDisponivel(), valor);
    } saldo -= valor;
}

@Override
public void transferir(double valor, IConta contaDestino){
    sacar(valor);
    contaDestino.depositar(valor);
}

private void validarValorPositivo(double valor){
    if (valor <= 0){
        throw new ValorInvalidoException(valor);
    }
}


public int getAgencia(){
    return agencia;
}

public int getNumero(){
    return numero;
}

public double getSaldo(){
    return saldo;
}

public Cliente getCliente(){
    return cliente;
}


protected void imprimirInfosComuns() {
        System.out.println("Titular: " + cliente.getNome());
        System.out.println("Agência: " + agencia);
        System.out.println("Número: " + numero);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }


}