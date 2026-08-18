#include<stdio.h>
//Questão 4

//Função que preenche matriz de inteiros
void preencheMatriz(int n, int m, int matriz[][m]){
	int i, j; //Contadores
	for(i=0;i<n;i++){ //Preencher a matriz
		for(j=0;j<m;j++){
			printf("Insira o elemento (%d,%d): ", i+1, j+1);
			scanf("%d", &matriz[i][j]);
		}
	}
}
//Função que retorna a soma dos positivos
int retornapositivos(int n, int m, int matriz[][m]){
	int i, j, somap = 0; //Contadores e variável da soma positivos
	for(i=0;i<n;i++){
		for(j=0;j<m;j++){
			if(matriz[i][j]>0){
				somap += matriz[i][j];
			}
		}
	} return somap;
}
//Função que retorna a soma dos negativos
int retornanegativos(int n, int m, int matriz[][m]){
	int i, j, soman = 0; //Contadores e variável da soma negativos
	for(i=0;i<n;i++){
		for(j=0;j<m;j++){
			if(matriz[i][j]<0){
				soman += matriz[i][j];
			}
		}
	} return soman;
}

int main(){
	//Pedir as linhas e colunas
	int n, m;
	printf("Entre com o numero de linhas: ");
	scanf("%d", &n);
	printf("Entre com o numero de colunas: ");
	scanf("%d", &m);
	int matriz[n][m];
	preencheMatriz(n, m, matriz);
	printf("A soma dos positivos eh: %d\n", retornapositivos(n,m,matriz));
	printf("A soma dos negativos eh: %d", retornanegativos(n,m,matriz));
	
	return 0;
}
