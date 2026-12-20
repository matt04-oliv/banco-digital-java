public abstract class Conta implements IConta {

private static final int AGENCIA_PADRAO = 1;
private static int sequencial = 1;

private int agencia;
private int numero;
private double saldo;
private Cliente cliente;


public Conta(Cliente cliente){
    numero = sequencial++;
    this.agencia = AGENCIA_PADRAO;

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

private boolean temSaldoPara(double valor){
    return valor > 0 && valor <= saldo;
}

@Override
public void sacar(double valor){
    if (temSaldoPara(valor)) {
        saldo -= valor;
    }
    else{
        System.out.println("Saque inválido");
    }
}

@Override
public void transferir(double valor, IConta contaDestino){
    if (temSaldoPara(valor)) {
        sacar(valor);
        contaDestino.depositar(valor);
    } else{
        System.out.println("Transferência não realizada");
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
        System.out.println("Saldo: " + saldo);
    }


}