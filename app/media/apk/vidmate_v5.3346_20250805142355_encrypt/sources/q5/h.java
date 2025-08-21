package q5;
/* compiled from: ForwardingSink.java */
/* loaded from: classes.dex */
public abstract class h implements v {

    /* renamed from: a  reason: collision with root package name */
    public final v f4145a;

    public h(v vVar) {
        if (vVar != null) {
            this.f4145a = vVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // q5.v
    public final x c() {
        return this.f4145a.c();
    }

    @Override // q5.v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4145a.close();
    }

    @Override // q5.v, java.io.Flushable
    public final void flush() {
        this.f4145a.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + "(" + this.f4145a.toString() + ")";
    }
}
