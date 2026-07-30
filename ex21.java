package revisão;

import java.util.Scanner;

public class ex21 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double valorHora, salarioBruto, desconto, salarioLiquido;
        double aliquota, parcelaDeduzir;
        int numAulas;

        System.out.print("Digite o valor da hora-aula: ");
        valorHora = sc.nextDouble();

        System.out.print("Digite o número de aulas no mês: ");
        numAulas = sc.nextInt();

       salarioBruto = valorHora * numAulas;

       if (salarioBruto <= 1621.00) {
            aliquota = 0.075;
            parcelaDeduzir = 0.00;
        } else if (salarioBruto <= 2902.84) {
            aliquota = 0.09;
            parcelaDeduzir = 24.32;
        } else if (salarioBruto <= 4354.27) {
            aliquota = 0.12;
            parcelaDeduzir = 111.40;
        } else {
            aliquota = 0.14;
            parcelaDeduzir = 198.49;
        }

        
        desconto = (salarioBruto * aliquota) - parcelaDeduzir;
        salarioLiquido = salarioBruto - desconto;

    
        System.out.printf("O Salário Líquido é:", salarioLiquido);
	}
}
