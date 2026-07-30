package revisão;

import java.util.Scanner;

public class ex16 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 int num;
		 int count;
		 
		 System.out.println("Digite a temperatura em Fahrenheit: ");
		 num = sc.nextInt();
		 
		 count = (5 * ( num -32) / 9);
		 
		 System.err.println("A temperatura em graus Celsius é: " + count);
	}

}
