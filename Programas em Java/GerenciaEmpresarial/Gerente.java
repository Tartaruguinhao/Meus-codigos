package Exercicio4;

public class Gerente extends Funcionario{
    
    //construtores
    public Gerente(String nome, String matricula, double salario_base) {
        super(nome, matricula, salario_base);
    }

    public Gerente() {
    }
    
    //método que retorna o salário
    @Override
    public double calculaSalario() {
        return getSalario_base()*2;
    }

}
