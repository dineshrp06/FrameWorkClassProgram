package org.testng;

import org.testng.annotations.Test;

public class PrallelMethodB {
	
	@Test
	public void tc02() {
		System.out.println(Thread.currentThread().getId());
	}

}
