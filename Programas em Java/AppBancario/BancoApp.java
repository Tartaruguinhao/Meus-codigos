package exercicio3;

public class BancoApp {

    public static void main(String[] args) {
        
        //Definindo a taxa de manutenção mensal
        ContaBancaria.setTaxaManutencaoMensal(50);
        
        //Criando contas bancárias
        
        ContaBancaria c1 = new ContaBancaria(1, "Denis", 5000, 500);
        ContaBancaria c2 = new ContaBancaria(2, "Vitor", 2000, 300);
        ContaBancaria c3 = new ContaBancaria(3, "Fulano", 1000, 150);
        
        //Fazendo depositos, saques e transferencias
        
        c1.depositar(100);
        c2.depositar(230);
        
        c3.transferir(c1, 1300); //tentando transferir um valor maior que o saldo + limite
        c3.transferir(c1, 1100); //transferindo usando limite (1000 saldo + 100 limite)
        //ficará com saldo de -100 usando o limite
        
        c1.sacar(3000);
        
        //Aplicando a manutenção mensal
        c1.aplicarManutencao();
        c2.aplicarManutencao();
        c3.aplicarManutencao();
        //ficará com saldo de -150 por estar -100 anteriormente
        
        //Mostrando os dados na tela
        System.out.println("Situacao final de todas as contas:");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        
        //Mostrando o total de contas
        System.out.println("Total de contas criadas no banco: "+ContaBancaria.getTotalContasCriadas());
    }
}
