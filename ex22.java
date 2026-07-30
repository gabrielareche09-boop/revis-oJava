package revisão;

import java.util.Scanner;

public class ex22 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int tempo, velocidade, count1, count2;
		
		System.out.println("Digite o tempo da viagem: ");
		tempo = sc.nextInt();
		System.out.println("Digite a velocidade da viagem: ");
		velocidade = sc.nextInt();
		
		count1 = tempo * velocidade;
		count2 = count1/ 12;
		
		System.out.println("Tempo: "+ tempo + "Velocidade: "+ velocidade + "Distancia" + count1 + "Combustivel: " + count2);
	}

}
