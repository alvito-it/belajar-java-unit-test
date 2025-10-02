package alvito.game.store.test;

import alvito.game.store.test.resolver.RandomParameterResolver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(RandomParameterResolver.class)
public class AbstractCalculatorTest {
    protected Calculator calculator = new Calculator();

    @BeforeEach
    public void setUp() {
        System.out.println("Before unit test");
    }
}
