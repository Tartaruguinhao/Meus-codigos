package exercicio2;

public class Livro {
    //atributos
    private String titulo;
    private Autor autor;
    private Editora editora;
    
    //construtores

    public Livro(String titulo) {
        this.titulo = titulo;
    }

    public Livro() {
    }
    
    //getters & setters

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }
    

    //toString
    @Override
    public String toString() {
        return "Titulo do livro: "+titulo+
                "\nAutor: "+autor.getNome()+
                "\nEditora: "+editora.getNome()+"\n";
        
    }
    

}
