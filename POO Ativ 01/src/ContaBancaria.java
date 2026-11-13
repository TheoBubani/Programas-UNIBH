public class ContaBancaria {

    private String numero;
    private String titular;
    private double saldo;

    // Construtor

    public ContaBancaria(String numero, String titular) {

        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;

    }

    // Métodos set e get número

    public void setNumero(String numero) {

        this.numero = numero;

    }

    public String getNumero() {

        return numero;

    }

    // Métodos set e get titular

    public void setTitular(String titular) {

        this.titular = titular;

    }

    public String getTitular() {

        return titular;

    }

    // Métodos depositar

    public void depositar(double deposito) {

        if (deposito > 0) {

            saldo += deposito;

            System.out.println("Depositado com sucesso! Saldo: " + saldo);

        } else {

            System.out.println("Não é permitido depositar valores abaixo de 0.");

        }

    }

    // Método sacar

    public void sacar(double saque) {

        if ((saldo - saque) >= 0 && saque > 0) {

            saldo -= saque;

        } else if (saque > saldo) {

            System.out.println("Saldo insuficiente. Saldo atual: " + saldo);

        } else {

            System.out.println("Valor de saque inválido.");

        }

    }

    public double getSaldo() {

        return saldo;

    }

}
