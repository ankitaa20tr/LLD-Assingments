public class ExportResult {
    public final String contentType;
    public final byte[] bytes;
    /** If non-null, export could not be completed; bytes may be empty. */
    public final String error;

    public ExportResult(String contentType, byte[] bytes) {
        this(contentType, bytes, null);
    }

    public ExportResult(String contentType, byte[] bytes, String error) {
        this.contentType = contentType;
        this.bytes = bytes != null ? bytes : new byte[0];
        this.error = error;
    }
}
