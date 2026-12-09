/*import java.util.Scanner;
public class Ex07ricorr {
static int inputNumero(int l, int r)
{
	Scanner scanner = new Scanner(System.in);
	System.out.print("Numero("+ 1 +"-"+ r +"): ");
	int n=scanner.nextInt();
	
	while((n<1) || (n>r))
{
		System.out.print("Numero ("+ 1 +"-"+ r +"): ");
}
	return n;
}

static int res(int n)
{
	int temp=n;
	int sum=0;
	while(temp>0)
	{
		sum+=(temp%10);
		temp/=10;
	}
	if (sum >10)
		return res(sum);
	else
		return sum;
}	





//N INTERI POSITIVI CON L NON NON MAGGIORE DI R
//POST RETURN È INCLUSO TRA L,R
	public static void main(String[] args) {
		System.out.print("IL NUMERO DEL DESTINOOO!1!11! "+res(03012000)); //LO PRENDE COME OTTALE SE INIZIA CON O (OxO...)
	}
	 
}
*/