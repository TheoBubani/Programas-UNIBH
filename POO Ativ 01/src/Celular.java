public class Celular {

    private String marca;
    private String modelo;
    private double preco;
    private int armazenamentoInterno;

    public Celular (String marca, String modelo, double preco, int armazenamentoInterno) {

        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.armazenamentoInterno = armazenamentoInterno;

    }

    public void setMarca(String marca) {

        this.marca = marca;

    }

    public String getMarca() {

        return marca;

    }

    public void setModelo(String modelo) {

        this.modelo = modelo;

    }

    public String getModelo() {

        return modelo;

    }

    public void setPreco(double preco) {

        this.preco = preco;

    }

    public double getPreco() {

        return preco;

    }

    public void setArmazenamentoInterno(int armazenamentoInterno) {

        this.armazenamentoInterno = armazenamentoInterno;

    }

    public int getArmazenamentoInterno() {

        return armazenamentoInterno;

    }

    public void resumoInformacoes() {

        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Preço: " + this.preco);
        System.out.println("Armazenamento interno: " + this.armazenamentoInterno);

    }

}
