package controller;

public class ClasseControllerEx3 {

	public ClasseControllerEx3() {
		super();
	}
	
	public int FParVet(int Vet[], int tam, int qtd){
		if(tam == 0) {
			return qtd;
		}
		else {
			if(Vet[tam] % 2 == 0) {
				qtd=(qtd+1);
			}
			return FParVet(Vet, (tam-1), qtd);
		}
		
	}

}
