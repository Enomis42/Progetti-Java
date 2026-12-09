import java.util.Arrays;
public class Ex06 {

	public static int scalarProduct(int[] a, int[] b)
	{
		int sum = 0;
		for (int i = 0; i< a.length; i++)
		{
			sum = sum + (a[i] * b[i]);
		}
		return sum;
	}
	public static int[] arraySum(int[] a, int[] b)
	{
		int[] c = new int[a.length];
		for (int i = 0; i<a.length; i++)
			c[i] = a[i] + b[i];
		return c;
	}
	public static long decimal(int[] a)
	{
		long d = 0;
		int pow = 1;
		for (int i=a.length -1;i>=0;i--)
		{
			d+= a[i]*pow;
			pow*=2;
		}
		return d;
	}
	public static char[] upperCase(char[] a)
	{
		for (int i = 0; i<a.length; i++)
		{
			if (a[i]>='a'& a[i]<='z')
				a[i] = (char)(a[i] - 32);
		}
		return a;
	}
	public static boolean palindrome(int[] a)
	{
		int l = a.length -1;
		for (int i =0; i<a.length;i++)
		{
			if(a[i] != a[l])
				return false;
			l--;
		}
		return true;
	}
	public static void main(String[] args) {
		System.out.println("Ris di scalar: "+scalarProduct(new int[] {1,2,3},new int[] {1,1,1}));
		System.out.println("Ris di Sum: "+(Arrays.toString(arraySum(new int[] {1,1,1},new int[] {1,1,1}))));
		System.out.println("Ris di scalar: "+decimal(new int[] {0,1,1,1}));
		System.out.println("Ris di scalar: "+Arrays.toString(upperCase(new char[] {'r','o','m','a'})));
		System.out.println("Ris di scalar: "+palindrome(new int[] {1,2,0,2,1}));
	}

}
