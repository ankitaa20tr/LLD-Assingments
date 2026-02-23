public class CreditsRule implements EligibilityRule {
    private final int minCredits;

    public CreditsRule(int minCredits) { this.minCredits = minCredits; }

    @Override
    public String getFailureReason(StudentProfile profile) {
        if (profile.earnedCredits < minCredits) return "credits below 20";
        return null;
    }
}
