package o;
/* loaded from: classes5.dex */
public final class ai1 extends ku6 {
    public static final ai1 i = new ai1();

    public ai1() {
        super(bz7.b, bz7.c, bz7.d, "DefaultDispatcher");
    }

    @Override // o.ku6, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Default";
    }
}
