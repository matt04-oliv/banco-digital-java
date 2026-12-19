public abstract class Conta implements IConta {

private static final int AGENCIA_PADRAO = 1;
private static int sequencial = 1;

private int agencia;
private int numero;
private double saldo;
private Cliente cliente;


public Conta(Cliente cliente){
    agencia = agencia + AGENCIA_PADRAO;
    numero = sequencial++;

    this.cliente = cliente;

}

@Override
public void depositar(double valor){
    if (valor > 0) {
        saldo += valor;
    } else{
        System.out.println("Valor precisa ser maior que zero!");
    }
}

@Override
public void sacar(double valor){
    if (valor > saldo) {
        System.out.println("Erro! Valor de saque precisa ser menor ao valor de saldo");
    } else{
        saldo -= valor;
    }
}

@Override
public void transferir(double valor, IConta contaDestino){
    sacar(valor);
    depositar(valor);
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
        System.out.println("Saldo: " + saldo);
    }


}