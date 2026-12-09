package compito;

public class Diagonali {

// Consegna Standard/Ridotta (obbligatoria)
	public static byte[][] generaMatrice(byte[] arr) {
		int max = arr[0];
		int	sum = arr[0];
		int j = 0;
		int	k = 0;
		for (int i = 1;arr.length > i; i++)
		{
			sum += arr[i];
			if (max < arr[i])
			{
				max = arr[i];
			}
		}
		byte[][] r = new byte[max][sum];
		for (int x = 0; x < arr.length; x++)
		{
			k = arr[x] + j - 1;
			for (int i = 0; i < arr[x]; i++)
			{
				if (j < sum)
				{
					r[i][j] = arr[x];
					j++;
				}
				if (k >= 0 && arr[x] != 1 && arr[x] > i)
				{
					r[i][k] = arr[x];
					k--;
				}
				if (arr[x] == 1)
					i = max - 1;
			}
		}
		return r;

	}

// Consegna Extra (facoltativa)
	public static byte[] riduciMatrice(byte[][] M) {

		byte tmp = M[0][0];
		int cnt = 1;
		int x = 1;
		for (int i = M[0][0]; i < M[0].length;)
		{
				i+= M[0][i];
				cnt++;
		}
		byte [] r = new byte[cnt];
		r[0] = M[0][0];
		tmp = M[0][0]; 
		for (int j = tmp; j < M[0].length;)
		{
			tmp = M[0][j];
			r[x] = tmp;
			j+= tmp;
			x++;
		}
		return r;
	}
	
	public static void main(String[] args)
	{
		byte [] M = {1, 3, 4, 2};
		byte [][] x = new byte[4][10];
		x =	generaMatrice(M);
		for(int i = 0; i < x.length; i++)
		{
			for(int j = 0; j < x[0].length; j++)
			{
				System.out.printf(" %d ", x[i][j]);
			}
			System.out.printf("\n");
		}
		M = riduciMatrice(x);
		for(int j = 0; j < M.length; j++)
		{
			System.out.printf("\n");
			System.out.printf(" %d ", M[j]);
		}
		
		}
	}