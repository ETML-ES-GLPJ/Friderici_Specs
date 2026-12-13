package ch.etml.es.library.person;

import ch.etml.es.library.person.PersonException.InitializationException;
import ch.etml.es.library.reservation.ReservationException;
import ch.etml.es.library.vehicle.Vehicle;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Driver extends Person {

    private final boolean truckLicence;
    private final List<Vehicle> reservedTrucks = new ArrayList<>();

    public Driver(
            String firstname,
            String lastname,
            LocalDate dateOfBirth,
            boolean truckLicence) throws InitializationException {
        super(firstname, lastname, dateOfBirth);
        this.truckLicence = truckLicence;
    }

    public boolean hasTruckLicence() {
        return this.truckLicence;
    }

    public void reserveTruck(Vehicle truck) throws ReservationException {
        if (!this.truckLicence) {
            throw new ReservationException("a truck licence is required to reserve a truck");
        }
        if (truck == null) {
            throw new ReservationException("truck must not be null");
        }
        this.reservedTrucks.add(truck);
    }

    public List<Vehicle> getReservedTrucks() {
        return Collections.unmodifiableList(this.reservedTrucks);
    }
}