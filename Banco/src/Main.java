public class Main {
    public static void main(String[] args) {
        ContaCorrente c1 = new ContaCorrente();
        c1.titular = "João";
        c1.saldo = 500.0;

        ContaCorrente c2 = new ContaCorrente();
        c2.titular = "Maria";
        c2.saldo = 100.0;

        c1.depositar(200.0);
        c1.sacar(50.0);
        c1.transferir(100.0, c2);

        System.out.println("Titular: " + c1.titular + " | Saldo: " + c1.saldo);
        System.out.println("Titular: " + c2.titular + " | Saldo: " + c2.saldo);
    }
}