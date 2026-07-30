package revisão;

import java.util.Scanner;

public class ex20 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 int a, b, count, count2;
		 
		 System.out.println("Digite o valor de A: ");
		 a = sc.nextInt();
		 System.out.println("|Digite o valor de B: ");
		 b = sc.nextInt();
		 
		 count = a/b; 
		 count2 = a%b;
		 
		 System.out.println("O quociente é: " + count);
		 System.out.println("O resto da divisão é: " + count2);
	}

}
