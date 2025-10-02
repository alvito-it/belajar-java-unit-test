package alvito.game.store.test;

import alvito.game.store.test.generator.SimpleDisplayNameGenerator;
import org.junit.jupiter.api.*;
import org.opentest4j.TestAbortedException;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

@DisplayNameGeneration(value = SimpleDisplayNameGenerator.class)
// @DisplayName("Test Calculator Class")
public class CalculatorTest {
    private Calculator calculator = new Calculator();

    @BeforeAll
    public static void beforeAll() {
        System.out.println("Before all unit test");
    }

    @AfterAll
    public static void afterAll() {
        System.out.println("After all unit test");
    }

    @BeforeEach
    public void setUp() {
        System.out.println("Before unit test");
    }

    @AfterEach
    public void tearDown() {
        System.out.println("After unit test");
    }

    @Test
    // @DisplayName("Test Success Scenario for Method Add")
    public void testAddSuccess() {
        Integer result = calculator.add(20, 20);
        assertEquals(40, result);

//        if(result != 40) {
//            throw new RuntimeException("Test gagal");
//        }
    }

    @Test
    public void testAddFailed() {
        Integer result = calculator.add(30, 20);
        assertNotEquals(40, result);
    }

    @Test
    public void testDivideSuccess() {
        Integer result = calculator.divide(40, 20);
        assertEquals(2, result);
    }

    @Test
    public void testDivideFailed() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(20, 0));
    }

    @Test
    @Disabled
    public void testComingSoon() {
        // TODO Coming soon
    }

    @Test
    public void testAborted() {
        String profile = System.getenv("PROFILE");
        if(!"DEV".equals(profile)) {
            throw new TestAbortedException();
        }

        // Dev unit test
    }

    @Test
    public void testAssumption() {
        String profile = System.getenv("PROFILE");
        assumeTrue("DEV".equals(profile));

        // Dev unit test
    }
}
