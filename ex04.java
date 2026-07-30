package revisão;

import java.util.Scanner;

public class ex04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int num;
		int count2;
		int count1;
		 
		System.out.println(" Digite um número:");
		  num = sc.nextInt();
		  
		  count2 = num - 1;
		  count1 = num + 1;
		  
		  System.out.println(" O seu sucessor é: " + count1);
		  System.out.println("O seu antecessor é: " + count2);
		  
		  
	}

}
