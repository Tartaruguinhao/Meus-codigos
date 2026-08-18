#include<stdio.h>
//Questão 6

//Função que preenche matriz
void preencheMatriz(int m, int n, float matriz[][n]){
	int i, j; //Contadores
	for(i=0;i<m;i++){ //Preencher a matriz
		for(j=0;j<n;j++){
			printf("Insira o elemento (%d,%d): ", i+1, j+1);
			scanf("%f", &matriz[i][j]);
		}
	}
}
//Função que soma as matrizes
void somaMatriz(int m, int n, float matriz1[][n], float matriz2[][n], float matriz3[][n]){
	int i, j;//Contadores
	for(i=0;i<m;i++){
		for(j=0;j<n;j++){
			matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
		}
	}
}
//Função que mostra a matriz
void mostramatriz(int m, int n, float matriz[][n]){
int i,j;
for (i=0;i<m;i++){
		for	(j=0;j<n;j++){
			printf("%.1f\t", matriz[i][j]);
		}
		printf("\n");
	}
}

int main(){
	//Pedir as linhas e colunas
	int m, n;
	printf("Entre com o numero de linhas: ");
	scanf("%d", &m);
	printf("Entre com o numero de colunas: ");
	scanf("%d", &n);
	//Declarando as matrizes
	float matriz1[m][n], matriz2[m][n], matriz3[m][n];
	//Pedindo ao usuário as matrizes 1 e 2
	preencheMatriz(m,n,matriz1);
	preencheMatriz(m,n,matriz2);
	//Somando as matrizes 1 e 2 gerando a 3
	somaMatriz(m,n,matriz1,matriz2,matriz3);
	//Mostrando o resultado
	mostramatriz(m,n,matriz3);
	
	return 0;
}
