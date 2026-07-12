package cucumberOptions;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(features="src/test/java/feature",glue="stepDefination"
,monochrome=true)
public class TestRunner extends AbstractTestNGCucumberTests {

}

//AbstractTestNGCucumberTests is a class provided by Cucumber that acts as a bridge between Cucumber and TestNG.
//Use monochrome=true to see the output in plain language

/* By extending AbstractTestNGCucumberTests, your class (TestRunner) becomes capable of:

Running Cucumber feature files using the TestNG test runner

Executing Scenarios as individual TestNG tests

Integrating with TestNG’s features like:

Annotations (@BeforeClass, @AfterClass, etc.)

Parallel execution

Listeners, reports, etc.  */