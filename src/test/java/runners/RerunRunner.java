package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "@test-output/failesScenario.txt",
glue = {"stepDefs"},
dryRun = false,
monochrome = true,
plugin = {"pretty"}
		//"html:test-output/report/HTMLReport.html",
		//"json:test-output/report/JSONReport.json",
		//"rerun:test-output/failesScenario.txt"
		

	)

public class RerunRunner extends AbstractTestNGCucumberTests{
	
	
	

}
