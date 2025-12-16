package org.testng;

import org.testng.annotations.Test;

public class PrallelMethodA {
	
	
	@Test
	public void tc01() {
		System.out.println(Thread.currentThread().getId());
	}

}
