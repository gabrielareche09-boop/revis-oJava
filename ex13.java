package revisão;

import java.util.Scanner;

public class ex13 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num;
		String name;
		
		System.out.println("Digite seu nome: ");
		name = sc.nextLine();
		System.out.println("Digite sua idade:");
		num = sc.nextInt();
	      
		if (num >= 18) {
			System.out.println("Você é maior de idade " + name);
		} else {
			System.out.println("Você é menor de idade " + name);
		}
	}
	

}
