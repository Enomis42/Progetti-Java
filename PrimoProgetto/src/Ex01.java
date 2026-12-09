
public class Ex01 {

	public static void main(String[] args) {
		/*
		 * non funziona perche non converte correttamente il tipo!
		byte x = 2;
		byte y = 7;
		byte z = 12;
		byte w = x*y*z;
		System.out.println(+w+);
		*/
		/*
		 * 1 NON È BYTE MA INT!
		byte x = 2;
		byte y = 7;
		byte c = x+1; 
		*/
		//long millis = System.currentTimeMillis(); è il tempo da oggi al 1970
		
		//int[] a1= {0, 0, 0};
		//int[] a2= {0, 0, 0};
		
		// && || !=
		
		/*boolean arrayUguali =
				(a1[0] == a2[0])
				&& (a1[1] == a2[1])
				&& (a1[2] == a2[2]);
		System.out.println(arrayUguali);
		
		
		IMPORTANTE ^ hat, è una DISGIUNZIONE ESCLUSIVA! è uno XOR,
		vero solo se i due operandi sono diversi (0, 1 o 1 e 0)
		MA 2^3 non è due alla terza ma uno XOR!
		*/
		// OR E AND SONO OPERATORI PIGRI, quindi fa meno lavoro => si valuta la prima espressione con un AND e poi se è falsa fa solo quella!
		//MA COSI VUOL DIRE CHE NON EFFETTUA LA CASISTICA! quindi si fa | non ||. l' OR | è meglio perchè esegue tutte le condizioni, ma impiega più risorse
		//stessa cosa per && e &.
		/*
		 * se fai (r==4) & (r++ == 7) fa prima i controlli (se r = a 5), e torna falso e falso, MA FA ALLA FINE FA r++
		 * quindi r = 6!!
		int	r = 5;
		int	c=7;
		char dam[][]; SLIDE 10-13 delle BOOLEANE!
		boolean x = (c >0 && dam[r-1][c-1] == " ")|(c < 7 && dam[r-1][c+1] == "");
		*/
	}

}
