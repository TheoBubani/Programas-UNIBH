public class Filme {

    private String titulo;
    private String diretor;
    private int ano;
    private double duracaoMinutos;

    public Filme (String titulo, String diretor, int ano, double duracaoMinutos) {

        this.titulo = titulo;
        this.diretor = diretor;
        this.ano = ano;
        this.duracaoMinutos = duracaoMinutos;

    }

    public void exibirInformacoes() {

        System.out.println("Título: " + this.titulo);
        System.out.println("Diretor: " + this.diretor);
        System.out.println("Ano: " + this.ano);
        System.out.println("Duração minutos: " + this.duracaoMinutos);

    }

}