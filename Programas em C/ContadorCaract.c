#include<stdio.h>
#include<string.h>

//Questão 1

#define MAX 1000 //Máximo de caractéres para a string

//Função para ler a frase
void lerfrase(char frase[]){
	printf("Digite uma frase: ");
	scanf("%[^\n]", frase);
	fflush(stdin); //limpar o buffer
}
//Função para contar os caracteres que são espaços em branco
int contarespacos(char frase[]){
	int i, contador = 0;
	for(i=0;frase[i] != '\0' ;i++){
		if(frase[i] == ' '){
			contador++;
		}
	}
	return contador;
}
//Função para mostrar o resultado
void resultado(int espacos){
	printf("A frase contem %d espacos em branco", espacos);
}

int main(){
	char frase[MAX]; //Vetor para a frase
	
	lerfrase(frase);
	
	int espacos = contarespacos(frase);
	
	resultado(espacos);
	
	
	return 0;
}
