package Exercicio6;

public abstract class Personagem {
    
    //atributos
    private String nome;
    private int nivel;
    
    //construtores
    public Personagem(String nome, int nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public Personagem() {
    }
    
    //método abstrato
    public abstract void atacar();
    
    //método específico
    public void exibirStatus(){
        System.out.println("Nome: "+nome+"\nNivel: "+nivel);
    }
    
    //getters & setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    

}
