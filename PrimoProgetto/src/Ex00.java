
public class Ex00 {

	public static void main(String[] args) {
		
		/*double f = 4.35;
		double ris = 100*f;
		int	c = (int)(f*100);
		
		System.out.println("f=" +c);
		System.out.println("f=" +ris);*/
		/*
 		double piede = 10;
 		double metri = piede*(0.305);
 		
		
		System.out.println(metri+" in piedi:"+piede);
		*/
		int x = 123;
		int	somma = 0;
		int resto = 0;
		while (x>0)
		{
			resto = x%10;
			x = x/10;
			somma = somma + resto;
		}
		
		System.out.println(somma);
		
		
		
	}

}
