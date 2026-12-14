package ch.etml.es.library.reservation;

import ch.etml.es.library.person.PersonException;

public class ReservationException extends PersonException {

    public ReservationException(String message){
        super(message);
    }
}