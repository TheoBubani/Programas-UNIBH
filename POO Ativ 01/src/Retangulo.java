public class Retangulo {

    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {

        if (largura > 0 && altura > 0) {

            this.largura = largura;
            this.altura = altura;

        } else {

            System.out.println("Não são permitidos valores menores ou iguais a zero.");

        }

    }

    public double calcular_perimetro() {

        return 2 * (largura + altura);

    }

    public double calcular_area() {

        return largura * altura;

    }

}