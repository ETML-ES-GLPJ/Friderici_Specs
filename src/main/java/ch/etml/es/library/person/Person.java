package ch.etml.es.library.person;

import java.time.LocalDate;
import java.time.Period;

public class Person{

    private String firstname;
    private String lastname;
    private LocalDate dateOfBirth;

    public Person(String firstname, String lastname, LocalDate dateOfBirth) throws Exception {
        this.firstname = firstname;
        this.lastname = lastname;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFirstname() throws Exception {
        return this.firstname;
    }

    public String getLastname() throws Exception {
        return this.lastname.toUpperCase();
    }

    public int getAge() throws Exception {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}