package Exercicio5;

import java.time.LocalDate;
import java.util.ArrayList;

public class TesteVeiculo {

    public static void main(String[] args) {
        
        //criando uma lista com os objetos
        ArrayList<Veiculo> lista = new ArrayList<>();
        lista.add(new Carro("Civic", LocalDate.parse("2015-03-10"), 2.0));
        lista.add(new Moto("Hornet", LocalDate.parse("2018-07-21"), 600));
        
        for (Veiculo v : lista) {
            System.out.println("Modelo: "+v.modelo+"\nIdade do Veiculo: "+v.getIdadeDoVeiculo()+" anos\nLicenciamento: R$"+v.calcularLicenciamento());
            System.out.println();
            
        }
    }
}
