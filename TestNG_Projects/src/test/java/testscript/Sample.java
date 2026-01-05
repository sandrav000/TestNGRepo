package testscript;

import org.testng.annotations.Test;

public class Sample extends Base {
	@Test(priority=1)
	public void show() {
		System.out.println("First Testcase");
		
	}
	@Test(priority=2)
	public void display() {
		System.out.println("Second Testcase");
		
	}
	@Test(priority=3)
	public void displays() {
		System.out.println("Third Testcase");
		
	}

}
