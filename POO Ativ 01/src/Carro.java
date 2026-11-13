public class Carro {

    private String marca;
    private String modelo;
    private int ano;
    private double velocidadeAtual;

    public Carro(String marca, String modelo, int ano, double velocidadeAtual) {

        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;

        if (velocidadeAtual > 0) {

            this.velocidadeAtual = velocidadeAtual;

        } else {

            this.velocidadeAtual = 0;

        }

    }

    public void acelerar(int aceleracao) {

        if (aceleracao > 0) {

            velocidadeAtual += aceleracao;

        }

    }

    public void freiar(int frenagem) {

        if (frenagem > 0) {

            if ((velocidadeAtual - frenagem) >= 0) {

                velocidadeAtual -= frenagem;

            } else {

                velocidadeAtual = 0;

            }

        }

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

    public void setAno(int ano) {

        this.ano = ano;

    }

    public int getAno() {

        return ano;

    }

    public double getVelocidadeAtual() {

        return velocidadeAtual;

    }

}