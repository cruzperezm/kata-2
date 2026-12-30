package software.ulpgc.katas.model;
import software.ulpgc.katas.model.Gender;
import software.ulpgc.katas.model.Person;
import java.util.List;

public class DataSummary{
    String summarizeData(List<Person> people){
        float avg_income = 0;
        float avg_age = 0;
        int n_women = 0;
        int n_men = 0;
        Person oldest_person = null;
        for (Person person : people){
            avg_age += person.age();
            avg_income += person.income();
            if (oldest_person.age() < person.age()) oldest_person = person;
            if (person.gender() == Gender.Female) n_women += 1; else if (person.gender() == Gender.Male) n_men += 1 ;
        }
        avg_age = avg_age / people.size();
        avg_income = avg_income / people.size();
        String str = "Total people: " + people.size() +
                "Average income: " + avg_income +
                "\nAverage age: " + avg_age +
                "\nWomen: " + n_women +
                "\nMen: " + n_men +
                "\nOldest person: " + oldest_person.name() + " at age " + String.valueOf(oldest_person.age());
        return str;
    }
}
