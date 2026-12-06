package ch.etml.es.library.person;

import ch.etml.es.library.person.PersonException.InitializationException;
import java.time.LocalDate;
import java.time.Period;

public class Person{

    private final String firstname;
    private final String lastname;
    private final LocalDate dateOfBirth;

    public Person(
            String firstname,
            String lastname,
            LocalDate dateOfBirth) throws InitializationException {
        if(firstname == null || firstname.strip().length() <= 3){
            throw new InitializationException("firstname must be longer than 3 characters");
        }
        this.firstname = firstname;
        if(lastname == null || lastname.strip().length() <= 3){
            throw new InitializationException("lastname must be longer than 3 characters");
        }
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