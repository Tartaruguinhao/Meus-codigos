package Exercicio6;

public class Arqueiro extends Personagem implements HabilidadeEspecial{
    
    //construtores
    public Arqueiro(String nome, int nivel) {
        super(nome, nivel);
    }
    
    public Arqueiro() {
    }
    
    //métodos específicos
    @Override
    public void atacar(){
        System.out.println("Arqueiro "+getNome()+" dispara uma flecha precisa!");
    }
    
    @Override
    public void usarHabilidadeEspecial(){
        System.out.println("Arqueiro usa Flecha Explosiva!");
    }
    
}
