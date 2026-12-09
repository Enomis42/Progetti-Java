package compito;

import org.junit.Assert;
import org.junit.Test;

public class InteroRipetiCifreConOverflow_Test {

	@Test
	public void test01() {
		
		int n=444444;
		long ris = -1;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test02() {
		
		int n=999;
		long ris = -1;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test03() {
		
		int n=9999;
		long ris = -1;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}

	@Test
	public void test04() {
		
		int n=99999;
		long ris = -1;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test05() {
		
		int n=999098887;
		long ris = -1;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test06() {
		
		int n=116955202;
		long ris = -1;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
	
	@Test
	public void test07() {
		
		int n=72963445;
		long ris = -1;
		
		Assert.assertEquals(Intero.ripetiCifre(n),ris);
	}
		
}
	