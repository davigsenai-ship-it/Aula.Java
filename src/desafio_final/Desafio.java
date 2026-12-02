package desafio_final;

import java.util.Scanner;
public class Desafio {

    static Scanner scanner = new Scanner(System.in);
    static String[][] cadastro;
    static int quantidade = 0;

    static void main(String[] args) {

        System.out.print("Quantas pessoas deseja cadastrar no máximo? ");
        int capacidade = scanner.nextInt();
        scanner.nextLine();

        cadastro = new String[capacidade + 1][4];

        cadastro[0][0] = "ID";
        cadastro[0][1] = "Nome";
        cadastro[0][2] = "E-mail";
        cadastro[0][3] = "Telefone";

        int opcao;

        do {
            exibirMenu();

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarUsuario();
                    break;

                case 2:
                    consultarUsuarios();
                    break;
                case 3:
                    atualizarUsuario();
                    break;

                case 4:
                    deletarUsuario();
                    break;

                case 0:
                    System.out.println("Sistema encerrado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("|=============================|");
        System.out.println("|=-   SISTEMA DE CADASTRO   -=|");
        System.out.println("|=============================|");
        System.out.println("|=- 1- Cadastrar Usuário    -=|");
        System.out.println("|=- 2- Consultar Usuários   -=|");
        System.out.println("|=- 3- Atualizar Usuário    -=|");
        System.out.println("|=- 4- Deletar Usuário      -=|");
        System.out.println("|=- 5- Sair                 -=|");
        System.out.println("|=============================|");
        System.out.print("Escolha uma opção: ");
    }

    public static void cadastrarUsuario() {

        if (quantidade >= cadastro.length - 1) {
            System.out.println("Limite de cadastros atingido!");
            return;
        }

        System.out.println();
        System.out.println("|=- 1. Cadastrar Usuario -=|");

        System.out.print("ID: ");
        String id = String.valueOf(scanner.nextInt());
        scanner.nextLine();

        if (buscarUsuario(id) != -1) {
            System.out.println("Este ID já está cadastrado!");
            return;
        }

        quantidade++;

        cadastro[quantidade][0] = id;

        System.out.print("Nome: ");
        cadastro[quantidade][1] = scanner.nextLine();

        System.out.print("E-mail: ");
        cadastro[quantidade][2] = scanner.nextLine();

        System.out.print("Telefone: ");
        cadastro[quantidade][3] = scanner.nextLine();

        System.out.println("Usuário cadastrado com sucesso!");
    }

    public static void consultarUsuarios() {

        System.out.println("|=- 2. Usuarios Cadastrados -=|");

        for (int i = 0; i <= quantidade; i++) {
            System.out.printf("%-8s %-25s %-30s %-20s%n",
                    cadastro[i][0],
                    cadastro[i][1],
                    cadastro[i][2],
                    cadastro[i][3]);
        }

        if (quantidade == 0) {
            System.out.println("Nenhum usuário cadastrado!");
        }

        System.out.println("\nTotal de usuários: " + quantidade);
    }

    public static void atualizarUsuario() {

        System.out.println("|=- 3. Atualizar Usuario -=|");

        System.out.print("Digite o ID do usuário: ");
        String id = String.valueOf(scanner.nextInt());
        scanner.nextLine();

        int posicao = buscarUsuario(id);

        if (posicao == -1) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        System.out.print("Novo nome: ");
        cadastro[posicao][1] = scanner.nextLine();

        System.out.print("Novo e-mail: ");
        cadastro[posicao][2] = scanner.nextLine();

        System.out.print("Novo telefone: ");
        cadastro[posicao][3] = scanner.nextLine();

        System.out.println("Usuário atualizado com sucesso!");
    }

    public static void deletarUsuario() {

        System.out.println("|=- 4. Deletar Usuario -=|");

        System.out.print("Digite o ID do usuário: ");
        String id = String.valueOf(scanner.nextInt());
        scanner.nextLine();

        int posicao = buscarUsuario(id);

        if (posicao == -1) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        for (int i = posicao; i < quantidade; i++) {
            for (int j = 0; j < 4; j++) {
                cadastro[i][j] = cadastro[i + 1][j];
            }
        }

        for (int j = 0; j < 4; j++) {
            cadastro[quantidade][j] = null;
        }

        quantidade--;

        System.out.println("Usuário deletado com sucesso!");
    }

    public static int buscarUsuario(String id) {

        for (int i = 1; i <= quantidade; i++) {
            if (cadastro[i][0].equals(id)) {
                return i;
            }
        }
        return -1;
    }
}