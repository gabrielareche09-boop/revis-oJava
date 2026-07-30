package revisão;

import java.util.Scanner;

public class ex15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 
		int num;
		int num1;
		int num2;
		
		System.out.println("Digite o lado do triangulo: ");
		num = sc.nextInt();
		System.out.println("Digite o outro lado do triangulo: ");
		num1 = sc.nextInt();
		System.out.println("Digite o outro lado do triangulo: ");
		num2 = sc.nextInt();
		
		if (num == num1 && num1 == num2) {
			System.out.println("triângulo equilatero");
		} else if (num !=num1 && num1!=num2 && num1!=num2) {
			System.out.println("triângulo escaleno");
		} else {
			System.out.println("triângulo equilatero");
		}
	}

}
