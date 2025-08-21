package q5;

import java.io.OutputStream;
/* compiled from: Okio.java */
/* loaded from: classes.dex */
public final class m implements v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f4155a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OutputStream f4156b;

    public m(OutputStream outputStream, o oVar) {
        this.f4155a = oVar;
        this.f4156b = outputStream;
    }

    @Override // q5.v
    public final x c() {
        return this.f4155a;
    }

    @Override // q5.v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4156b.close();
    }

    @Override // q5.v
    public final void d(d dVar, long j6) {
        y.a(dVar.f4140b, 0L, j6);
        while (j6 > 0) {
            this.f4155a.f();
            s sVar = dVar.f4139a;
            int min = (int) Math.min(j6, sVar.f4169c - sVar.f4168b);
            this.f4156b.write(sVar.f4167a, sVar.f4168b, min);
            int i6 = sVar.f4168b + min;
            sVar.f4168b = i6;
            long j7 = min;
            j6 -= j7;
            dVar.f4140b -= j7;
            if (i6 == sVar.f4169c) {
                dVar.f4139a = sVar.a();
                t.a(sVar);
            }
        }
    }

    @Override // q5.v, java.io.Flushable
    public final void flush() {
        this.f4156b.flush();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("sink(");
        c6.append(this.f4156b);
        c6.append(")");
        return c6.toString();
    }
}
