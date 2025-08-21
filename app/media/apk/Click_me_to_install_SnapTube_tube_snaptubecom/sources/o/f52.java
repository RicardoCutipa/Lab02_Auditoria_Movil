package o;
/* loaded from: classes5.dex */
public abstract class f52 {
    public static final vt7 a = new vt7("REMOVED_TASK");
    public static final vt7 b = new vt7("CLOSED_EMPTY");

    public static final long c(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j;
    }
}
