package pl.umk.mkasprowicz.michallesniak.bookbyteserver.error;

import lombok.Data;
import java.util.HashMap;

@Data
public class ValidationError {
    private long timestamp;

    private int status;

    private String error;

    private int numberOfWrongFields;

    private HashMap<String, String> fields;

    public ValidationError(long timestamp, int status, String error, int numberOfWrongFields, HashMap<String, String> fields) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.numberOfWrongFields = numberOfWrongFields;
        this.fields = fields;
    }
}
