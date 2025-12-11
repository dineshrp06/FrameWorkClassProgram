package junitassetclass;

import org.denmoqaProject.RegisterTest;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import junit.FaceBookJunit;
import junit.SignInTest;

@RunWith(Suite.class)
@SuiteClasses({ FaceBookJunit.class,SignInTest.class,RegisterTest.class })
public class ExcuteAll {
	
	/*
	 * @Test public void getResult() {
	 * 
	 * Result runClasses =
	 * JUnitCore.runClasses(FaceBookJunit.class,SignInTest.class,RegisterTest.class)
	 * ;
	 * 
	 * System.out.println(runClasses.getRunCount());
	 * System.out.println(runClasses.getFailureCount());
	 * System.out.println(runClasses.getIgnoreCount());
	 * System.out.println(runClasses.getRunTime());
	 * 
	 * }
	 */

}
