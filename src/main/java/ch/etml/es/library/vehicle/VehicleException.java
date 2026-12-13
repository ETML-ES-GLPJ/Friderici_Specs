package ch.etml.es.library.vehicle;

public class VehicleException extends Exception {

    public VehicleException(String message){
        super(message);
    }

    public static class InitializationException extends VehicleException {

        public InitializationException(String message) {
            super(message);
        }
    }
}