package i5;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import q5.f;
import q5.q;
import q5.w;
import q5.x;
/* compiled from: CacheInterceptor.java */
/* loaded from: classes.dex */
public final class a implements w {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1979a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f1980b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q5.e f1981c;

    public a(f fVar, c cVar, q qVar) {
        this.f1980b = fVar;
        this.f1981c = qVar;
    }

    @Override // q5.w
    public final x c() {
        return this.f1980b.c();
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z5;
        if (!this.f1979a) {
            try {
                z5 = h5.c.r(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                z5 = false;
            }
            if (!z5) {
                this.f1979a = true;
                throw null;
            }
        }
        this.f1980b.close();
    }

    @Override // q5.w
    public final long p(q5.d dVar, long j6) {
        try {
            long p2 = this.f1980b.p(dVar, j6);
            if (p2 == -1) {
                if (!this.f1979a) {
                    this.f1979a = true;
                    this.f1981c.close();
                }
                return -1L;
            }
            dVar.u(this.f1981c.b(), dVar.f4140b - p2, p2);
            this.f1981c.q();
            return p2;
        } catch (IOException e) {
            if (!this.f1979a) {
                this.f1979a = true;
                throw null;
            }
            throw e;
        }
    }
}
