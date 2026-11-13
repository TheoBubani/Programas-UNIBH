public class Main {

    public static void main(String[] args) {

        testeFatura();
        testeElevador();

    }

    private static void testeFatura() {

        Fatura fatura1 = new Fatura(2785, "Arroz", 3, 23.80);
        Fatura fatura2 = new Fatura(2786, "Feijao", 2, -12.24);
        Fatura fatura3 = new Fatura(2787, "Farofa", 0, 5.99);

        System.out.println("Fatura 1: " + fatura1.calcular_valor_fatura());
        System.out.println("Fatura 2: " + fatura2.calcular_valor_fatura());
        System.out.println("Fatura 3: " + fatura3.calcular_valor_fatura());

    }

    private static void testeElevador() {

        Elevador elevador = new Elevador();

        elevador.inicializar(9, 8);

        System.out.println("Andar atual: " + elevador.getAndarAtual());
        System.out.println("Capacidade: " + elevador.getCapacidade());

        elevador.entrar();
        elevador.entrar();

        System.out.println("Pessoas no elevador: " + elevador.getQuantidadePessoas());

        elevador.subir();
        elevador.subir();

        System.out.println("Andar atual: " + elevador.getAndarAtual());

        elevador.descer();
        elevador.descer();

        System.out.println("Andar atual: " + elevador.getAndarAtual());

        elevador.sair();

        System.out.println("Pessoas no elevador: " + elevador.getQuantidadePessoas());

        elevador.entrar();
        elevador.entrar();
        elevador.entrar();
        elevador.entrar();
        elevador.entrar();
        elevador.entrar();
        elevador.entrar();
        elevador.entrar();

        System.out.println("Pessoas no elevador: " + elevador.getQuantidadePessoas());

        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.sair();

        System.out.println("Pessoas no elevador: " + elevador.getQuantidadePessoas());

        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();

        System.out.println("Andar atual: " + elevador.getAndarAtual());

        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();

        System.out.println("Andar atual: " + elevador.getAndarAtual());

    }

}