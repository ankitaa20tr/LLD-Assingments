/**
 * Base contract: export(req) does not throw; req must not be null.
 * If the exporter cannot handle the request, return an ExportResult with error set.
 * No subtype may tighten preconditions (e.g. reject valid req that base accepts).
 */
public abstract class Exporter {
    public abstract ExportResult export(ExportRequest req);
}
