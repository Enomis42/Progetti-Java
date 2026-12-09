package compito;

import org.junit.Assert;
import org.junit.Test;


// Serie di test aggiuntivi non inclusi volutamente fra i test 
// consegnati agli studenti per il compito. Obiettivo: senza 
// l'ausilio di test mirati, verificare la gestione corretta dei 
// casi in cui il numero generato  (senza o con overflow) non sia 
// rappresentabile con un int ma solo con un long.
public class InteroRipetiCifre_TEST_AGGIUNTIVI {

	// Serie di test aggiuntivi SENZA overflow
	
	@Test
	public void testAggiuntivo01() {
		
		int n=111555;
		long ris = 111555555555555555L;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void testAggiuntivo02() {
		
		int n=1111555;
		long ris = 1111555555555555555L;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void testAggiuntivo03() {
		
		int n=1555111;
		long ris = 1555555555555555111L;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void testAggiuntivo04() {
		
		int n=5553;
		long ris = 555555555555555333L;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}

	@Test
	public void testAggiuntivo05() {
		
		int n=99;
		long ris = 999999999999999999L;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void testAggiuntivo06() {
		
		int n=1111111119;
		long ris = 111111111999999999L;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void testAggiuntivo07() {
		
		int n=2111111119;
		long ris = 2211111111999999999L;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}

	// Serie di test aggiuntivi CON overflow
	
	@Test
	public void testAggiuntivo08() {
		
		int n=11111555;
		long ris = -1;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}

	@Test
	public void testAggiuntivo09() {
		
		int n=221121119;
		long ris = -1;
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
}
	