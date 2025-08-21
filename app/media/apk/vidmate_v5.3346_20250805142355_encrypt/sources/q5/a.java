package q5;

import java.io.IOException;
/* compiled from: AsyncTimeout.java */
/* loaded from: classes.dex */
public final class a implements v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f4129a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f4130b;

    public a(o oVar, m mVar) {
        this.f4130b = oVar;
        this.f4129a = mVar;
    }

    @Override // q5.v
    public final x c() {
        return this.f4130b;
    }

    @Override // q5.v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4130b.i();
        try {
            try {
                this.f4129a.close();
                this.f4130b.k(true);
            } catch (IOException e) {
                throw this.f4130b.j(e);
            }
        } catch (Throwable th) {
            this.f4130b.k(false);
            throw th;
        }
    }

    @Override // q5.v
    public final void d(d dVar, long j6) {
        y.a(dVar.f4140b, 0L, j6);
        while (true) {
            long j7 = 0;
            if (j6 > 0) {
                s sVar = dVar.f4139a;
                while (true) {
                    if (j7 >= 65536) {
                        break;
                    }
                    j7 += sVar.f4169c - sVar.f4168b;
                    if (j7 >= j6) {
                        j7 = j6;
                        break;
                    }
                    sVar = sVar.f4171f;
                }
                this.f4130b.i();
                try {
                    try {
                        this.f4129a.d(dVar, j7);
                        j6 -= j7;
                        this.f4130b.k(true);
                    } catch (IOException e) {
                        throw this.f4130b.j(e);
                    }
                } catch (Throwable th) {
                    this.f4130b.k(false);
                    throw th;
                }
            } else {
                return;
            }
        }
    }

    @Override // q5.v, java.io.Flushable
    public final void flush() {
        this.f4130b.i();
        try {
            try {
                this.f4129a.flush();
                this.f4130b.k(true);
            } catch (IOException e) {
                throw this.f4130b.j(e);
            }
        } catch (Throwable th) {
            this.f4130b.k(false);
            throw th;
        }
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("AsyncTimeout.sink(");
        c6.append(this.f4129a);
        c6.append(")");
        return c6.toString();
    }
}
