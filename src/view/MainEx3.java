package view;
import java.util.Random;
import java.util.Scanner;
import controller.ClasseControllerEx3;

public class MainEx3 {

	public static void main(String[] args) {
		ClasseControllerEx3 cc3 = new ClasseControllerEx3();
		Scanner ler = new Scanner(System.in);
		Random r = new Random();
		
		System.out.print("Tam. do vetor: ");
		int tam = ler.nextInt();
		
		int Vetor[] = new int [tam];
		int tamVet = Vetor.length;
		
		int maior = 100;
		int menor = 1;
		
		int qtd = 0;
		
		for(int i = 0;i < tamVet; i++) {
			Vetor[i] = r.nextInt((maior - menor) + 1) + menor;
			System.out.println(Vetor[i]);
		}
		
		System.out.println("Quantidade de nº pares: "+cc3.FParVet(Vetor, tamVet-1, qtd));
		
		ler.close();
	}

}
