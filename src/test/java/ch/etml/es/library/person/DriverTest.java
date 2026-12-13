package ch.etml.es.library.person;

import ch.etml.es.library.person.PersonException.InitializationException;
import ch.etml.es.library.reservation.ReservationException;
import ch.etml.es.library.vehicle.Vehicle;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DriverTest {

    private static final LocalDate VALID_DATE_OF_BIRTH = LocalDate.of(1984, 8, 10);

    private static Driver driverWithLicence() throws InitializationException {
        return new Driver(
                "Ryan",
                "Eggold",
                VALID_DATE_OF_BIRTH,
                true);
    }

    private static Driver driverWithoutLicence() throws InitializationException {
        return new Driver(
                "Ryan",
                "Eggold",
                VALID_DATE_OF_BIRTH,
                false);
    }

    // ---------- Initialization ----------

    @Test
    @DisplayName("A driver with a truck licence should be initialized")
    void shouldInitializeDriverWithTruckLicence() throws InitializationException {

        // When
        Driver driver = driverWithLicence();

        // Then
        assertNotNull(driver);
        assertTrue(driver.hasTruckLicence());
        assertTrue(driver.getReservedTrucks().isEmpty());
    }

    @Test
    @DisplayName("A driver without a truck licence should be initialized")
    void shouldInitializeDriverWithoutTruckLicence() throws InitializationException {

        // When
        Driver driver = driverWithoutLicence();

        // Then
        assertNotNull(driver);
        assertFalse(driver.hasTruckLicence());
        assertTrue(driver.getReservedTrucks().isEmpty());
    }

    // ---------- Inheritance from Person ----------

    @Test
    @DisplayName("A driver should be a person and expose the person information")
    void shouldBeAPerson() throws InitializationException {

        // When
        Driver driver = driverWithLicence();

        // Then
        assertInstanceOf(Person.class, driver);
        assertEquals("Ryan", driver.getFirstname());
        assertEquals("EGGOLD", driver.getLastname());
        assertEquals(VALID_DATE_OF_BIRTH, driver.getDateOfBirth());
    }

    @Test
    @DisplayName("A driver should apply the person validation rules")
    void shouldApplyPersonValidation() {
        InitializationException exception = assertThrows(
                InitializationException.class,
                () -> new Driver(
                        "Bob",
                        "Eggold",
                        VALID_DATE_OF_BIRTH,
                        true));

        assertEquals("firstname must be longer than 3 characters", exception.getMessage());
    }

    // ---------- Reservation: with licence ----------

    @Test
    @DisplayName("A driver with a truck licence should reserve a truck")
    void shouldReserveTruckWithLicence() throws PersonException, ReservationException {

        // Given
        Driver driver = driverWithLicence();
        Vehicle truck = Mockito.mock(Vehicle.class);

        // When
        driver.reserveTruck(truck);

        // Then
        assertEquals(1, driver.getReservedTrucks().size());
        assertSame(truck, driver.getReservedTrucks().getFirst());
    }

    @Test
    @DisplayName("A driver with a truck licence should reserve several trucks")
    void shouldReserveSeveralTrucks() throws PersonException, ReservationException {

        // Given
        Driver driver = driverWithLicence();
        Vehicle firstTruck = Mockito.mock(Vehicle.class);
        Vehicle secondTruck = Mockito.mock(Vehicle.class);

        // When
        driver.reserveTruck(firstTruck);
        driver.reserveTruck(secondTruck);

        // Then
        assertEquals(2, driver.getReservedTrucks().size());
        assertSame(firstTruck, driver.getReservedTrucks().get(0));
        assertSame(secondTruck, driver.getReservedTrucks().get(1));
    }

    // ---------- Reservation: without licence ----------

    @Test
    @DisplayName("A driver without a truck licence should not reserve a truck")
    void shouldRejectReservationWithoutLicence() throws InitializationException {

        // Given
        Driver driver = driverWithoutLicence();
        Vehicle truck = Mockito.mock(Vehicle.class);

        // When
        ReservationException exception = assertThrows(
                ReservationException.class,
                () -> driver.reserveTruck(truck));

        // Then
        assertEquals("a truck licence is required to reserve a truck", exception.getMessage());
        assertTrue(driver.getReservedTrucks().isEmpty());
    }

    @Test
    @DisplayName("The licence check should come first, even with a null truck")
    void shouldCheckLicenceBeforeTruck() throws InitializationException {

        // Given
        Driver driver = driverWithoutLicence();

        // When
        ReservationException exception = assertThrows(
                ReservationException.class,
                () -> driver.reserveTruck(null));

        // Then
        assertEquals("a truck licence is required to reserve a truck", exception.getMessage());
    }

    // ---------- Reservation: invalid truck ----------

    @Test
    @DisplayName("A null truck should be rejected")
    void shouldRejectNullTruck() throws InitializationException {

        // Given
        Driver driver = driverWithLicence();

        // When
        ReservationException exception = assertThrows(
                ReservationException.class,
                () -> driver.reserveTruck(null));

        // Then
        assertEquals("truck must not be null", exception.getMessage());
        assertTrue(driver.getReservedTrucks().isEmpty());
    }

    // ---------- Encapsulation ----------

    @Test
    @DisplayName("The reserved trucks list should not be modifiable from outside")
    void shouldNotAllowDirectModificationOfReservedTrucks() throws InitializationException {

        // Given
        Driver driver = driverWithLicence();
        Vehicle truck = Mockito.mock(Vehicle.class);

        // Then
        assertThrows(UnsupportedOperationException.class,
                () -> driver.getReservedTrucks().add(truck));
    }
}