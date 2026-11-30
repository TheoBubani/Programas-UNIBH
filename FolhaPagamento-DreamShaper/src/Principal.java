import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Colaborador> colaboradores = new ArrayList<>();

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n===== FOLHA DE PAGAMENTO =====");
            System.out.println("1 - Cadastrar Colaborador Padrão");
            System.out.println("2 - Cadastrar Colaborador Comissionado");
            System.out.println("3 - Cadastrar Colaborador Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("5 - Exibir Resumo da Folha");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarPadrao();
                    break;
                case 2:
                    cadastrarComissionado();
                    break;
                case 3:
                    cadastrarProducao();
                    break;
                case 4:
                    gerarFolha();
                    break;
                case 5:
                    exibirResumo();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }

    static void cadastrarPadrao() {
        int matricula = lerInteiro("Matrícula: ");
        String nome = lerNome();

        colaboradores.add(new ColaboradorPadrao(matricula, nome));
        System.out.println("Colaborador cadastrado!");
    }

    static void cadastrarComissionado() {
        int matricula = lerInteiro("Matrícula: ");
        String nome = lerNome();
        double vendas = lerDouble("Valor de vendas: ");
        double percentual = lerDouble("Percentual de comissão: ");

        colaboradores.add(new ColaboradorComissionado(matricula, nome, vendas, percentual));
        System.out.println("Colaborador cadastrado!");
    }

    static void cadastrarProducao() {
        int matricula = lerInteiro("Matrícula: ");
        String nome = lerNome();
        int quantidade = lerInteiro("Quantidade de peças: ");
        double valorPeca = lerDouble("Valor por peça: ");

        colaboradores.add(new ColaboradorProducao(matricula, nome, quantidade, valorPeca));
        System.out.println("Colaborador cadastrado!");
    }

    static void gerarFolha() {
        if (colaboradores.size() == 0) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }

        System.out.println("\n===== FOLHA DE PAGAMENTO =====");
        for (int i = 0; i < colaboradores.size(); i++) {
            colaboradores.get(i).exibirDados();
            System.out.println("------------------------------");
        }
    }

    static void exibirResumo() {
        if (colaboradores.size() == 0) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }

        System.out.println("\n===== RESUMO DA FOLHA =====");
        System.out.println("Quantidade de colaboradores: " + colaboradores.size());
        System.out.println("Total da folha: " + Colaborador.formatar(calcularTotalFolha()));
        System.out.println("Média salarial: " + Colaborador.formatar(calcularMedia()));
    }

    static double calcularTotalFolha() {
        double total = 0;
        for (int i = 0; i < colaboradores.size(); i++) {
            total = total + colaboradores.get(i).calcularSalarioFinal();
        }
        return total;
    }

    static double calcularMedia() {
        if (colaboradores.size() == 0) {
            return 0;
        }
        return calcularTotalFolha() / colaboradores.size();
    }

    static String lerNome() {
        while (true) {
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            if (nome.length() > 0) {
                return nome;
            }
            System.out.println("O nome não pode ficar vazio.");
        }
    }

    static int lerOpcao() {
        String entrada = sc.nextLine();
        if (ehNumero(entrada, false) && entrada.length() <= 9) {
            return converterInteiro(entrada);
        }
        return -1;
    }

    static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine();

            if (ehNumero(entrada, false) && entrada.length() <= 9) {
                return converterInteiro(entrada);
            }
            System.out.println("Entrada inválida! Digite um número inteiro positivo (até 9 dígitos).");
        }
    }

    static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine();
            if (ehNumero(entrada, true)) {
                return converterNumero(entrada);
            }
            System.out.println("Entrada inválida! Digite um número positivo (ex.: 5,50 ou 5.50).");
        }
    }

    static boolean ehNumero(String texto, boolean aceitaDecimal) {
        if (texto.length() == 0) {
            return false;
        }

        int separadores = 0;
        int digitos = 0;

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= '0' && c <= '9') {
                digitos++;
            } else if ((c == ',' || c == '.') && aceitaDecimal) {
                separadores++;
            } else {
                return false;
            }
        }

        return digitos > 0 && separadores <= 1;
    }

    static int converterInteiro(String texto) {
        int valor = 0;
        for (int i = 0; i < texto.length(); i++) {
            valor = valor * 10 + (texto.charAt(i) - '0');
        }
        return valor;
    }

    static double converterNumero(String texto) {
        double valor = 0;
        double casa = 0.1;
        boolean depoisSeparador = false;

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == ',' || c == '.') {
                depoisSeparador = true;
            } else if (!depoisSeparador) {
                valor = valor * 10 + (c - '0');
            } else {
                valor = valor + (c - '0') * casa;
                casa = casa / 10;
            }
        }
        return valor;
    }
}
