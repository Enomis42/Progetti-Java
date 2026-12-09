public class Ex02 {
//LAB 04
	static void ciao() 
	{
		System.out.println("ciao");
	}
	
	public static boolean isSum(int a, int b, int c)	{
		boolean x;
		x = (a+b == c) ||(a+c == b) || (b+c == a);
		return x;
	}
	public static boolean lastDigit(int a,int b,int c) {
		boolean x;
		x = (a>0) && (b>0) && (c>0) && (a %10 == b%10) | (a%10 == c%10) | (b%10==c%10);
		return x;
	}
	public static boolean Order(int a, int b, int c, boolean noA) {
		boolean x;
		x = (a<b)&& (b<c);
		if (noA)
			x = (b<c);
		return x;
	}
	public static boolean range(int n, int l, int r, boolean o) {
	boolean x;
	if (o == false)
		x = (n>l)&&(n<r);
	else
		x = (n>r)||(n<l);
	return x;
	}
	public static boolean Six(int a, int b)
	{
		boolean x;
		x=(a+b == 6) | (a-b == 6) | (b-a == 6) | (a == 6) | (b==6);
		return x;
	}
	static int SommaNumeri( int n) {
		return n*(n+1)/2;
	}	
	public static void main(String[] args) {
		
		System.out.println("il risultato IS SUM è "+isSum(3,1,2));
		System.out.println("il risultato LASTDIGIT è "+lastDigit(23, 19, 10));
		System.out.println("il risultato ORDER è "+Order(1,1,2,true));
		System.out.println("il risultato RANGE è "+range(11,1,10,true));
		System.out.println("il risultato SIX è "+Six(7,1));
		ciao();
		System.out.println(SommaNumeri(2));
	}
	//TUTTI I METODI HANNO STATIC PERCHE IL MAIN È STATIC!!
	
	
	
}