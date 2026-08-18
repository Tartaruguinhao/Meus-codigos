#include<stdio.h>
//Questão 3

//Função que pede o tamanho para os vetores
int tamanhovetores(){
	int n;
	printf("Insira um tamanho para os vetores: ");
	scanf("%d", &n);
	return n;	
}
//Função que lê 2 vetores
void lervetores(float vetor1[], float vetor2[], int n){
	int i;//contador
	for(i=0;i<n;i++){
		printf("Digite o valor do elemento %d do primeiro vetor: ", i+1);
		scanf("%f",&vetor1[i]);
	}
	int j;//contador
	for(j=0;j<n;j++){
		printf("Digite o valor do elemento %d do segundo vetor: ", j+1);
		scanf("%f",&vetor2[j]);
	}
}
//Função que verifica a interseção dos 2 vetores
int intersecao(float vetor1[], float vetor2[], float vetor3[], int n){	
    int k = 0, i, j, m; //k é a quantia de elementos em 3, i, j e m são contadores
    for (i=0;i<n;i++) {
        int jaExiste = 0;
        for (m=0;m<k;m++) { //Para cada posição verificar se o elemento já existe em 3
            if (vetor1[i] == vetor3[m]) {
                jaExiste = 1; // Se já existir não repetir o número
                break;
            }
        }
        
        if (jaExiste==0) { //Sempre que o elemento não já existir em 3, verifica se é comum entre 1 e 2
            for (j=0;j<n;j++) {
                if (vetor1[i] == vetor2[j]) { 
                    vetor3[k] = vetor1[i]; //Definir elemento comum em 3
                    k++; // Tamanho do Vetor 3
                    break;
                }
            }
        }
    }
    return k; // Definir o tamanho do Vetor 3	
}

void imprimirvetor(float vetor3[], int n){
	int i;
	for(i=0;i<n;i++){
		printf("%.2f ",vetor3[i]);
	}
}

int main(){
	int n, k;//Tamanhos dos vetores 1, 2 e 3
	n = tamanhovetores(); //Tamanho 1 e 2
	//Definindo os vetores
	float vetor1[n], vetor2[n], vetor3[n];
	//Lendo os vetores 1 e 2
	lervetores(vetor1,vetor2, n);
	
	k = intersecao(vetor1,vetor2,vetor3,n); //Tamanho 3
	//Mostrando os 2 vetores
	printf("Vetor 1:\n");
	imprimirvetor(vetor1,n);
	printf("\n");
	printf("Vetor 2:\n");
	imprimirvetor(vetor2,n);
	printf("\n");
	//Mostrando a interseção
	printf("Vetor 3:\n");
	imprimirvetor(vetor3,k);
}

