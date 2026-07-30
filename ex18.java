package revisão;

import java.util.Scanner;

public class ex18 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 
		int num; 
		
		 System.out.println("Digite um número: ");
		 num = sc.nextInt();
		 
		 System.out.println("\nTabuada do " + num + ":");

	        for (int i = 1; i <= 10; i++) {
	        	System.out.println( num + " x " + i + " = " + (num* i));
	        	
	        }
	           
		 
}
		

}
