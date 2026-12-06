package ch.etml.es.library.person;

public class PersonException extends Exception {

    public PersonException(String message){
        super(message);
    }

    public static class InitializationException extends PersonException {

        public InitializationException(String message) {
            super(message);
        }
    }
}