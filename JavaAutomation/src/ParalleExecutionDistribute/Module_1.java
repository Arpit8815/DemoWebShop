package ParalleExecutionDistribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Module_1 extends BassClass1{
	@Test (groups ="Smoke_testing")
	public void tc_01() {
			Reporter.log("Test case 1 has been executed",true);
		}
	@Test(groups ="Regression_testing")
	public void tc_02() {
		Reporter.log("Test case 2 has been executed",true);
	}
	@Test(groups ="Regression_testing")
	public void tc_03() {
		Reporter.log("Test case 3 has been executed",true);
	}

	}


