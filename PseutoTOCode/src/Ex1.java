import java.util.Scanner;

public class Ex1
{
	public static void main(String[] args) //Formula standar a cui bisogna attenerci!
	{
		Scanner Input = new Scanner(System.in);
		int[] voti = new int[5];
		for (int i = 0; i < 5; i++) 
		{
			int n = Input.nextInt();
			voti[i] = n;
		}
		System.out.println("Il primo voto è: "+voti[0]);
		System.out.println("L'ultimo elemento è:"+voti[voti.length -1]);
		System.out.println("L'ultimo elemento è:"+voti[voti.length]);
		voti[2] = 29;
		int[] creato = new int[3];
		System.out.println("Il primo voto di creato è: "+creato[0]);
		//I voti arrivano a indice 4 non a 5! direbbe Array OutOfBounds
	}
}