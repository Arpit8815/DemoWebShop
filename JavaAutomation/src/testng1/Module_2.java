package testng1;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Module_2 extends BaseClass{
	@Test
	public void tc_04() {
		Reporter.log("Test case 4 has been executed",true);
	}
	public void tc_05() {
		Reporter.log("Test case 5 has been executed",true);
	}
	public void tc_06() {
		Reporter.log("Test case 6 has been executed",true);
	}
}

