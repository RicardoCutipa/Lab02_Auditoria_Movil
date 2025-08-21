package q5;

import java.io.IOException;
import java.io.InputStream;
/* compiled from: Okio.java */
/* loaded from: classes.dex */
public final class n implements w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f4157a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InputStream f4158b;

    public n(InputStream inputStream, x xVar) {
        this.f4157a = xVar;
        this.f4158b = inputStream;
    }

    @Override // q5.w
    public final x c() {
        return this.f4157a;
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4158b.close();
    }

    @Override // q5.w
    public final long p(d dVar, long j6) {
        int i6 = (j6 > 0L ? 1 : (j6 == 0L ? 0 : -1));
        if (i6 >= 0) {
            if (i6 == 0) {
                return 0L;
            }
            boolean z5 = true;
            try {
                this.f4157a.f();
                s L = dVar.L(1);
                int read = this.f4158b.read(L.f4167a, L.f4169c, (int) Math.min(j6, 8192 - L.f4169c));
                if (read == -1) {
                    return -1L;
                }
                L.f4169c += read;
                long j7 = read;
                dVar.f4140b += j7;
                return j7;
            } catch (AssertionError e) {
                if ((e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) ? false : false) {
                    throw new IOException(e);
                }
                throw e;
            }
        }
        throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("source(");
        c6.append(this.f4158b);
        c6.append(")");
        return c6.toString();
    }
}
