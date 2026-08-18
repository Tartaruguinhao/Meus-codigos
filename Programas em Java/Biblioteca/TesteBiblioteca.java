package exercicio2;

public class TesteBiblioteca {

    public static void main(String[] args) {
        
        Autor autor = new Autor("Assis"); //criando o autor
        var editora = new Editora("Penguin"); //criando uma editora
        var biblioteca = new Biblioteca("Saraiva"); //criando uma biblioteca
        
        //criando 3 livros
        var l1 = new Livro("Hunger Wars");
        var l2 = new Livro("Bullet");
        var l3 = new Livro("Avengers");
        
        //configurando os livros
        l1.setAutor(autor);
        l2.setAutor(autor);
        l3.setAutor(autor);
        
        l1.setEditora(editora);
        l2.setEditora(editora);
        l3.setEditora(editora);
        
        //Associando os livros ao autor/editora
        autor.adicionarLivro(l1);
        autor.adicionarLivro(l2);
        autor.adicionarLivro(l3);
        
        editora.adicionarLivro(l1);
        editora.adicionarLivro(l2);
        editora.adicionarLivro(l3);
        
        //Adicionando os livros à biblioteca
        biblioteca.adicionarLivro(l1);
        biblioteca.adicionarLivro(l2);
        biblioteca.adicionarLivro(l3);
        
        //Mostrando a biblioteca
        biblioteca.listarLivros();
    }
}
