package exercicio1;

import java.util.Scanner;

public class Aluno {
    Scanner scan = new Scanner(System.in);
    //atributos
    private String nome;
    private String matricula;
    private String curso;
    
    private String[] disciplinas = new String[3];
    private double[][] notas = new double[3][4];
    
    //construtores

    public Aluno(String nome, String matricula, String curso) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
    } 

    public Aluno() {
    }
    
    
    //métodos específicos
    //método para ler as disciplicas
    public void lerdis(Scanner sc){
        for(int i = 0; i < 3; i++){
            System.out.println("Insira a disciplina "+(i+1));
            disciplinas[i] =  sc.nextLine();
        }
    }
    
    //método para ler as 3 notas e media
    public void lernotas(Scanner sc){
        for(int i = 0; i < 3; i++){
            System.out.println("Insira as 3 notas de " +disciplinas[i]);
            
            double soma = 0; // para fazer a media
        
            for(int j = 0; j < 3; j++){
                System.out.println("Nota "+(j+1)+": ");
                notas[i][j] = sc.nextDouble();
                soma+= notas[i][j];
        }
            notas[i][3] = soma/3;
            sc.nextLine(); //limpar o buffer
    }
    }
    
    //método para verificar se foi aprovado na disciplina de tal linha
    public boolean aprovado(int linhaDisciplina) {
    return notas[linhaDisciplina][3] >= 7;
    }
    
    //método para mostrar as informações do aluno
    public void infosAluno(){
        System.out.println("-----------------------------");
        System.out.println("Nome: "+nome);
        System.out.println("Matricula: "+matricula);
        System.out.println("Curso: "+curso);
        System.out.println();
        
        for(int i = 0; i<3 ;i++){
            System.out.println("Disciplina: "+disciplinas[i]);
            System.out.println("Notas: "+notas[i][0]+", "+notas[i][1]+", "+notas[i][2]);
            System.out.println("Media: "+notas[i][3]);
            
            if(aprovado(i)){
                System.out.println("Situacao: APROVADO!");
            }else{
                System.out.println("Situacao: REPROVADO!");
            }
            System.out.println();
        }
        System.out.println("-----------------------------");
    }
    
    //getters & setters

    public Scanner getScan() {
        return scan;
    }

    public void setScan(Scanner scan) {
        this.scan = scan;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String[] getDisciplinas() {
        return disciplinas;
    }

    public void setDisciplinas(String[] disciplinas) {
        this.disciplinas = disciplinas;
    }

    public double[][] getNotas() {
        return notas;
    }

    public void setNotas(double[][] notas) {
        this.notas = notas;
    }
    
}
