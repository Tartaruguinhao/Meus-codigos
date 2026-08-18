#include<stdio.h>

//Questão 2

//Função para ler o número de vendas
int lernvendas(){
	int n;
	
	do { //Se o usuario inserir um numero menor que 10 ou maior que 100 repetir
	printf("Digite o numero de vendas de 10 a 100: ");
	scanf("%d", &n);
    }while(n < 10 || n > 100);
    
    return n;	//Retornar o numero de vendas
}
//Função para ler os pesos
void lerpesos(float pesos[], int n){
	printf("\nInsira os pesos das vendas (em kg):\n");
	int i;
	for(i=0;i<n;i++){
		printf("Venda %d: ", i+1);
		scanf("%f", &pesos[i]);
	}
}
//Função pra calcular o peso médio das vendas
float pesomedio(float pesos[], int n){
	float soma = 0;
	int i;
	for(i=0;i<n;i++){
		soma += pesos[i];
		
	}
	
	return soma/n;
}
//Função para encontrar o maior peso vendido
float maiorpeso(float pesos[], int n){
	float maior = pesos[0];
	int i;
	for(i=0;i<n;i++){
		if(pesos[i]>maior){
			maior = pesos[i];
		}
	}
	return maior;
}

//Função para encontrar o menor peso vendido
float menorpeso(float pesos[], int n){
	float menor = pesos[0];
	int i;
	for(i=0;i<n;i++){
		if(pesos[i]<menor){
			menor = pesos[i];
		}
	}
	return menor;
}
//Função para calcular quanto foi arrecadado no dia
float totalarrecadado(float pesos[], int n){
	float totalkg = 0;
	int i;
	for(i=0;i<n;i++){
		totalkg += pesos[i]; //Definir quantos quilos foram vendidos no dia
	}
	printf("\nTotal em kg: %f\n", totalkg);
	return totalkg*8.35; //Supondo R$8,35 por quilo
}
//Função para exibir os resultados
void resultados(float media, float maior, float menor, float total){
	printf("\nResultados:\n");
    printf("Peso medio: %.2f kg\n", media);
    printf("Maior peso: %.2f kg\n", maior);
    printf("Menor peso: %.2f kg\n", menor);
    printf("Total arrecadado: R$%.2f\n", total);
}

int main(){
	int n = lernvendas(); //Numero de vendas
	
	float pesos[100];
	lerpesos(pesos,n);
	
	//Chamar as funções de cálculos
	float media = pesomedio(pesos,n);
	float maior = maiorpeso(pesos,n);
	float menor = menorpeso(pesos,n);
	float total = totalarrecadado(pesos,n);
	
	//Mostrar o resultado
	resultados(media,maior,menor,total);
	
	return 0;
}

