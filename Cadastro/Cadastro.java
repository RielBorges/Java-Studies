package Cadastro;
import java.util.Scanner;

public class Cadastro{ // Estrutura de cadastro basica
    int idade;
    String nome;
    int matricula;

    static Cadastro[] aluno = new Cadastro[100];
    static int Cadastro_novo = 0;

    public static void cadastrar(int escolha , Scanner teclado){ // Função de decisão

        
        switch(escolha) { 

            case 1 -> {

                System.out.println("Quantos alunos deseja cadastrar ? ");
                int quant = teclado.nextInt();

                teclado.nextLine();

                    for(int i = 0; i < quant; i++){

                        aluno[Cadastro_novo] = new Cadastro();
                
                        System.out.println("Digite o nome do aluno");
                        aluno[Cadastro_novo].nome = teclado.nextLine();
                        
                        teclado.nextLine();

                        System.out.println("Digite a idade do aluno");
                        aluno[Cadastro_novo].idade = teclado.nextInt();

                        System.out.println("Digite a Matricula do aluno");
                        aluno[Cadastro_novo].matricula = teclado.nextInt();

                Cadastro_novo++;
            }
            
                }

            case 2 -> {

                for(int k = 0 ; k < Cadastro_novo; k++){

                    System.out.println("Nome:" + aluno[k].nome);
                    System.out.println("Idade:" + aluno[k].idade);
                    System.out.println("Matricula" + aluno[k].matricula);
                }
            }

            default -> {
                System.out.println("Operador inválido");
            }
        }
    }
}

