package e9t3;

import java.util.Scanner;

public class E9t3 {
	
public static void main(String[] args) {
		
		int n1;
		int n2;
		Scanner s=new Scanner(System.in);
		
		System.out.print("Introduce Número 1: ");
		n1= s.nextInt();

		System.out.print("Introduce Número 2: ");
		n2= s.nextInt();
		
		System.out.print("Suma entre los números introducidos: ");
		int suma= n1+n2;
		System.out.println(suma);
		
		System.out.print("Resta entre los números introducidos: ");
		int resta= n1-n2;
		System.out.println(resta);
		
		System.out.print("Multiplicación entre los números introducidos: ");
		int multiplicacion= n1*n2;
		System.out.println(multiplicacion);
		
		System.out.print("División entre los números introducidos: ");
		int division= n1/n2;
		System.out.println(division);
		
		System.out.print("Resto de la división entre los números introducidos: ");
		int resto= n1%n2;
		System.out.println(resto);

	}
}
