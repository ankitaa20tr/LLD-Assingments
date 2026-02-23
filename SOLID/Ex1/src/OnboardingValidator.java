import java.util.ArrayList;
import java.util.List;

public class OnboardingValidator {
    private static final List<String> ALLOWED_PROGRAMS = List.of("CSE", "AI", "SWE");

    public ValidationResult validate(ParsedInput input) {
        List<String> errors = new ArrayList<>();
        if (input.name.isBlank()) errors.add("name is required");
        if (input.email.isBlank() || !input.email.contains("@")) errors.add("email is invalid");
        if (input.phone.isBlank() || !input.phone.chars().allMatch(Character::isDigit)) errors.add("phone is invalid");
        if (!ALLOWED_PROGRAMS.contains(input.program)) errors.add("program is invalid");
        return errors.isEmpty() ? ValidationResult.success() : ValidationResult.failure(errors);
    }
}
