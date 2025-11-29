package ParalleExecutionDistribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Module_2 extends BassClass1{
	@Test (groups ="Smoke_testing")
	public void tc_04() {
			Reporter.log("Test case 1 has been executed",true);
		}
	@Test(groups ="Regression_testing")
	public void tc_05() {
		Reporter.log("Test case 2 has been executed",true);
	}
	@Test(groups ="Regression_testing")
	public void tc_06() {
		Reporter.log("Test case 3 has been executed",true);
	}

	}
