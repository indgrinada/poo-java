import java.util.Scanner;

public abstract class Conta {
    protected int numero;
    protected String titular;
    protected double saldo;

    public Conta() {
    }

    public Conta(int n, String t, double s) {
        numero = n;
        titular = t;
        saldo = s;
    }

    public void setTitular(String t) {
        titular = t;
    }

    public String getTitular() {
        return titular;
    }

    public void setSaldo(double s) {
        saldo = s;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean saque(double x) {
        if (saldo >= x) {
            saldo -= x;
            return true;
        } else {
            return false;
        }
    }

    public void deposito(double x) {
        saldo += x;
    }

    public void imprime() {
        System.out.println("Numero: " + numero + "\nTitular: " + titular + "\nSaldo: " + saldo);
    }
}

class ContaPoupanca extends Conta {
    double taxaJuros = 0.04;

    public ContaPoupanca(int n, String t, double s) {
        super(n, t, s);
    }

    public void atualizaSaldo() {
        saldo += saldo * taxaJuros;
    }

    public void imprime() {
        System.out.println("Numero: " + numero + "\nTitular: " + titular + "\nSaldo: " + saldo + "\nTaxa de Juros: " + taxaJuros);
    }
}

class ContaEmpresa extends Conta {
    double limiteEmprestimo = 4000.04;

    public ContaEmpresa(int n, String t, double s) {
        super(n, t, s);
    }

    public boolean emprestimo(double x) {
        if (limiteEmprestimo >= x) {
            limiteEmprestimo -= x;
            saldo += x;
            return true;
        } else {
            return false;
        }
    }

    public void imprime() {
        System.out.println("Numero: " + numero + "\nTitular: " + titular + "\nSaldo: " + saldo + "\nLimite de Emprestimo: " + limiteEmprestimo);
    }
}

class TesteConta {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int numero, resposta;
        String titular;
        double saldo, valorEmprestimo, valorDeposito;

        //Conta Poupaca
        System.out.println("Digite os dados da Conta Poupanca");
        System.out.print("Numero: ");
        numero = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Titular: ");
        titular = scanner.nextLine();
        
        System.out.print("Saldo inicial: ");
        saldo = scanner.nextDouble();

        ContaPoupanca p = new ContaPoupanca(numero, titular, saldo);
        
        //Conta Empresa
        System.out.println("\nDigite os dados da Conta Empresa");
        System.out.print("Numero: ");
        numero = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Titular: ");
        titular = scanner.nextLine();
        
        System.out.print("Saldo inicial: ");
        saldo = scanner.nextDouble();

        ContaEmpresa e = new ContaEmpresa(numero, titular, saldo);
        

        System.out.println("\nDados da Conta Poupanca");
        p.imprime();
        System.out.println("\nDados da Conta Empresa");
        e.imprime();
        
        System.out.print("\nDeseja fazer um depsito a Conta Poupanca?\n Digite [1] para fazer deposito \n Digite [0] para sair: ");
        resposta = scanner.nextInt();

        if (resposta == 1) {
            System.out.print("Digite o valor do deposito: ");
            valorDeposito = scanner.nextDouble();
            p.deposito(valorDeposito);
            System.out.println("Deposito realizado!");
        }

        p.atualizaSaldo();
        System.out.println("\nAtualizando saldo da Conta Poupanca...\nNovo saldo: " + p.getSaldo());

        System.out.print("\nDeseja solicitar um emprestimo pela Conta Empresa?\n Digite [1] para solicitar \n Digite [0] para sair: ");
        resposta = scanner.nextInt();

        if (resposta == 1) {
            System.out.print("Digite o valor do emprestimo: ");
            valorEmprestimo = scanner.nextDouble();

            System.out.println(e.emprestimo(valorEmprestimo) ? "Emprestimo concedido" : "Emprestimo negado");
        } else {
            System.out.println("Emprestimo nao solicitado");
        }
        
        System.out.print("\nDeseja fazer um depsito a Conta Empresa?\n Digite [1] para fazer deposito \n Digite [0] para sair: ");
        resposta = scanner.nextInt();

        if (resposta == 1) {
            System.out.print("Digite o valor do deposito: ");
            valorDeposito = scanner.nextDouble();
            e.deposito(valorDeposito);
            System.out.println("Deposito realizado!");
        }

        System.out.println("\nDados da Conta Poupanca");
        p.imprime();
        System.out.println("\nDados da Conta Empresa");
        e.imprime();
    }
}
