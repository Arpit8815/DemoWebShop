package ListenersTestNG;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Listenerimplementation.class)
public class Module_1 extends BaseClass2{
	@Test (groups ="Smoke_testing")
	public void tc_01() {
		Assert.fail();
			Reporter.log("Test case 1 has been executed",true);
		}
	@Test(groups ="Regression_testing")
	public void tc_02() {
		Reporter.log("Test case 2 has been executed",true);
	}
	@Test(groups ="Regression_testing", dependsOnMethods = "tc_01")
	public void tc_03() {
		Reporter.log("Test case 3 has been executed",true);
	}

	}


