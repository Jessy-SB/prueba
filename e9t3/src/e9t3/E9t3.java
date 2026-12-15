package e9t3;

import java.util.Scanner;

public class E9t3 {
	
public static void main(String[] args) {
		
		int num1;
		int num2;
		Scanner s=new Scanner(System.in);
		
		System.out.print("Introduce Número 1: ");
		num1= s.nextInt();

		System.out.print("Introduce Número 2: ");
		num2= s.nextInt();
		
		System.out.print("Suma entre los números introducidos: ");
		int suma= num1+num2;
		System.out.println(suma);
		
		System.out.print("Resta entre los números introducidos: ");
		int resta= num1-num2;
		System.out.println(resta);
		
		System.out.print("Multiplicación entre los números introducidos: ");
		int multiplicacion= num1*num2;
		System.out.println(multiplicacion);
		
		System.out.print("División entre los números introducidos: ");
		int division= num1/num2;
		System.out.println(division);
		
		System.out.print("Resto de la división entre los números introducidos: ");
		int resto= num1%num2;
		System.out.println(resto);

	}
}