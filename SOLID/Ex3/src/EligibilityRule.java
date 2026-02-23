public interface EligibilityRule {
    /** Returns failure reason if rule fails, null if student passes this rule. */
    String getFailureReason(StudentProfile profile);
}
