package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Person;

import java.util.List;

public interface PersonLoader {
    List<Person> load();
}
