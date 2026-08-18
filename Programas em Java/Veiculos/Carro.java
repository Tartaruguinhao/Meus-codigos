package Exercicio5;

import java.time.LocalDate;

public class Carro extends Veiculo{
    
    //atributo
    
    private double cilindrada;
    
    //construtores

    public Carro(String modelo, LocalDate dataFabricacao, double cilindrada) {
        super(modelo, dataFabricacao);
        this.cilindrada = cilindrada;
    }

    public Carro() {
    }
    
    public double calcularLicenciamento(){
        if(this.cilindrada <= 1) return 350;
        if(this.cilindrada <= 1.6) return 450;
        return 550; //só acontece se for maior que 1.6
    }

}
