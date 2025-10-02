package alvito.game.store.test;

import alvito.game.store.test.resolver.RandomParameterResolver;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.Extensions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Random;

//@Extensions({
//        @ExtendWith(RandomParameterResolver.class)
//}) // Move to AbstractCalculatorTest
public class RandomCalculatorTest extends AbstractCalculatorTest {
//    private Calculator calculator = new Calculator(); // Move to AbstractCalculatorTest

    @Test
    public void testRandom(Random random) {
        Integer a = random.nextInt();
        Integer b = random.nextInt();
        Assertions.assertEquals(a + b, calculator.add(a, b));
    }

    @DisplayName("Test random repeated")
    @RepeatedTest(
            value = 10,
            name = "{displayName} ke {currentRepetition} dari {totalRepetitions}"
    )
    public void testRandomRepeated(Random random) {
        Integer a = random.nextInt();
        Integer b = random.nextInt();
        Assertions.assertEquals(a + b, calculator.add(a, b));
    }

    @DisplayName("Test random repeated info")
    @RepeatedTest(
            value = 10,
            name = "{displayName} ke {currentRepetition} dari {totalRepetitions}"
    )
    public void testRandomRepeatedInfo(Random random, RepetitionInfo repetitionInfo, TestInfo testInfo) {
        Integer a = random.nextInt();
        Integer b = random.nextInt();
        Assertions.assertEquals(a + b, calculator.add(a, b));
        System.out.println(testInfo.getDisplayName() + " ke " + repetitionInfo.getCurrentRepetition() + " dari " + repetitionInfo.getTotalRepetitions());
    }

    @DisplayName("Test with parameter")
    @ParameterizedTest(name = "{displayName} dengan parameter {0}")
    @ValueSource(ints = {1, 2, 3, 4, 5})
    public void testWithParameter(Integer value) {
        Integer expected = value + value;
        Integer result = calculator.add(value, value);

        Assertions.assertEquals(expected, result);
    }

    public static List<Integer> parameterSource() {
        return List.of(1, 2, 3, 4, 5);
    }

    @DisplayName("Test with method source")
    @ParameterizedTest(name = "{displayName} dengan parameter {0}")
    @MethodSource(value = {"parameterSource"})
    public void testWithMethodSource(Integer value) {
        Integer expected = value + value;
        Integer result = calculator.add(value, value);

        Assertions.assertEquals(expected, result);
    }

    public enum Gender {
        MALE,
        FEMALE,
    }

    @DisplayName("Test with enum source")
    @ParameterizedTest(name = "{displayName} dengan parameter {0}")
    @EnumSource(Gender.class)
    public void testWithEnumSource(Gender gender) {
        System.out.println(gender);
    }
}
