package alvito.game.store.test;

import org.junit.jupiter.api.*;

@DisplayName("Test with TestInfo")
public class InformationTest {
    @Test
    @Tags({
            @Tag("dev"),
            @Tag("stg"),
            @Tag("prod")
    })
    @DisplayName("This is test one")
    public void testOne(TestInfo testInfo) {
        System.out.println(testInfo.getDisplayName());
        System.out.println(testInfo.getTags());
        System.out.println(testInfo.getTestClass().orElse(null));
        System.out.println(testInfo.getTestMethod().orElse(null));
    }
}
