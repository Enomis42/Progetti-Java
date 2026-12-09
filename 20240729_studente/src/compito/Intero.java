package compito;

public class Intero {


// Consegna Standard (o Ridotta)
	public static int inverti(int n, byte k) {
		long div = (long)Math.pow(10, k);
		long	m = 0;
		long mult = 1;
		long comb;
		long	inverso = 0;
		while (n > 0)
		{
			comb = n % div;
			inverso = 0;
			for(int i = 0; i<k; i++)
			{
				inverso = inverso * 10 + (comb % 10);
				comb /= 10;
			}
			m += inverso * mult;
			n /= div;
			mult *= div;	
		}
		
		return (int)m;
	}

// Consegna Extra.
	public static boolean collegati(int n, int m, byte k) {

		return false;

	}
	public static void main(String args[]) {
		byte x = 4;
		System.out.printf(" %d ", inverti(123, x));
	}
	
}
