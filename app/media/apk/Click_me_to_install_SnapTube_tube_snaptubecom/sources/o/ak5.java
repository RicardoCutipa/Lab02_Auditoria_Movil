package o;

import java.io.OutputStream;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes5.dex */
public final class ak5 implements zc7 {
    public final OutputStream a;
    public final l38 b;

    public ak5(OutputStream outputStream, l38 l38Var) {
        cr3.f(outputStream, "out");
        cr3.f(l38Var, PubnativeInsightCrashModel.ERROR_TIMEOUT);
        this.a = outputStream;
        this.b = l38Var;
    }

    @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // o.zc7, java.io.Flushable
    public void flush() {
        this.a.flush();
    }

    @Override // o.zc7
    public void s(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "source");
        qe9.b(qd0Var.x(), 0L, j);
        while (j > 0) {
            this.b.f();
            k17 k17Var = qd0Var.a;
            cr3.c(k17Var);
            int min = (int) Math.min(j, k17Var.c - k17Var.b);
            this.a.write(k17Var.a, k17Var.b, min);
            k17Var.b += min;
            long j2 = min;
            j -= j2;
            qd0Var.w(qd0Var.x() - j2);
            if (k17Var.b == k17Var.c) {
                qd0Var.a = k17Var.b();
                p17.b(k17Var);
            }
        }
    }

    @Override // o.zc7
    public l38 timeout() {
        return this.b;
    }

    public String toString() {
        return "sink(" + this.a + ')';
    }
}
