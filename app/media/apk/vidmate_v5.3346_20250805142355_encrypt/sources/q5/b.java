package q5;

import java.io.IOException;
/* compiled from: AsyncTimeout.java */
/* loaded from: classes.dex */
public final class b implements w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f4131a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f4132b;

    public b(o oVar, n nVar) {
        this.f4132b = oVar;
        this.f4131a = nVar;
    }

    @Override // q5.w
    public final x c() {
        return this.f4132b;
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            try {
                this.f4131a.close();
                this.f4132b.k(true);
            } catch (IOException e) {
                throw this.f4132b.j(e);
            }
        } catch (Throwable th) {
            this.f4132b.k(false);
            throw th;
        }
    }

    @Override // q5.w
    public final long p(d dVar, long j6) {
        this.f4132b.i();
        try {
            try {
                long p2 = this.f4131a.p(dVar, j6);
                this.f4132b.k(true);
                return p2;
            } catch (IOException e) {
                throw this.f4132b.j(e);
            }
        } catch (Throwable th) {
            this.f4132b.k(false);
            throw th;
        }
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("AsyncTimeout.source(");
        c6.append(this.f4131a);
        c6.append(")");
        return c6.toString();
    }
}
