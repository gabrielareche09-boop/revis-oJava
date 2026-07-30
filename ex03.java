package revisão;
  
import java.util.Scanner;

public class ex03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		int num;
		int num1;
		int soma;
		int mult;
		
		System.out.println("Digite o valor de A:");
		num = sc.nextInt();
		
		System.out.println("Digite o valor de B:");
		num1 = sc.nextInt();
		
		soma = num + num1;
		mult = num * num1;
	
		
		if (num == num1) {
			System.out.println("A soma de A + B é" + soma);
		} else {
			System.out.println("A multiplicação de A e B é: " + mult );
		}
	}
	

}
