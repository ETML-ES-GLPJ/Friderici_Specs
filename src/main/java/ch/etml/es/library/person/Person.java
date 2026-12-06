package ch.etml.es.library.person;

import java.time.LocalDate;
import java.time.Period;

public class Person{

    private final String firstname;
    private final String lastname;
    private final LocalDate dateOfBirth;

    public Person(
            String firstname,
            String lastname,
            LocalDate dateOfBirth) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public String getLastname() {
        return this.lastname.toUpperCase();
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}