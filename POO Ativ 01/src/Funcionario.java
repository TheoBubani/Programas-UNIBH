public class Funcionario {

    private String nome;
    private double salarioBase;
    private String cargo;

    public Funcionario(String nome, double salarioBase, String cargo) {

        this.nome = nome;
        this.salarioBase = salarioBase;
        this.cargo = cargo;

    }

    public void setNome(String nome) {

        this.nome = nome;

    }

    public String getNome() {

        return nome;

    }

    public void setSalarioBase(double salarioBase) {

        this.salarioBase = salarioBase;

    }

    public double getSalarioBase() {

        return salarioBase;

    }

    public void setCargo(String cargo) {

        this.cargo = cargo;

    }

    public String getCargo() {

        return cargo;

    }

    public double calcular_salario_liquido() {

        double salarioLiquido = salarioBase - (salarioBase * 0.1);
        return salarioLiquido;

    }

}
