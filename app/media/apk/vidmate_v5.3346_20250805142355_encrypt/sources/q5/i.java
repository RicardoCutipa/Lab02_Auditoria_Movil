package q5;

import m5.p;
/* compiled from: ForwardingSource.java */
/* loaded from: classes.dex */
public abstract class i implements w {

    /* renamed from: a  reason: collision with root package name */
    public final w f4146a;

    public i(p.b bVar) {
        if (bVar != null) {
            this.f4146a = bVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // q5.w
    public final x c() {
        return this.f4146a.c();
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4146a.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + "(" + this.f4146a.toString() + ")";
    }
}
