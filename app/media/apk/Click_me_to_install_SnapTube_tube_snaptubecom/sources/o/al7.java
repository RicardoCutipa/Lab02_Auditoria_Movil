package o;
/* loaded from: classes5.dex */
public abstract class al7 extends cl7 {
    public static final long g = wd8.a(al7.class, "consumerIndex");
    private volatile long consumerIndex;

    public al7(int i) {
        super(i);
    }

    public final boolean j(long j, long j2) {
        return wd8.a.compareAndSwapLong(this, g, j, j2);
    }

    public final long k() {
        return this.consumerIndex;
    }
}
