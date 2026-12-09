package compito;

import org.junit.Assert;
import org.junit.Test;

public class PasseggiandoInCitta_Standard_Test {

	@Test
	public void test01() {
		
		char[][] M = {{'B','A','B','D','B'},
					  {'D','A','D','A','B'},
					  {'A','S','S','S','S'}};
		int p = 5;
		short[] ris = {2,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test02() {
		
		char[][] M = {{'S','A','B','D','A'},
					  {'A','A','D','A','B'},
					  {'A','S','S','S','D'}};
		int p = 5;
		short[] ris = {0,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test03() {
		
		char[][] M = {{'S','A','B','D','A'},
					  {'A','A','D','A','B'},
					  {'A','S','S','S','D'}};
		int p = 10;
		short[] ris = {0,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test04() {
		
		char[][] M = {{'A','A','B','D','A'},
					  {'A','A','D','A','B'},
					  {'B','S','S','S','D'}};
		int p = 10;
		short[] ris = {0,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test05() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'B','S','S','S','S'},
					  {'D','D','D','D','B'}};
		int p = 4;
		short[] ris = {0,4};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}

	@Test
	public void test06() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'B','S','S','S','S'},
					  {'D','D','D','D','B'}};
		int p = 9;
		short[] ris = {1,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}

	@Test
	public void test07() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'B','S','S','S','S'},
					  {'D','D','D','D','B'}};
		int p = 14;
		short[] ris = {2,4};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test08() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'B','S','S','S','S'},
					  {'D','D','D','D','B'}};
		int p = 23;
		short[] ris = {2,2};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test09() {
		
		char[][] M = {{'D','A','S','B','B'} };
		int p = 1;
		short[] ris = {0,1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test10() {
		
		char[][] M = {{'D','A','S','B','B'} };
		int p = 33;
		short[] ris = {0,1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test11() {
		
		char[][] M = {{'B'},
					  {'B'},
					  {'B'},
					  {'B'}};
		int p = 11;
		short[] ris = {3,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
	
	@Test
	public void test12() {
		
		char[][] M = {{'S'}};
		int p = 7;
		short[] ris = {0,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.passeggiata(M,p),ris);
	}
}
	