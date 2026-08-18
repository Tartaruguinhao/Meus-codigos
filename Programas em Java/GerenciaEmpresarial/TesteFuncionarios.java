package Exercicio4;

import java.util.ArrayList;

public class TesteFuncionarios {

    public static void main(String[] args) {
        
        //criando uma lista com os objetos
        ArrayList<Funcionario> lista = new ArrayList<>();
        lista.add(new Gerente("Kristopher", "O02", 5000));
        lista.add(new Assistente("Sanchez", "03", 1800));
        lista.add(new Vendedor("Pestana", "003", 1450, 200));
        
        //variável para somar a folha salarial total
        double folhaTotal = 0;
        
        for (Funcionario f : lista) {
            System.out.println("Nome: "+f.getNome()+"\nMatricula: "+f.getMatricula());
            System.out.println("Salario: R$"+f.calculaSalario());
            System.out.println();
            
            //Somando os salários
            folhaTotal += f.calculaSalario();
        }
        
        //Mostrando o salário total
        System.out.println("Folha salarial total: R$"+folhaTotal);
    }
}
