package Exercicio5;

import java.time.LocalDate;

public abstract class Veiculo {
    
    //atributos
    protected String modelo;
    protected LocalDate dataFabricacao;
    
    //construtores
    public Veiculo(String modelo, LocalDate dataFabricacao) {
        this.modelo = modelo;
        this.dataFabricacao = dataFabricacao;
    }

    public Veiculo() {
    }
    
    //método específico
    public int getIdadeDoVeiculo(){
        return LocalDate.now().getYear() - dataFabricacao.getYear(); //diminuindo o ano atual pelo de fabricação do veículo 
    }
    
    public String getModelo(){
        return modelo;
    }
    
    //método abstrato
    public abstract double calcularLicenciamento();
    

}
