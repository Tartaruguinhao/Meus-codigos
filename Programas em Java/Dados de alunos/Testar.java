package exercicio1;

import java.util.ArrayList;
import java.util.Scanner;

public class Testar {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Aluno> lista = new ArrayList<>(); //lista de alunos
        
        int opcao; // para usar switch
        
        do{
            System.out.println("Escolha uma opcao:");
            System.out.println("1. Ingressar dados de um novo aluno.");
            System.out.println("2. Mostrar as informacoes de todos os alunos.");
            System.out.println("3. Sair.");
            opcao = scan.nextInt(); //opcao escolhida para o switch
            scan.nextLine(); //limpar buffer
            
            switch(opcao){
                case 1: //Ingressando dados de um aluno novo
                    
                    System.out.print("Nome: ");
                    String nome = scan.nextLine();

                    System.out.print("Matricula: ");
                    String matricula = scan.nextLine();

                    System.out.print("Curso: ");
                    String curso = scan.nextLine();
                    
                    Aluno a = new Aluno(nome, matricula, curso); //criando o aluno com as caracteristicas lidas
                    //atribuindo as disciplicas e notas
                    a.lerdis(scan);
                    a.lernotas(scan);
                    
                    lista.add(a); // adicionando o aluno na lista
                    System.out.println("Aluno cadastrado com sucesso.");
                    break;
                    
                case 2: //Mostrando as informações de todos os alunos
                    
                    if(lista.isEmpty()){
                        System.out.println("Nenhum aluno cadastrado ainda.");
                    }else{
                        for (Aluno aluno : lista) {
                            aluno.infosAluno();
                        }
                    }
                    break;
                    
                case 3: //Saindo do programa
                    System.out.println("Saindo...");
                    break;
                
                default: System.out.println("Opcao invalida!");
            }
        }while(opcao != 3);
    }
}
