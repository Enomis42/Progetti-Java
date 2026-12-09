
public class Ex05 {
	public static int integerSquareRoot(int n) 
	{
		int x;
		for (int i = n; i!=0; i--)
		{
			x = i*i;
			if (x <= n)
			{
				return i;
			}
		}
		return 1;
	}
	public static int  FirstLastDigitSum(int n)
	{
		int x = n%10;
		while (n>=10)
		{
			n= n/10;
		}
		n+= x;
		return n;
	}
	public static int invertNumber(int n)
	{
		int x= n%10;
		int	resto =0;
		if (x>0)
		{
			n/=10;
			for (; n>0; n /=10)
			{
				resto = n%10;
				x= (x*10)+ resto;
			}
		}
		return x;
	}
	public static int harmonicSum(int x)
	{
		double i;
		double sum = 0;
		double tot = 0;
		for (i = 1; i < x; i++)
		{
			sum= sum + (1/i);
			tot = tot + sum;
			if ((int)tot >= x)
				return (int)i;
		}
		return (int)i;
	}
	public static long duplicateDigit(int n)
	{
		int x = 0;
		long res =0;
		int mult = 1;
		
		while (n>0)
		{
			x = n%10;
			n/=10;
			for (int i = 0; i < 2; i++)
			{
				res= res +(x*mult);
				mult*=10;
			}
		}
		return res;
	}
	
	public static void main(String[] args) 
	{
		System.out.println("IL RISULTATO DI SQRT: "+integerSquareRoot(17));
		System.out.println("IL RISULTATO DI FIRSTLAST: "+FirstLastDigitSum(15));
		System.out.println("IL RISULTATO DI INVERT: "+invertNumber(123));
		System.out.println("IL RISULTATO DI HARMONIC: "+harmonicSum(1000));
		System.out.println("IL RISULTATO DI DUPDIG: "+duplicateDigit(12));
	}
}
