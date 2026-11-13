public class Elevador {

    private int andarAtual = 0;
    private int totalAndares;
    private int capacidade;
    private int quantidadePessoas = 0;

    public void inicializar (int totalAndares, int capacidade) {

        setTotalAndares(totalAndares);
        setCapacidade(capacidade);

    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {

        if (capacidade >= quantidadePessoas && capacidade > 0) {

            this.capacidade = capacidade;

        }

    }

    public int getAndarAtual() {

        return andarAtual;

    }

    public void setAndarAtual(int andarAtual) {

        if (andarAtual <= totalAndares && andarAtual >= 0) {

            this.andarAtual = andarAtual;

        }

    }

    public int getTotalAndares() {

        return totalAndares;

    }

    public void setTotalAndares(int totalAndares) {

        if ( totalAndares >= andarAtual && totalAndares > 0) {

            this.totalAndares = totalAndares;

        }

    }

    public int getQuantidadePessoas() {

        return quantidadePessoas;

    }

    public void setQuantidadePessoas(int quantidadePessoas) {

        if (quantidadePessoas <= capacidade && quantidadePessoas >= 0) {

            this.quantidadePessoas = quantidadePessoas;

        }

    }

    public void entrar() {

        if (quantidadePessoas < capacidade) {

            quantidadePessoas++;

        } else {

            System.out.println("O elevador está cheio. Não é possível entrar.");

        }

    }

    public void sair() {

        if (quantidadePessoas > 0) {

            quantidadePessoas--;

        } else {

            System.out.println("O elevador está vazio. Não há ninguém para sair.");

        }

    }

    public void subir() {

        if (andarAtual < totalAndares) {

            andarAtual++;

        } else {

            System.out.println("O elevador já está no maior andar. Não é possível subir mais.");

        }

    }

    public void descer() {

        if (andarAtual != 0) {

            andarAtual--;

        } else {

            System.out.println("O elevador já está no menor andar. Não é possível descer mais.");

        }

    }

}