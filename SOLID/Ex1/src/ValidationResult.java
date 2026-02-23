import java.util.Collections;
import java.util.List;

public class ValidationResult {
    public final boolean ok;
    public final List<String> errors;

    public ValidationResult(boolean ok, List<String> errors) {
        this.ok = ok;
        this.errors = errors != null ? Collections.unmodifiableList(errors) : List.of();
    }

    public static ValidationResult success() {
        return new ValidationResult(true, List.of());
    }

    public static ValidationResult failure(List<String> errors) {
        return new ValidationResult(false, errors);
    }
}
