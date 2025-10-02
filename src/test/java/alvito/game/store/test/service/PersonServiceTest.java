package alvito.game.store.test.service;

import alvito.game.store.test.data.Person;
import alvito.game.store.test.repository.PersonRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.Extensions;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@Extensions({
        @ExtendWith(MockitoExtension.class)
})
public class PersonServiceTest {
    @Mock
    private PersonRepository personRepository;
    private PersonService personService;

    @BeforeEach
    void setUp() {
        personService = new PersonService(personRepository);
    }

    @Test
    public void testGetNotFound() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> personService.get("not found"));
    }

    @Test
    public void testGetSuccess() {
        // Menambah behavior ke mock object
        Mockito.when(personRepository.selectById("alvito")).thenReturn(new Person("alvito", "Alvito"));
        Person person = personService.get("alvito");

        Assertions.assertNotNull(person);
        Assertions.assertEquals("alvito", person.getId());
        Assertions.assertEquals("Alvito", person.getName());
    }

    @Test
    public void testRegisterSuccess() {
        Person person = personService.register("Alvito");
        Assertions.assertNotNull(person);
        Assertions.assertEquals("Alvito", person.getName());
        Assertions.assertNotNull(person.getId());

        // Harus melakukan verifikasi ketika mocking object dipanggil agar dapat dipastikan method benar-benar dijalankan
        Mockito.verify(personRepository, Mockito.times(1)).insert(new Person(person.getId(), "Alvito"));
    }
}
