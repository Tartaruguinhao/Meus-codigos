package Exercicio6;

public class Barbaro extends Personagem implements HabilidadeEspecial {
    
    //construtores
    public Barbaro(String nome, int nivel) {
        super(nome, nivel);
    }
    
    public Barbaro() {
    }

    //métodos específicos
    @Override
    public void atacar(){
        System.out.println("Barbaro "+getNome()+" golpeia com machado pesado!");
    }

    @Override
    public void usarHabilidadeEspecial(){
        System.out.println("Barbaro entra em FURIA! Forca aumentada!");
    }
}
