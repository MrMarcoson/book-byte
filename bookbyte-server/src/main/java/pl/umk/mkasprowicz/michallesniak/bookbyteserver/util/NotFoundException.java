package pl.umk.mkasprowicz.michallesniak.bookbyteserver.util;


public class NotFoundException extends RuntimeException {

    public NotFoundException() {
        super();
    }

    public NotFoundException(final String message) {
        super(message);
    }

}
