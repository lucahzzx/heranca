import Correntista.Correntista;

public class Conta {
    private int numero;
    private double saldo;
    private Correntista correntista;
    public Gerente gerente;

    public Conta () {

    }
    public Conta (int numero) {
        this.numero = numero;
        this.saldo = 0;

    }

    public int getNumero() {
        return numero;
    }
    public void setNumero (int numero) {
        this.numero = numero;
    }
    public double getSaldo () {
        return saldo;
    }
    public Gerente getGerente () {
        return gerente;
    }
    public void setGerente (Gerente gerente) {
        this.gerente = gerente;
    }
    public Correntista getCorrentista () {
        return correntista;
    }
    public void setCorrentista (Correntista correntista) {
        this.correntista =  correntista;
    }
    //depósito
    public void depositar (double valor) {
        saldo = saldo + valor;
    }
    //retirar
    public void retirar (double valor) {
        if (valor <= saldo)
            saldo = saldo - valor;
    }
    //transferência
    public void transferir (double valor, Conta destino) {
        if (valor <= saldo)
            saldo = saldo - valor;
            destino.depositar(valor);
    }
    //exibe dados
    public void exibeDados () {
        System.out.println("Conta:" + numero);
        System.out.println("Saldo: " + saldo);
        System.out.println("Correntista: " + correntista.getNome() );
        System.out.println("Gerente: " + gerente.getNome());
    }
}
