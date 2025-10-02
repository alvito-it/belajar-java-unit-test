package alvito.game.store.test;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.*;

import java.util.Map;
import java.util.Properties;

@DisplayNameGeneration(DisplayNameGenerator.Standard.class)
public class ConditionTest {
    @Test
    @Disabled
    void getSystemProperties() {
        Properties properties = System.getProperties();
        properties.forEach((key, value) -> System.out.println(key + ": " + value));
    }

    @Test
    @Disabled
    void getEnvironmentVariables() {
       Map<String, String> envVars = System.getenv();
       envVars.forEach((key, value) -> System.out.println(key + ": " + value));
    }

    @Test
    @EnabledOnOs({OS.WINDOWS})
    public void onlyRunOnWindows() {

    }

    @Test
    @DisabledOnOs({OS.WINDOWS})
    public void disableRunOnWindows() {

    }

    @Test
    @EnabledOnJre({JRE.JAVA_17})
    public void onlyRunOnJava17() {

    }

    @Test
    @DisabledOnJre({JRE.JAVA_17})
    public void disableRunOnJava17() {

    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_11, max = JRE.JAVA_17)
    public void onlyRunForJava11To17() {

    }

    @Test
    @DisabledForJreRange(min = JRE.JAVA_11, max = JRE.JAVA_17)
    public void disableRunForJava11To17() {

    }

    @Test
    @EnabledIfSystemProperty(named = "java.vendor", matches = "Oracle Corporation")
    public void onlyRunOnOracle() {

    }

    @Test
    @DisabledIfSystemProperty(named = "java.vendor", matches = "Oracle Corporation")
    public void disableRunOnOracle() {

    }

    @Test
    @EnabledIfSystemProperties({
            @EnabledIfSystemProperty(named = "os.arch", matches = "amd64"),
            @EnabledIfSystemProperty(named = "os.name", matches = "Windows 10")
    })
    public void onlyRunOnamd64AndWindows10() {

    }

    @Test
    @DisabledIfSystemProperties({
            @DisabledIfSystemProperty(named = "os.arch", matches = "amd64"),
            @DisabledIfSystemProperty(named = "os.name", matches = "Windows 10")
    })
    public void disableRunOnamd64AndWindows10() {

    }

    @Test
    @EnabledIfEnvironmentVariable(named = "PROFILE", matches = "DEV")
    public void onlyRunOnProfileDev() {

    }

    @Test
    @DisabledIfEnvironmentVariable(named = "PROFILE", matches = "DEV")
    public void disableRunOnProfileDev() {

    }

    @Test
    @EnabledIfEnvironmentVariables({
            @EnabledIfEnvironmentVariable(named = "PROFILE", matches = "STG"),
            @EnabledIfEnvironmentVariable(named = "SECRET", matches = "MYSECRET")
    })
    public void onlyRunOnProfileStgAndMysecret() {

    }

    @Test
    @DisabledIfEnvironmentVariables({
            @DisabledIfEnvironmentVariable(named = "PROFILE", matches = "STG"),
            @DisabledIfEnvironmentVariable(named = "SECRET", matches = "MYSECRET")
    })
    public void disableRunOnProfileStgAndMysecret() {

    }
}
