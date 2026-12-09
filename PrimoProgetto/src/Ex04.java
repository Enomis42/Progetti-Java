
public class Ex04 {
//EX LAB 5
	static int loneSum(int a, int b, int c)
	{
		int sum = 0;
		int check = 0;
		if (a != b)
		{
			sum= a + b;
			if (a != c)
			{
				sum += c;
				check = 1;
			} else if (b!=c)
			{
				sum += c;
				check =1;
			}
			if (check == 1)
			{
				return sum;
			}
		}
		else if (a != c)
		{
			sum= a+c;
			if (c != b)
			{
				sum +=b;
			}
		}
		else if (b!=c)
		{
			sum= b+c;
		}
		
		return sum;
	}
	static int fixTeen(int a)
	{
		if (a!= 15 && a!= 16)
		{
			if (a>=13 && a<=19)
			{
				return 0;
			}
		}
		return a;
	}
	static int noTeenSum (int a, int b, int c) {
		return fixTeen(a) + fixTeen(b) + fixTeen(c);
	}
	static int round(int a)
	{
		int resto = a%10;
		if (resto >= 5)
		{
			resto = 10 -resto;
		a+=resto;
		}
		else a-= resto;
		return a;
	}
	static int roundSum(int a, int b, int c)
	{
		if (loneSum(a,b,c) != 0)
		{
		a = round(a);
		b = round(b);
		c = round(c);
		return a+b+c;
		} else return 0;
	}
	static int min(int a, int b, int c)
	{
		if (a<b & a<c)
			return a;
		else if (b<a & b<c)
			return b;
		else if (c<a & c<b)
			return c;
		return 0;
	}
	static int max(int a, int b, int c)
	{
		if (a>b & a>c)
			return a;
		else if (b>a & b>c)
			return b;
		else if (c>a & c>b)
			return c;
		return 0;
	}
	static int mid(int a, int b, int c)
	{
		if (max(a,b,c) == a)
		{
			if (min(a,b,c) == b)
				return c;
			else if (min(a,b,c) == c)
				return b;
		}
		else if (max(a,b,c) == b)
		{
			if (min(a,b,c) == a)
				return c;
			else if (min(a,b,c) == c)
				return a;
		}
		else if (max(a,b,c) == c)
		{
			if (min(a,b,c) == b)
				return a;
			else if (min(a,b,c) == a)
				return b;
		}
		// BASTAVA FARE LA SOMMA DI ABC e poi sottrarre il MAX e il MIN!
		return 0;
	}

	static boolean evenlySpaced(int a, int b, int c)
	{
		int max = max(a,b,c);
		int mid = mid(a,b,c);
		int min = min(a,b,c);
		max = max - mid;
		min = mid - min;
		if (max== min)
		{
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		//System.out.println("Il risultato della LONESUM È " +loneSum(1,2,3));
		//System.out.println("Il risultato della LONESUM È " +noTeenSum(1,2,18));
		//System.out.println("Il risultato della LONESUM È " +roundSum(12,13,14));
		System.out.println("Il risultato della EVENLYSPACED È "+evenlySpaced(4,6,3));
	}

}
