package ch.etml.es.library.person;

import ch.etml.es.library.person.PersonException.InitializationException;
import java.time.LocalDate;
import java.time.Period;

public class Person{

    private String firstname;
    private String lastname;
    private LocalDate dateOfBirth;

    public Person(
            String firstname,
            String lastname,
            LocalDate dateOfBirth) throws InitializationException {
        this.setFirstname(firstname);
        this.setLastname(lastname);
        this.setDateOfBirth(dateOfBirth);
    }

    public String getFirstname() {
        return this.firstname;
    }

    public void setFirstname(String value) throws InitializationException {
        if(this.validateString(value)){
            throw new InitializationException("firstname must be longer than 3 characters");
        }
        this.firstname = value;
    }

    public String getLastname() {
        return this.lastname.toUpperCase();
    }

    public void setLastname(String value) throws InitializationException {
        if(this.validateString(value)){
            throw new InitializationException("lastname must be longer than 3 characters");
        }
        this.lastname = value;
    }

    public LocalDate getDateOfBirth() {
        return this.dateOfBirth;
    }

    public void setDateOfBirth(LocalDate value) throws InitializationException {
        if(value == null || value.isAfter(LocalDate.now())){
            throw new InitializationException("");
        }
        this.dateOfBirth = value;
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    private boolean validateString(String value){
        return value == null || value.strip().length() <= 3;
    }
}