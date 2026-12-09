package compito;

public class Accoppiata {

	public static boolean accoppiata(char[] A) {
		char temp = A[0];
		final int i = 1;
		if (A.length <= 1)
		{
			return false;
		}
		if (i == 0)
		{
			for(A[i] != temp, i++)
			{
				
			}
		}		
		return true;
	}
	
	
	/*public static boolean accoppiata(char[] A) {
		char temp = A[0];
		int	i = 1;
		int	j = 0;
		boolean check = true;
		int a = A.length;
		if (A.length <= 1)
			return false;
		while(A[i] != temp && i < A.length)
		{
			i++;
			if (i == A.length)
				return false;
		}
		int len = A.length - i;
		while (j < (len))
		{
			if (A[i] != temp)
			{
				check = false;
			}
			j++;
			if (i < A.length)
			{
				i++;
			}
			temp = A[j];
		}
		return check;
	}*/
	public static void main(String [] args)
	{
		char[] x = new char[]{'m','m','m','x'};
		System.out.printf("%b", accoppiata(x));
	}
}
