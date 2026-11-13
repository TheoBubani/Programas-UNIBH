public class Produto {

    // Atributos

    private String nome;
    private double preco;
    private int quantidade;

    // Construtor

    public Produto (String nome, double preco, int quantidade) {

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;

    }

    // Métodos set e get nome

    public String getNome() {

        return nome;

    }

    public void setNome(String nome) {

        this.nome = nome;

    }

    // Métodos set e get preço

    public double getPreco() {

        return preco;

    }

    public void setPreco(double preco) {

        this.preco = preco;

    }

    // Métodos set e get quantidade

    public int getQuantidade() {

        return quantidade;

    }

    public void setQuantidade(int quantidade) {

        this.quantidade = quantidade;

    }

    // Método cáculo valor total

    public double calcular_valor_total(){

        return preco*quantidade;

    }

}
