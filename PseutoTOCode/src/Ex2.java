import java.util.Scanner;

public class Ex2{
	public static void main(String[] args)
	{
		int[] a1 = new int[3];
		int[] a2 = new int[3];
		System.out.println("Sono lo stesso array?"+(a1 ==a2));
		
		int[] a = new int[3];
		a[0] = 1;
		a[1] = 2;
		a[2] = 3; //  in maniere più compatta: a = {1,2,3};
		int[] b = new int[3];
		b = a;
		b[0] = 99;
		System.out.println(a[0]); // 99 è cambiato anche in A, perche non condividono valori ora ma INDIRIZZI!
		
		int[] copia = new int[a.length];
		for(int i = 0; i < a.length - 1; i++)
		{
			copia[i] = a[i];
		}
		copia[0] = 7;
		System.out.println(a[0]); // IL numero è ancora 99, i due array a e copia sono Indipendenti!
	}
}