package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features="src/test/java/FeatureFiles/face.feature",
		glue="StepDefinitions",
		monochrome=true,
		dryRun=false,
		plugin= {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		
		)


public class FaceRunner extends AbstractTestNGCucumberTests{

}
