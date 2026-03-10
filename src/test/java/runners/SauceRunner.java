package runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src\\test\\resources\\features\\item.feature",
glue = {"stepDefs"},
dryRun = false,
monochrome = true,
plugin = {"pretty",
		"html:test-output/report/HTMLReport.html",
		"json:test-output/report/JSONReport.json",
		"rerun:test-output/failesScenario.txt",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		
}
	)

public class SauceRunner extends AbstractTestNGCucumberTests{
	
//	@DataProvider(parallel = true)
//	public Object[][] scenarios(){
//		
//		return super.scenarios();
		
//	}

}
