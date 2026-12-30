package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Person;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class PersonWriter {
    void write(String string, OutputStream outputStream) throws IOException {
        outputStream.write(string.getBytes(StandardCharsets.UTF_8));
        outputStream.flush();
    }

}
