package revisão; 

import java.util.Scanner;

public class ex09 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num;
		int num1;
		int count;
		
		System.out.println("Digite o seu peso:");
		 num = sc.nextInt();
		System.out.println("Digite sua altura:");
		 num1 = sc.nextInt();
		 
		 count = num / num1 * num1;
		 
		 if (count < 18.5) {
			 System.out.println("Abaixo do peso");
		 } else if (count > 18.6 && count < 24.9) {
			 System.out.println("Peso ideal");
		 } else if (count > 25 && count < 29.9) {
			 System.out.println("Levemente acima do peso");
		 } else if ( count > 30 && count < 34.9) {
			 System.out.println("Obesidade grau I");
		 } else if (count > 35 && count < 39.9) {
			 System.out.println("Obesidade grau II (severa)");
		 } else if (count >= 40 ) {
			 System.out.println("Obesidade grau III (mórbida)");
		 }
	}
}
