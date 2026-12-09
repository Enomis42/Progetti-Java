package compito;

import org.junit.Assert;

public class DecomprimiRLE {


	static int calcolo(int[] x)
	{
		int l = 0;
		for (int i = 1; i<x.length; i+=2)
		{
				l+= x[i];
		}
		return l;
	}
	
	static int[] decomprimiRLE (int[] x) {
		
		int l=calcolo(x);
		int v = 0; 
		int j = 0;
		int[] y= new int[l];
		
		for (int i=1; i<x.length;i+=2)
	      {
			v=x[i];
			  while (v>0)
			 {
			 	y[j] = x[i-1];
			 	j++;
			 	v--;
			 }
	      }
		return y;
			  
			 
	    	  /*if(x[i-1] == 0)
	    	  {
	    		  v=x[i];
	    		  while (v>0)
	    		  {
	    			y[j] = 0;
	    			j++;
	    			v--;
	    		  }
	    	  }
	    	  else if(x[i-1] == 1)
	    	  {
	    		  v=x[i];
	    		  while (v>0)
	    		  {
	    			y[j] = 1;
	    			j++;
	    			v--;
	    		  }
	    	  } 
	      }
			return y;*/
	}
	public static void main(String[] args)
	{
		int[] input = new int[]{0,3,1,2,0,5,1,3,0,1};
		int[] output = new int[14];
		output=decomprimiRLE(input);
		for(int i=0; i<output.length;i++)
		{
		System.out.println("Ris "+i+" è "+output[i]);
		}
	} 
}
