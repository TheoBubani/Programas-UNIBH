public class Livro {

    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;

    public Livro (String titulo, String autor, int ano) {

        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = true;

    }

    public void setTitulo(String titulo) {

        this.titulo = titulo;

    }

    public String getTitulo() {

        return titulo;

    }

    public void setAutor(String autor) {

        this.autor = autor;

    }

    public String getAutor() {

        return autor;

    }

    public void setAno(int ano) {

        this.ano = ano;

    }

    public int getAno() {

        return ano;

    }

    public void emprestar() {

        if (this.disponivel) {

            System.out.println("Empréstimo realizado com sucesso.");
            this.disponivel = false;

        } else {

            System.out.println("Não foi possível realizar o empréstimo. Livro fora de estoque.");

        }

    }

    public void devolver() {

        if (this.disponivel) {

            System.out.println("Erro de devolução. O livro já foi devolvido anteriormente.");

        } else {

            System.out.println("Livro devolvido com sucesso.");
            this.disponivel = true;

        }

    }

}
