package Cadastro;
import java.util.Scanner;

public class Main {
        public static void main(String []args){
              
             Scanner user = new Scanner(System.in);

            System.out.println("/t====Cadastro de aluno====");

            int escolha;

            do{
                System.out.println("1 - Cadastro de Aluno");

                System.out.println("2 - Consulta de cadastros");

                System.out.println("0 - Finalizar programa");
                
                escolha = user.nextInt();
                Cadastro.cadastrar(escolha,user);
              
            }while(escolha != 0);
        }
        
    }

