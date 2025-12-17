package maven.practice.demo;

import org.testng.annotations.Test;

public class demoTwo {

	@Test (priority = 3, groups= {"Smoke"})
	public void demotwo() {
		System.out.println("bye");
	}
}
