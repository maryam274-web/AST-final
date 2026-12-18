package shop;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

// This is standard Cucumber+JUnit5 wiring, not part of the graded logic.
// It tells JUnit 5's Suite engine to run Cucumber, and where to find
// your .feature files on the classpath.
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class RunCucumberTest {
    // No body needed — annotations do the work.
}
