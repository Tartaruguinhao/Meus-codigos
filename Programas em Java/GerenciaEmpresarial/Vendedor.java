package Exercicio4;

public class Vendedor extends Funcionario{
    
    //atributo
    private double comissao;
    
    //construtores
    public Vendedor(String nome, String matricula, double salario_base, double comissao) {
        super(nome, matricula, salario_base);
        this.comissao = comissao;
    }

    public Vendedor() {
    }

    //método para retornar o salário
    @Override
    public double calculaSalario() {
        return getSalario_base()+this.comissao;
    }
    

}
