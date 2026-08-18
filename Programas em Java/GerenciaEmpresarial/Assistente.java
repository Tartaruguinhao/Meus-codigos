package Exercicio4;

public class Assistente extends Funcionario{
    
    //construtores
    public Assistente(String nome, String matricula, double salario_base) {
        super(nome, matricula, salario_base);
    }

    public Assistente() {
    }
    
    //método para retornar o salário
    @Override
    public double calculaSalario() {
        return getSalario_base();
    }

}
