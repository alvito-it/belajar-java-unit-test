package alvito.game.store.test;

import org.junit.jupiter.api.Test;

public class LifecycleTest {
    private String name;

    @Test
    public void testA() {
        name = "Alvito";
    }

    @Test
    public void testB() {
        System.out.println(name); // null
    }

    /**
     * LifecycleTest a = new LifecycleTest();
     * a.testA();
     *
     * LifecycleTest b = new LifecycleTest();
     * b.testB();
     *
     * Setiap unit test independen dengan artian tidak bergantung pada unit test lain
     */
}
