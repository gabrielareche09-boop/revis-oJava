package revisão;

import java.util.Scanner;

public class Ex10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		int num1;
		int num2;
		int count;
		int count1;
		
		System.out.println("Digite sua primeira nota");
		num = sc.nextInt();
		System.out.println("Digite sua segunda nota");
		num1 = sc.nextInt();
		System.out.println("Digite sua terceira nota");
		num2 = sc.nextInt();
		
		count = num + num1 + num2;
		count1 = count / 3;
		
		System.out.println("A média das notas é: " + count1);
	}

}
