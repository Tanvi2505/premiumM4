package Listen;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Listerners.Sample.class)
public class TestScript {
	@Test(priority=1)
	public void tc_001() {
		Reporter.log("i am tc_001",true);	
	}
	@Test(priority=2)
	public void tc_002() {
		Reporter.log("i am tc_002",true);	
		fail();
	}
	@Test(dependsOnMethods = "tc_002",priority=3)
	public void tc_003() {
		Reporter.log("i am tc_003",true);	
	}
}
