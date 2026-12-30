package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Person;
import software.ulpgc.katas.model.DataSummary;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class PersonWriter {
    void write(String string, OutputStream outputStream) throws IOException {
        outputStream.write(string.getBytes(StandardCharsets.UTF_8));
        outputStream.flush();
    }
    private void writeName(Person person, OutputStream outputStream) throws IOException {
        try {
            write(person.name(), outputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private void writeAge(Person person, OutputStream outputStream) throws IOException {
        try {
            write(Integer.toString(person.age()), outputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    private void writeGender(Person person, OutputStream outputStream) throws IOException{
        try {
            write(person.gender().toString(), outputStream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private void writeDepartment(Person person, OutputStream outputStream) throws IOException{
        try {
            write(person.department(), outputStream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private void writeEducation(Person person, OutputStream outputStream) throws IOException{
        try {
            write(person.education(), outputStream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private void writeIncome(Person person, OutputStream outputStream) throws IOException{
        try {
            write(String.valueOf(person.income()), outputStream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void writeList(List<Person> people, OutputStream outputStream) throws IOException {
        for (Person person : people){
            writeName(person, outputStream);
            writeAge(person, outputStream);
            writeGender(person, outputStream);
        }
    }

    private void writeSummary(DataSummary summary, OutputStream outputStream) throws IOException {

}
