package org.testng;

import org.testng.annotations.Test;

public class PrallelMethodC {
	
	@Test
	public void tc03() {
		System.out.println(Thread.currentThread().getId());
	}
	
    @Test
	public void tc04() {
		System.out.println(Thread.currentThread().getId());
	}

}
