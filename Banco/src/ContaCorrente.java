public class ContaCorrente {
    public String titular;
    public String cpf;
    public String numeroConta;
    public String agencia;
    public double saldo;

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        }
    }

    public void transferir(double valor, ContaCorrente contaDestino) {
        if (valor <= saldo) {
            this.sacar(valor);
            contaDestino.depositar(valor);
        }
    }
}

