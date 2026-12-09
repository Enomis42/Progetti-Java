package compito;

import org.junit.Assert;
import org.junit.Test;

public class InteroRipetiCifre_Test {

	@Test
	public void test01() {
		
		int n=1332;
		long ris = 133333322;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test02() {
		
		int n=40000102;
		long ris = 4444122;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test03() {
		
		int n=0;
		long ris = 0;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test04() {
		
		int n=7000000;
		long ris = 7777777;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test05() {
		
		int n=1100101;
		long ris = 1111;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test06() {
		
		int n=1234;
		long ris = 1223334444;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test07() {
		
		int n=44;
		long ris = 44444444;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test08() {
		
		int n=900000;
		long ris = 999999999;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test09() {
		
		int n=800100000;
		long ris = 888888881;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test10() {
		
		int n=300020001;
		long ris = 333221;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	

}
	