#include<stdio.h>
//Questão 7

//Função que preenche matriz
void preencheMatriz(int n, int matrizM[n][n]){
	int i, j; //Contadores
	for(i=0;i<n;i++){ //Preencher a matrizM (NxN)
		for(j=0;j<n;j++){
			printf("Insira o elemento (%d,%d): ", i+1, j+1);
			scanf("%d", &matrizM[i][j]);
		}
	}
}

//Função que mostra a matriz
void mostraMatriz(int n, int matrizM[n][n]){
int i,j;//Contadores
for (i=0;i<n;i++){//Mostrar a matrizM
		for	(j=0;j<n;j++){
			printf("%d\t", matrizM[i][j]);
		}
		printf("\n");
	}
}

//Função que verifica se a matrizM é um quadrado mágico
int verificaMatriz(int n, int matrizM[n][n]){
	int somainicial = 0; //Soma da primeira linha para servir de referência as outras somas
	int j;
	for(j=0;j<n;j++){
		somainicial += matrizM[0][j];
	}
	
	int magico = 1; //Enquanto "magico = 1" o quadrado é magico
	int i;
	
	//Verificar a soma das linhas
	for(i=1;i<n;i++){ //i = 1 pois a linha i = 0 já foi verificada na somainicial
		int somalinha = 0; //Soma de cada linha, dentro do for para que o valor não some infinitamente
		for(j=0;j<n;j++){
			somalinha += matrizM[i][j];
		}
		if(somalinha != somainicial){
			magico = 0;//Quando "magico = 0" o quadrado não é mágico e o programa para de verificar a matrizM
			break; //Parar
		}
	}
	
	if(magico == 1){ //Se o quadrado for magico após a soma das linhas, verificar a soma das colunas
	for(j=0;j<n;j++){
		int somacoluna = 0;//Soma de cada coluna
		for(i=0;i<n;i++){
			somacoluna += matrizM[i][j];
		}
		if(somacoluna != somainicial){//Quando a soma de uma coluna não for igual a de outra, o quadrado não é mágico
			magico = 0;
			break;
		}
	}
	}
	return magico;
}

//Função que diz o resultado
void resultado(int magico){
	if(magico == 1){
		printf("O quadrado eh magico!");
	}else{
		printf("O quadrado nao eh magico!");
	}
}

int main(){
    //Variáveis para decidir se é um quadrado magico e tamanho da matriz
	int magico, n;
	printf("Entre com o tamanho da matriz (NxN): ");
	scanf("%d", &n);
    //Variável da matriz do quadrado mágico
	int matrizM[n][n];
    //Pedir ao usuário que preencha a matriz
	preencheMatriz(n,matrizM);
    //Mostrar ao usuário como ficou a matriz
	mostraMatriz(n,matrizM);
    //Definir se é um quadrado mágico ou não
	magico = verificaMatriz(n,matrizM);
	//Dizer se é um quadrado mágico ou não
	resultado(magico);
	
	
	return 0;
}
