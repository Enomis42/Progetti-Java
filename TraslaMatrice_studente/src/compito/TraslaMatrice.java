package compito;

public class TraslaMatrice {

	// CONSEGNA OBBLIGATORIA
	static int[][] scorrimentoRighe(int[][] M) {

		int k;
		for(int i=0; i<M.length;i++)
		{
			if(i%2!=0)
			{
				for(int j=0; j < M[0].length - 1;j++) // BCDA BCDA
				{
						k = M[i][j];
						M[i][j]=M[i][j+1];
						M[i][j+1]=k;
				}
			}
			else if (i%2==0)
 			{
				for(int j = M[0].length - 1; j>0;j--)
				{
					k=M[i][j];
					M[i][j]=M[i][j-1];
					M[i][j-1]=k;
				}
			}
			
		}
		return M;
	}
	
	// CONSEGNA EXTRA (FACOLTATIVA)
	static int[][] scorrimentoRigheNposizioni (int [][] M, short p) {
						while (p > 0)
						{
						M = scorrimentoRighe(M);
						p--;
						}
				return M;
	}
	public static void main(String[] args)
	{
		short x = 1;
		int[][] M = {{1, 2, 3, 4, 5, 6, 7},
		   	     {8, 9, 10,11,12,13,14}};
		M =	scorrimentoRigheNposizioni(M, x);
		for(int i = 0; i < M.length; i++)
		{
			for(int j = 0; j < M[0].length; j++)
			{
				System.out.printf(" %d ", M[i][j]);
			}
			System.out.printf("\n");
		}
	}
	
}
