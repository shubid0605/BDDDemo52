package runners;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src\\\\test\\\\resources\\\\taggedeature",
glue = {"stepDefs"},
dryRun = false,
monochrome = true,
plugin = {"pretty",
		"html:test-output/report/HTMLReport.html" },
//tags = "@SmokeTest"
//tags = "not @SmokeTest"
//tags = "@RegressionTest"
//tags = "@RegressionTest or @SmokeTest "
tags = "@RegressionTest or @SmokeTest "
//tags = "@PhaseOne and @RegressionTest or @PhaseTwo and @SmokeTest"


		//"json:test-output/report/JSONReport.json",
		//"rerun:test-output/failesScenario.txt"
		

	)

public class CRMRunner extends AbstractTestNGCucumberTests {
   
}
