package alvito.game.store.test.repository;

import alvito.game.store.test.data.Person;

public interface PersonRepository {
    Person selectById(String id);
    void insert(Person person);
}
