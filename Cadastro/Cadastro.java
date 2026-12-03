
package Cadastro;

import java.util.Scanner;

public class Cadastro {

    // Atributos
    int idade;
    String nome;
    int matricula;

    // Array de objetos
    static Cadastro[] aluno = new Cadastro[100];
    static int Cadastro_novo = 0;

    public static void cadastrar(int escolha, Scanner teclado) {

        switch (escolha) {

            case 1 -> {

                System.out.println("Quantos alunos deseja cadastrar?");
                int quant = teclado.nextInt();
                teclado.nextLine();

                // Verifica o limite do array
                if (quant <= 0 || Cadastro_novo + quant > aluno.length) {
                    System.out.println("Quantidade inválida ou limite de cadastros excedido!");
                    break;
                }

                for (int i = 0; i < quant; i++) {

                    aluno[Cadastro_novo] = new Cadastro();

                    System.out.println("Digite o nome do aluno:");
                    aluno[Cadastro_novo].nome = teclado.nextLine();

                    System.out.println("Digite a idade do aluno:");
                    aluno[Cadastro_novo].idade = teclado.nextInt();

                    System.out.println("Digite a matrícula do aluno:");
                    aluno[Cadastro_novo].matricula = teclado.nextInt();

                    teclado.nextLine();

                    Cadastro_novo++;
                }

                System.out.println("Cadastro realizado com sucesso!");
            }

            case 2 -> {

                if (Cadastro_novo == 0) {
                    System.out.println("Nenhum aluno cadastrado!");
                    break;
                }

                for (int k = 0; k < Cadastro_novo; k++) {

                    System.out.println("\n=== Aluno " + (k + 1) + " ===");
                    System.out.println("Nome: " + aluno[k].nome);
                    System.out.println("Idade: " + aluno[k].idade);
                    System.out.println("Matrícula: " + aluno[k].matricula);
                }
            }

            case 0 -> {
                System.out.println("Encerrando programa...");
            }

            default -> {
                System.out.println("Operador inválido!");
            }
        }
    }
}
