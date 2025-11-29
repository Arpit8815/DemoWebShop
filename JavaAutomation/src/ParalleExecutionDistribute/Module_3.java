package ParalleExecutionDistribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Module_3 extends BassClass1 {
	@Test (groups ="Smoke_testing")
	public void tc_07() {
			Reporter.log("Test case 7 has been executed",true);
		}
	@Test(groups ="Regression_testing")
	public void tc_08() {
		Reporter.log("Test case 8 has been executed",true);
	}
	@Test(groups ="Regression_testing")
	public void tc_09() {
		Reporter.log("Test case 9 has been executed",true);
	}

	}

