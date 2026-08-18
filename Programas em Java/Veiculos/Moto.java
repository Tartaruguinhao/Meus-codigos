package Exercicio5;

import java.time.LocalDate;

public class Moto extends Veiculo{
    
    //atributo
    
    private double cilindrada;

    //construtores
    
    public Moto(String modelo, LocalDate dataFabricacao, double cilindrada) {
        super(modelo, dataFabricacao);
        this.cilindrada = cilindrada;
    }

    public Moto() {
    }
    
    public double calcularLicenciamento(){
        if(this.cilindrada <= 150) return 180;
        if(this.cilindrada >= 151 && this.cilindrada <=300) return 300;
        return 400; //acima de 300
    }

}
