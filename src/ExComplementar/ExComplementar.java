package ExComplementar;
import java.util.Scanner;

public class ExComplementar{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] frutas = new String[5];
        while (true) {
            System.out.println("1 - Adicionar");
            System.out.println("2 - Remover");
            System.out.println("3 - Alterar");
            System.out.println("4 - Listar");
            System.out.println("5 - Sair");

            int opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    boolean adicionado = false;
                    for (int i = 0; i < frutas.length; i++) {
                        if (frutas[i] == null) {
                            System.out.println("Digite a fruta: ");
                            input.nextLine();
                            frutas[i] = input.nextLine();
                            System.out.println("Fruta adicionada!");
                            adicionado = true;
                            break;
                        }
                    }
                    if (!adicionado) {
                        System.out.println("Array cheio!");
                    }
                    break;
                case 2:
                    if (frutas[0] == null) {
                        System.out.println("Array vazio!");
                    } else {
                        System.out.println("Fruta removida: " + frutas[0]);
                        for (int i = 0; i < frutas.length - 1; i++) {
                            frutas[i] = frutas[i + 1];
                        }
                        frutas[frutas.length - 1] = null;
                    }
                    break;
                case 3:
                    System.out.println("Digite a posição que deseja alterar: ");
                    int posicao = input.nextInt();

                    if (posicao >= 0 && posicao < frutas.length && frutas[posicao] != null) {
                        System.out.println("Digite o novo valor: ");
                        input.nextLine();
                        frutas[posicao] = input.nextLine();
                        System.out.println("Alterado com sucesso!");
                    } else {
                        System.out.println("Posição inválida!");
                    }
                    break;
                case 4:
                    System.out.println("=== Lista de frutas ===");
                    for (int i = 0; i < frutas.length; i++) {
                        if (frutas[i] != null) {
                            System.out.println(i + " - " + frutas[i]);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida!");

            }
        }
    }
}
