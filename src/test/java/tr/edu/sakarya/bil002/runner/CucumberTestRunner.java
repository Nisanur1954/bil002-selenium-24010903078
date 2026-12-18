package tr.edu.sakarya.bil002.runner;

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.ConfigurationParameter;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")

@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "tr.edu.sakarya.bil002"
)

@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty,"
                + "html:target/cucumber.html,"
                + "json:target/cucumber.json,"
                + "junit:target/cucumber.xml"
)

@ConfigurationParameter(
        key = PLUGIN_PUBLISH_QUIET_PROPERTY_NAME,
        value = "true"
)

@ConfigurationParameter(
        key = "cucumber.execution.parallel.enabled",
        value = "false"
)

public class CucumberTestRunner {
}