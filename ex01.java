package revisão;

import java.util.Scanner;

public class ex01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num;
		int num1;
		int num2;
		int soma;
		
		System.out.println("Digite o valor de A:");
		num = sc.nextInt();
		System.out.println("Digite o valor de B:");
		num1 = sc.nextInt();
		System.out.println("Digite o valor de C:");
		num2 = sc.nextInt();
		 soma = num + num1;
		
		System.out.println("A soma de A+B é: " + soma);
		
		if (soma < num2) {
			System.out.println(" A soma de A+B é menor que C");
		} else {
			System.out.println(" A soma de A+B é maior que C");
		}
	}

}
