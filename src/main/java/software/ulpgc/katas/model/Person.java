package software.ulpgc.katas.model;

import java.time.LocalDate;

public record Person(String name, LocalDate birthday, Gender gender, String department, String education, int income) {
    private final static double DAYS_PER_YEAR = 365.25;

    public int toYears(long days) {
        return (int) (days / DAYS_PER_YEAR);
    }

    public int age() {
        return toYears(LocalDate.now().toEpochDay() - birthday.toEpochDay());
    }

    public boolean isOfAge(){
        return (this.age() >= 18) ? true : false;
    }
    public int yearlyIncome(){
        return income*12;
    }
}