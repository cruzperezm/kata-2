package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Gender;
import software.ulpgc.katas.model.Person;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;

public class URLPersonLoader implements PersonLoader{
    private final URL url;

    public URLPersonLoader(URL url) {
        this.url = url;
    }

    @Override
    public List<Person> load() {
        try (InputStream inputStream = url.openStream()){
            return loadFrom(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Person> loadFrom(InputStreamReader inputStream){
        return loadFrom(new InputStreamReader(inputStream));
    }
    private List<Person> loadFrom(Reader reader){

    }

    private Person loadFrom(String[] values){
        return new Person(values[0], new LocalDate(values[2]), Gender.valueOf(values[5]));
    }
}
