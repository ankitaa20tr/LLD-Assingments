public class DisciplinaryRule implements EligibilityRule {
    @Override
    public String getFailureReason(StudentProfile profile) {
        if (profile.disciplinaryFlag != LegacyFlags.NONE) return "disciplinary flag present";
        return null;
    }
}
