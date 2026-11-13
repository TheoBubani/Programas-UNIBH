public class Fatura {

    // Atributos

    private int numeroItem;
    private String descricao;
    private int quantidade;
    private double valorUnitario;

    // Construtor

    public Fatura(int numeroItem, String descricao, int quantidade, double valorUnitario) {

        this.numeroItem = numeroItem;
        this.descricao = descricao;
        this.quantidade = quantidade > 0 ? quantidade : 0;
        this.valorUnitario = valorUnitario > 0 ? valorUnitario : 0.0;

    }

    //Método de cálculo

    public double calcular_valor_fatura() {

        return quantidade * valorUnitario;

    }

}