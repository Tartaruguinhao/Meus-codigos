package exercicio3;

public class ContaBancaria {
    //atributos
    private int numero;
    private String titular;
    private double saldo;
    private double limite;
    
    private static int totalContasCriadas = 0;
    private static double taxaManutencaoMensal = 0;
    
    //construtores

    public ContaBancaria(int numero, String titular, double saldo, double limite) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.limite = limite;
        totalContasCriadas++;
    }

    public ContaBancaria() {
    }
    
    //métodos específicos
    
    //método para depositar
    public void depositar(double valor){
        
        if(valor>0){//Depositar apenas valores > 0
        this.saldo += valor;
            System.out.println("Deposito de R$"+valor+" feito com sucesso!\n");
        }else{
            System.out.println("Insira um valor valido.\n");
        }
    }
    
    //método para sacar
    public void sacar(double valor){
        if(valor<=0){ //Permitir apenas valores positivos maiores que zero
            System.out.println("Insira um valor valido.\n");
            return;
        }
        if(saldo + limite >= valor){ //Se tiver limite para realizar o saque
        this.saldo -= valor; //retirar da conta
        System.out.println("Saque de R$"+valor+" feito com sucesso!\n");
        }else{
            System.out.println("Saldo insuficiente!\n");
        }
    }
    
    //método para transferir
    public void transferir(ContaBancaria destino, double valor){
        if(valor<=0){ //Permitir apenas valores positivos maiores que zero
            System.out.println("Insira um valor valido.\n");
        }else if(saldo + limite >= valor){
              this.saldo -= valor; //retirando da conta origem
              destino.saldo += valor; //adicionando na conta destino
              System.out.println("Transferencia de R$"+valor+" feita com sucesso!\n");
            }else{
                 System.out.println("Saldo insuficiente!\n");
        }
    }
    
    //método para aplicar a manutenção mensal
    public void aplicarManutencao(){
        this.saldo -= taxaManutencaoMensal;
        System.out.println("Taxa de R$"+taxaManutencaoMensal+" de manutencao mensal aplicada\n");
    }
    
    //métodos estáticos
    
    //método para definir a taxa (usando setter)
    public static void setTaxaManutencaoMensal(double taxaManutencaoMensal) {
        ContaBancaria.taxaManutencaoMensal = taxaManutencaoMensal;
    }
    
    //método para retornar o total de contas criadas no banco (usando getter)
    public static int getTotalContasCriadas() {
        return totalContasCriadas;
    }
    
    //toString para mostrar a situação das contas

    @Override
    public String toString() {
        return "Numero da conta: "+numero+
                "\nTitular: "+titular+
                "\nSaldo: "+saldo+
                "\nLimite: "+limite+"\n";
    }
    

}
