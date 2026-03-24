import Correntista.Correntista;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Lista Herança!");
        Correntista Lucas = new Correntista("Lucas");
        Gerente Kettlin = new Gerente ("Kettlin", "poa", 'F' , 2020 , "senior");
        Conta c1 = new Conta (1904);
        c1.setCorrentista(Lucas);
        c1.setGerente(Kettlin);
        c1.depositar(1500);

        Correntista cris = new Correntista("Cristiane");
        Conta c2 = new Conta(2060);
        c2.setCorrentista(Lucas);
        c2.setGerente(Kettlin);
        c1.transferir(200, c2);
        c1.exibeDados();
        System.out.println("-------------");
        c2.exibeDados();


    }
}