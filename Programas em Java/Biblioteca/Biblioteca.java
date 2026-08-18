package exercicio2;

import java.util.ArrayList;

public class Biblioteca {
    //atributos
    private String nome;
    private ArrayList<Livro> lista = new ArrayList<>(); //lista de livros
    
    //construtores

    public Biblioteca(String nome) {
        this.nome = nome;
    }

    public Biblioteca() {
    }
    
    //método para adicionar um livro
    public void adicionarLivro(Livro livro){
        lista.add(livro);
    }
    
    //método para mostrar os livros da biblioteca
    public void listarLivros(){
            System.out.println("Livros na biblioteca:");
            for (Livro livro : lista) {
                System.out.println(livro);
            }
        }
    }
