package Exercicio6;

import java.util.ArrayList;

public class TestePersonagem {

    public static void main(String[] args) {
        
        //criando uma lista com os objetos
        ArrayList<Personagem> lista = new ArrayList<>();
        lista.add(new Arqueiro("Legolas", 10));
        lista.add(new Barbaro("Conan", 8));
        
        //Exibindo o status e as ações
        for (Personagem p : lista) {
            p.exibirStatus();
            p.atacar();
            
            //Interface
            ((HabilidadeEspecial) p).usarHabilidadeEspecial();
            
            System.out.println();
        }
    }
}
