package revisão;

import java.util.Scanner;

public class ex06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num;
		double count;
		double num1;
		
		System.out.println("Digite um número: ");
		 num = sc.nextInt();
		 
		 count = num * 0.05;
		 num1 = num - count;
		 
		System.out.println("O valor com desconto é: " + num1);
	}

}
