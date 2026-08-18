package Exercicio4;

public abstract class Funcionario {
    
    //atributos
    private String nome;
    private String matricula;
    private double salario_base;
    
    //construtores
    public Funcionario(String nome, String matricula, double salario_base) {
        this.nome = nome;
        this.matricula = matricula;
        this.salario_base = salario_base;
    }

    public Funcionario() {
    }
    
    //método abstrato que retorna o salário
    public abstract double calculaSalario();
    
    //getters & setters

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

    public double getSalario_base() {
        return salario_base;
    }

    public void setSalario_base(double salario_base) {
        this.salario_base = salario_base;
    }
    

}
