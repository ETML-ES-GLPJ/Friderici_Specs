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
        if(this.validateString(firstname)){
            throw new InitializationException("firstname must be longer than 3 characters");
        }
        this.firstname = firstname;
        if(this.validateString(lastname)){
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

    public LocalDate getDateOfBirth() throws Exception {
        throw new Exception();
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    private boolean validateString(String value){
        return value == null || value.strip().length() <= 3;
    }
}