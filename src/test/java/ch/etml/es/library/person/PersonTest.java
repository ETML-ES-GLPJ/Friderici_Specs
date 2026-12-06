package ch.etml.es.library.person;

import ch.etml.es.library.person.PersonException.InitializationException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PersonTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 11, 22);
    private static final LocalDate VALID_DATE_OF_BIRTH = LocalDate.of(1984, 8, 10);

    private MockedStatic<LocalDate> mockedLocalDate;

    @BeforeEach
    void freezeToday() {
        // Real methods (LocalDate.of, plusDays, ...) keep working; only now() is overridden
        mockedLocalDate = Mockito.mockStatic(LocalDate.class, Mockito.CALLS_REAL_METHODS);
        mockedLocalDate.when(LocalDate::now).thenReturn(TODAY);
    }

    @AfterEach
    void releaseStaticMock() {
        // Must be closed, otherwise the mock leaks into other tests on the same thread
        mockedLocalDate.close();
    }

    // ---------- Initialization ----------

    @Test
    @DisplayName("A person should be initialized with basic information")
    void shouldInitializePerson() throws InitializationException {

        // Given
        String firstname = "Ryan";
        String lastname = "Eggold";
        LocalDate dateOfBirth = LocalDate.of(1984, 8, 10);

        // When
        Person person = new Person(firstname, lastname, dateOfBirth);

        // Then
        assertNotNull(person);
        assertEquals("Ryan", person.getFirstname());
        assertEquals("EGGOLD", person.getLastname());
        assertEquals(42, person.getAge());
    }

    @Test
    @DisplayName("A firstname of exactly 3 characters should be rejected")
    void shouldRejectFirstnameWithThreeCharacters() {
        InitializationException exception = assertThrows(
                PersonException.InitializationException.class,
                () -> new Person("Bob", "Eggold", VALID_DATE_OF_BIRTH));

        assertEquals("firstname must be longer than 3 characters", exception.getMessage());
    }

    @Test
    @DisplayName("A firstname of 4 characters should be accepted")
    void shouldAcceptFirstnameWithFourCharacters() throws InitializationException {
        assertNotNull(new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH));
    }

    @Test
    @DisplayName("A firstname that is only long enough because of spaces should be rejected")
    void shouldRejectFirstnameShortAfterTrim() {
        assertThrows(InitializationException.class,
                () -> new Person("  Bo  ", "Eggold", VALID_DATE_OF_BIRTH));
    }

    @Test
    @DisplayName("A null firstname should be rejected")
    void shouldRejectNullFirstname() {
        InitializationException exception = assertThrows(
                InitializationException.class,
                () -> new Person(null, "Eggold", VALID_DATE_OF_BIRTH));

        assertEquals("firstname must be longer than 3 characters", exception.getMessage());
    }

    // ---------- Constructor validation: lastname ----------

    @Test
    @DisplayName("A lastname of exactly 3 characters should be rejected")
    void shouldRejectLastnameWithThreeCharacters() {
        InitializationException exception = assertThrows(
                InitializationException.class,
                () -> new Person("Ryan", "Doe", VALID_DATE_OF_BIRTH));
        assertEquals("lastname must be longer than 3 characters", exception.getMessage());
    }

    @Test
    @DisplayName("A lastname of 4 characters should be accepted")
    void shouldAcceptLastnameWithFourCharacters() throws InitializationException {
        assertNotNull(new Person("Ryan", "Dole", VALID_DATE_OF_BIRTH));
    }

    @Test
    @DisplayName("A null lastname should be rejected")
    void shouldRejectNullLastname() {
        assertThrows(InitializationException.class,
                () -> new Person("Ryan", null, VALID_DATE_OF_BIRTH));
    }

    // ---------- Constructor validation: dateOfBirth ----------

    @Test
    @DisplayName("A future date of birth should be rejected")
    void shouldRejectFutureDateOfBirth() {
        LocalDate futureDate = TODAY.plusDays(1);

        assertThrows(
                InitializationException.class,
                () -> new Person("Ryan", "Eggold", futureDate)
        );
    }

    @Test
    @DisplayName("A null date of birth should be rejected")
    void shouldRejectNullDateOfBirth() {
        assertThrows(
                InitializationException.class,
                () -> new Person("Ryan", "Eggold", null)
        );
    }

    @Test
    @DisplayName("Today's date should be accepted as date of birth")
    void shouldAcceptTodayAsDateOfBirth() throws Exception {
        Person person = new Person("Ryan", "Eggold", TODAY);

        assertNotNull(person);
        assertEquals(TODAY, person.getDateOfBirth());
    }

    // ---------- Setter: firstname ----------

    @Test
    @DisplayName("Firstname should be updated")
    void shouldSetFirstname() throws InitializationException {
        Person person = new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH);

        person.setFirstname("Michael");

        assertEquals("Michael", person.getFirstname());
    }

    @Test
    @DisplayName("A null firstname should be rejected when setting")
    void shouldRejectNullFirstnameWhenSetting() throws InitializationException {
        Person person = new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH);

        assertThrows(
                InitializationException.class,
                () -> person.setFirstname(null)
        );
    }

    // ---------- Setter: lastname ----------

    @Test
    @DisplayName("Lastname should be updated and converted to uppercase")
    void shouldSetLastname() throws InitializationException {
        Person person = new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH);

        person.setLastname("Smith");

        assertEquals("SMITH", person.getLastname());
    }

    @Test
    @DisplayName("A null lastname should be rejected when setting")
    void shouldRejectNullLastnameWhenSetting() throws InitializationException {
        Person person = new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH);

        assertThrows(
                InitializationException.class,
                () -> person.setLastname(null)
        );
    }

    // ---------- Setter: dateOfBirth ----------

    @Test
    @DisplayName("Date of birth should be updated")
    void shouldSetDateOfBirth() throws InitializationException {
        Person person = new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH);
        LocalDate newDateOfBirth = LocalDate.of(1990, 5, 15);

        person.setDateOfBirth(newDateOfBirth);

        assertEquals(newDateOfBirth, person.getDateOfBirth());
    }

    @Test
    @DisplayName("A future date of birth should be rejected when setting")
    void shouldRejectFutureDateOfBirthWhenSetting() throws InitializationException {
        Person person = new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH);

        assertThrows(
                InitializationException.class,
                () -> person.setDateOfBirth(TODAY.plusDays(1))
        );
    }

    @Test
    @DisplayName("A null date of birth should be rejected when setting")
    void shouldRejectNullDateOfBirthWhenSetting() throws InitializationException {
        Person person = new Person("Ryan", "Eggold", VALID_DATE_OF_BIRTH);

        assertThrows(
                InitializationException.class,
                () -> person.setDateOfBirth(null)
        );
    }
}