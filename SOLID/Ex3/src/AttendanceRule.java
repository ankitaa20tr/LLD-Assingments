public class AttendanceRule implements EligibilityRule {
    private final int minAttendancePct;

    public AttendanceRule(int minAttendancePct) { this.minAttendancePct = minAttendancePct; }

    @Override
    public String getFailureReason(StudentProfile profile) {
        if (profile.attendancePct < minAttendancePct) return "attendance below 75";
        return null;
    }
}
