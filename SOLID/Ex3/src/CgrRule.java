public class CgrRule implements EligibilityRule {
    private final double minCgr;

    public CgrRule(double minCgr) { this.minCgr = minCgr; }

    @Override
    public String getFailureReason(StudentProfile profile) {
        if (profile.cgr < minCgr) return "CGR below 8.0";
        return null;
    }
}
