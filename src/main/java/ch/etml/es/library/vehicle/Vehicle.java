package ch.etml.es.library.vehicle;

import ch.etml.es.library.vehicle.VehicleException.InitializationException;

public class Vehicle {

    private String registration;
    private String brand;
    private int year;
    private int mileage;

    public Vehicle(
            String registration,
            String brand,
            int year,
            int mileage)
            throws InitializationException {

        setRegistration(registration);
        setBrand(brand);
        setYear(year);
        setMileage(mileage);
    }

    // ---------- Getters ----------

    public String getRegistration() {

        return this.registration;
    }

    public String getBrand() {

        return this.brand;
    }

    public int getYear() {

        return this.year;
    }

    public int getMileage() {

        return this.mileage;
    }

    // ---------- Setters ----------

    public void setRegistration(String registration)
            throws InitializationException {

        if (registration == null || registration.isBlank()) {
            throw new InitializationException(
                    "registration cannot be null or empty"
            );
        }

        this.registration = registration.strip().toUpperCase();
    }

    public void setBrand(String brand)
            throws InitializationException {

        if (brand == null || brand.strip().length() < 2) {
            throw new InitializationException(
                    "brand must contain at least 2 characters"
            );
        }

        this.brand = brand.strip();
    }

    public void setYear(int year)
            throws InitializationException {

        if (year < 1886 || year > java.time.Year.now().getValue()) {
            throw new InitializationException(
                    "year must be between 1886 and the current year"
            );
        }

        this.year = year;
    }

    public void setMileage(int mileage)
            throws InitializationException {

        if (mileage < 0) {
            throw new InitializationException(
                    "km must be bigger then 0"
            );
        }

        this.mileage = mileage;
    }
}