package revisão;

import java.util.Scanner;

public class ex02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Digite um número:");
		num = sc.nextInt();
		
		if (num % 2 == 0) {
			System.out.println(" O número é par");
		} else {
			System.out.println("o número é impar");
		} if (num > 0) {
			System.out.println("O número é positivo");
		} else {
			System.out.println("O número é negativo");
		}

	}

}
