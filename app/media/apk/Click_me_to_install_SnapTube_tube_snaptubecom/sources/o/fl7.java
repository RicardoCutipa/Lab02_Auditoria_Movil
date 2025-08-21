package o;
/* loaded from: classes5.dex */
public abstract class fl7 extends bl7 {
    public static final long f = wd8.a(fl7.class, "producerIndex");
    private volatile long producerIndex;

    public fl7(int i) {
        super(i);
    }

    public final long h() {
        return this.producerIndex;
    }

    public final void i(long j) {
        wd8.a.putOrderedLong(this, f, j);
    }
}
