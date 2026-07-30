package revisão;

import java.util.Scanner;

public class ex05 { 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num;
		int count;
		int sal = 1621;
		
		 System.out.println("Digite seu salário:");
		 num = sc.nextInt();
		 
	     count = num/sal;
	     
	     System.out.println(" Seu salário equivale a: " + count + "salários minimos");
	}

}
