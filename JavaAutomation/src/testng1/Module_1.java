package testng1;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Module_1 extends BaseClass{
	@Test
	public void tc_01() {
		Reporter.log("Test case 1 has been executed",true);
	}
	public void tc_02() {
		Reporter.log("Test case 2 has been executed",true);
	}
	public void tc_03() {
		Reporter.log("Test case 3 has been executed",true);
	}
}
