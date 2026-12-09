package compito;

public class Serpentina {

	static int[] visitaSerpentina(int[][] M) {
		int j =0; 
		int i =0; 
		int[] res= new int[M[0].length];
			while(i < M.length)
			{
				res[j]= M[i][j];
				i++;
				j++;
			}
			i--;
			while(i>0 && j<M[0].length)
			{
				i--;
				res[j]=M[i][j];
				j++;
			}
			return res;
		}
		
		

public static void main(String[] args)
{
	
	int[][] M = {{1, 2, 3, 4, 5, 6, 7},
	   	     {8, 9, 10,11,12,13,14},
		     {15,16,17,18,19,20,21},
		     {22,23,24,25,26,27,28}};
	int[] serpentina = new int[7];
	serpentina = visitaSerpentina(M);
	for(int i=0; i<serpentina.length;i++)
	{
	System.out.println("Ris "+i+" è "+serpentina[i]);
	}
} 
}
