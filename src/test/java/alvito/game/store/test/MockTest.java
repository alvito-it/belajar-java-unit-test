package alvito.game.store.test;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

public class MockTest {
    @Test
    public void testMock() {
        List<String> names = Mockito.mock(List.class);

        Mockito.when(names.get(1)).thenReturn("Alvito");
        Mockito.when(names.get(100)).thenReturn("Madisyahputra");

        System.out.println(names.get(1));
        System.out.println(names.get(100));

        Mockito.verify(names, Mockito.times(1)).get(1);
    }
}
