package ch.etml.es.library.vehicle;

import ch.etml.es.library.vehicle.VehicleException.InitializationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    private static final String VALID_REGISTRATION = "FR 123456";
    private static final String VALID_BRAND = "Mercedes";
    private static final int VALID_YEAR = 2020;
    private static final int VALID_MILEAGE = 125000;

    // ---------- Initialization ----------

    @Test
    @DisplayName("A vehicle should be initialized with basic information")
    void shouldInitializeVehicle() throws InitializationException {

        // Given
        String registration = VALID_REGISTRATION;
        String brand = VALID_BRAND;
        int year = VALID_YEAR;
        int mileage = VALID_MILEAGE;

        // When
        Vehicle vehicle = new Vehicle(registration, brand, year, mileage);

        // Then
        assertNotNull(vehicle);
        assertEquals("FR 123456", vehicle.getRegistration());
        assertEquals("Mercedes", vehicle.getBrand());
        assertEquals(2020, vehicle.getYear());
        assertEquals(125000, vehicle.getMileage());
    }

    // ---------- Constructor validation: registration ----------

    @Test
    @DisplayName("A null registration should be rejected")
    void shouldRejectNullRegistration() {
        assertThrows(
                InitializationException.class,
                () -> new Vehicle(null, VALID_BRAND, VALID_YEAR, VALID_MILEAGE)
        );
    }

    @Test
    @DisplayName("An empty registration should be rejected")
    void shouldRejectEmptyRegistration() {
        assertThrows(
                InitializationException.class,
                () -> new Vehicle("   ", VALID_BRAND, VALID_YEAR, VALID_MILEAGE)
        );
    }

    @Test
    @DisplayName("Registration should be converted to uppercase and trimmed")
    void shouldNormalizeRegistration() throws InitializationException {
        Vehicle vehicle = new Vehicle(
                "  fr 123456  ", VALID_BRAND, VALID_YEAR, VALID_MILEAGE
        );

        assertEquals("FR 123456", vehicle.getRegistration());
    }

    // ---------- Constructor validation: brand ----------

    @Test
    @DisplayName("A brand shorter than 2 characters should be rejected")
    void shouldRejectShortBrand() {
        assertThrows(
                InitializationException.class,
                () -> new Vehicle(VALID_REGISTRATION, "A", VALID_YEAR, VALID_MILEAGE)
        );
    }

    @Test
    @DisplayName("A null brand should be rejected")
    void shouldRejectNullBrand() {
        assertThrows(
                InitializationException.class,
                () -> new Vehicle(VALID_REGISTRATION, null, VALID_YEAR, VALID_MILEAGE)
        );
    }

    @Test
    @DisplayName("Brand should be trimmed")
    void shouldNormalizeBrand() throws InitializationException {
        Vehicle vehicle = new Vehicle(
                VALID_REGISTRATION, "  Mercedes  ", VALID_YEAR, VALID_MILEAGE
        );

        assertEquals("Mercedes", vehicle.getBrand());
    }

    // ---------- Constructor validation: year ----------

    @Test
    @DisplayName("A year before 1886 should be rejected")
    void shouldRejectYearBefore1886() {
        assertThrows(
                InitializationException.class,
                () -> new Vehicle(VALID_REGISTRATION, VALID_BRAND, 1885, VALID_MILEAGE)
        );
    }

    @Test
    @DisplayName("A future year should be rejected")
    void shouldRejectFutureYear() {
        int futureYear = java.time.Year.now().getValue() + 1;

        assertThrows(
                InitializationException.class,
                () -> new Vehicle(
                        VALID_REGISTRATION, VALID_BRAND, futureYear, VALID_MILEAGE
                )
        );
    }

    @Test
    @DisplayName("The year 1886 should be accepted")
    void shouldAcceptYear1886() throws InitializationException {
        Vehicle vehicle = new Vehicle(
                VALID_REGISTRATION, VALID_BRAND, 1886, VALID_MILEAGE
        );

        assertEquals(1886, vehicle.getYear());
    }

    // ---------- Constructor validation: mileage ----------

    @Test
    @DisplayName("A negative mileage should be rejected")
    void shouldRejectNegativeMileage() {
        assertThrows(
                InitializationException.class,
                () -> new Vehicle(VALID_REGISTRATION, VALID_BRAND, VALID_YEAR, -1)
        );
    }

    @Test
    @DisplayName("A zero mileage should be accepted")
    void shouldAcceptZeroMileage() throws InitializationException {
        Vehicle vehicle = new Vehicle(
                VALID_REGISTRATION, VALID_BRAND, VALID_YEAR, 0
        );

        assertEquals(0, vehicle.getMileage());
    }

    // ---------- Setters ----------

    @Test
    @DisplayName("Registration should be updated")
    void shouldSetRegistration() throws InitializationException {
        Vehicle vehicle = createVehicle();

        vehicle.setRegistration("VD 654321");

        assertEquals("VD 654321", vehicle.getRegistration());
    }

    @Test
    @DisplayName("Brand should be updated")
    void shouldSetBrand() throws InitializationException {
        Vehicle vehicle = createVehicle();

        vehicle.setBrand("Toyota");

        assertEquals("Toyota", vehicle.getBrand());
    }

    @Test
    @DisplayName("Year should be updated")
    void shouldSetYear() throws InitializationException {
        Vehicle vehicle = createVehicle();

        vehicle.setYear(2022);

        assertEquals(2022, vehicle.getYear());
    }

    @Test
    @DisplayName("Mileage should be updated")
    void shouldSetMileage() throws InitializationException {
        Vehicle vehicle = createVehicle();

        vehicle.setMileage(130000);

        assertEquals(130000, vehicle.getMileage());
    }

    @Test
    @DisplayName("A negative mileage should be rejected when setting")
    void shouldRejectNegativeMileageWhenSetting() throws InitializationException {
        Vehicle vehicle = createVehicle();

        assertThrows(
                InitializationException.class,
                () -> vehicle.setMileage(-1)
        );
    }

    // ---------- Test helper ----------

    private Vehicle createVehicle() throws InitializationException {
        return new Vehicle(
                VALID_REGISTRATION,
                VALID_BRAND,
                VALID_YEAR,
                VALID_MILEAGE
        );
    }
}