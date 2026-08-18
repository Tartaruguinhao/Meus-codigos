#include<stdio.h>
#include<string.h>
 
//Questão 8
 
//Função que lê e retorna o número de corredores
int numero(){
    int n;
    do{
    printf("Insira o numero de corredores dentro do intervalo [2,20]: ");
    scanf("%d", &n);
    getchar();
    }while(n < 2 || n > 20);//Não aceitar números menores que 2 e maiores que 20
    
    return n;
}
 
//Função que lê os nomes dos corredores
void nomes(char corredores[][50], int n){
    int i;
    for(i=0;i<n;i++){
        printf("Digite o nome do corredor %d: ", i+1);
        scanf(" %[^\n]", corredores[i]);
    }
}
 
//Função que lê os tempos dos corredores
void tempos(float tempo[][3], int n){//3 é o maximo de tentativas
    int i,j;
    for(i=0;i<n;i++){
      for(j=0;j<3;j++){
        printf("Digite o tempo %d do corredor %d: ",j+1, i+1);
        scanf("%f", &tempo[i][j]);
        }
    }
}
 
//Função que pede um tempo limite
float lerlimite(){
    float limite;
    printf("Digite o tempo limite: ");
    scanf("%f", &limite);
    getchar(); //Limpar o buffer do teclado
    return limite;
}
 
//Função que calcula o melhor tempo de cada corredor
float melhor(float tempo[], int tentativas){
    float melhor = tempo[0];
    int i;
    for(i=1;i<tentativas;i++){
        if(tempo[i] < melhor){
            melhor = tempo[i];
        }
    }
    return melhor;
}
 
//Função que mostra os vencedores
void vencedores(float tempo[][3], char corredores[][50], int n, float limite){
    int classificados = 0; //Se continuar 0, nenhum atleta foi classificado
    printf("Lista de classificados com tempo limite %.3f segundos.\n", limite);
    int i, j;
    for(i=0;i<n;i++){
        float menor = tempo[i][0];
        for(j=1;j<3;j++){
            if(tempo[i][j] < menor){ //Menor tempo do atleta
                menor = tempo[i][j];
            }
        }
        if(menor <= limite){ //Se o tempo de corrida de um atleta for menor que o tempo limite considerar que alguem foi classificado
            printf("%s com o tempo de %.3f segundos.\n", corredores[i], menor);
            classificados++;
        }
    }
 
    if(classificados == 0){
        printf("Nenhum atleta foi classificado.\n");
    }
}
 
int main(){
	//Variável do número de corredores
    int n = numero();
    //20 corredores com nome de até 50 caractéres
    char corredores[20][50];
    //20 corredores e 3 tentativas
    float tempo[20][3];
    //Variável do tempo limite para classificação
    float limite = lerlimite();
    
    //Pedir o nome de cada corredor
    nomes(corredores, n);
    //Pedir o tempo de cada corredor
    tempos(tempo, n);
    //Mostrar os vencedores caso haja algum
    vencedores(tempo, corredores, n, limite);
 
    return 0;
}
