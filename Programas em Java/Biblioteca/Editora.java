package exercicio2;

import java.util.ArrayList;

public class Editora {
    //atributos
    private String nome;
    private ArrayList<Livro> lista = new ArrayList<>(); //lista de livros
    
    //construtores

    public Editora(String nome) {
        this.nome = nome;
    }

    public Editora() {
    }
    
    //método para adicionar um livro
    public void adicionarLivro(Livro livro){
        lista.add(livro);
    }
    
    //getters & setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Livro> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Livro> lista) {
        this.lista = lista;
    }
    
    

}
