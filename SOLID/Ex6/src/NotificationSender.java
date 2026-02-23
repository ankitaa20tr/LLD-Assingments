/**
 * Base contract: send(n) does not throw. n must not be null.
 * Subtypes must accept any valid Notification; channel-specific validation
 * should be handled internally (e.g. log and skip) rather than throwing.
 */
public abstract class NotificationSender {
    protected final AuditLog audit;
    protected NotificationSender(AuditLog audit) { this.audit = audit; }
    public abstract void send(Notification n);
}
