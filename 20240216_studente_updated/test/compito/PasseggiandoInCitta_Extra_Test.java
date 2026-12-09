package compito;

import org.junit.Assert;
import org.junit.Test;

public class PasseggiandoInCitta_Extra_Test {

	@Test
	public void test01() {
		
		char[][] M = {{'B','A','B','D','B'},
					  {'D','A','D','A','B'},
					  {'A','S','S','S','S'}};
		int p = 5;
		short[] ris = {2,1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test02() {
		
		char[][] M = {{'S','A','B','D','A'},
					  {'A','A','D','A','B'},
					  {'A','S','S','S','D'}};
		int p = 10;
		short[] ris = {-1,-1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test03() {
		
		char[][] M = {{'A','A','B','D','A'},
					  {'A','A','D','B','S'},
					  {'B','S','S','S','A'}};
		int p = 10;
		short[] ris = {2,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test05() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'B','S','S','S','A'},
					  {'D','D','D','D','A'}};
		int p = 10;
		short[] ris = {0,4};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test06() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'B','S','S','S','A'},
					  {'D','D','D','D','A'}};
		int p = 3;
		short[] ris = {-1,-1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}

	
	@Test
	public void test07() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'B','S','S','S','S'},
					  {'D','D','D','D','B'}};
		int p = 30;
		short[] ris = {-1,-1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test08() {
		
		char[][] M = {{'D','D','D','D','B'},
					  {'D','S','S','S','S'},
					  {'D','D','D','D','B'}};
		int p = 23;
		short[] ris = {1,1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test09() {
		
		char[][] M = {{'D','A','S','B','B'} };
		int p = 6;
		short[] ris = {-1,-1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test10() {
		
		char[][] M = {{'D','S','S','S','S'} };
		int p = 6;
		short[] ris = {0,1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test11() {
		
		char[][] M = {{'B'},
					  {'B'},
					  {'B'},
					  {'B'}};
		int p = 11;
		short[] ris = {-1,-1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test12() {
		
		char[][] M = {{'B'},
					  {'B'},
					  {'S'},
					  {'B'}};
		int p = 11;
		short[] ris = {2,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test13() {
		
		char[][] M = {{'S'}};
		int p = 8;
		short[] ris = {0,0};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test14() {
		
		char[][] M = {{'D','B'},
					  {'A','S'}};
		int p = 8;
		short[] ris = {-1,-1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}
	
	@Test
	public void test15() {
		
		char[][] M = {{'D','S'}};
		int p = 8;
		short[] ris = {0,1};
		
		Assert.assertArrayEquals(PasseggiandoInCitta.incontro(M,p),ris);
	}

}
	