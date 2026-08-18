#include<stdio.h>
//Questão 5

#define MAX 100 //Definir um tamanho máximo para a string

int main(){
	//Variáveis
	char string[MAX], L1, L2;
	int i; //Contador
	//Lendo a string
	printf("Digite uma frase de ate 99 caracteres: ");
	scanf(" %99[^\n]", string);
	//Escolhendo a letra da frase que será substituída
	printf("Digite a letra a ser substituida: ");
	scanf(" %c", &L1);
	//Escolhendo a letra que substituirá
	printf("Digite a letra que substituira: ");
	scanf(" %c", &L2);
	//Substituindo
	for(i=0;string[i] != '\0';i++){
		if(string[i] == L1){
			string[i] = L2;
		}
	}
	//Mostrando a nova string
	printf("Frase modificada: %s", string);
	
	return 0;
}
