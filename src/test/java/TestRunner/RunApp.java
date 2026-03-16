package TestRunner;

//import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/resources/features/Login.feature",
                "src/test/resources/features/Company.feature",
                "src/test/resources/features/Job.feature"
        },
//        glue = "TestSteps",
        glue = {"TestStep"},
        dryRun = false,
        // tags = " @login or @company or @jobs",
        plugin = {"pretty", "html:target/reports/cucumber_report.html"}
//monochrome = true
)

public class RunApp {
}