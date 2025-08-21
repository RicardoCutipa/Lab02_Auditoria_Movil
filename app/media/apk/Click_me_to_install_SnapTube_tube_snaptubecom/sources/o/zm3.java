package o;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.IOException;
import java.io.InputStream;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes5.dex */
public class zm3 implements bi7 {
    public final InputStream a;
    public final l38 b;

    public zm3(InputStream inputStream, l38 l38Var) {
        cr3.f(inputStream, MetricTracker.Object.INPUT);
        cr3.f(l38Var, PubnativeInsightCrashModel.ERROR_TIMEOUT);
        this.a = inputStream;
        this.b = l38Var;
    }

    @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // o.bi7
    public long read(qd0 qd0Var, long j) {
        boolean z;
        cr3.f(qd0Var, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return 0L;
        }
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                this.b.f();
                k17 Y = qd0Var.Y(1);
                int read = this.a.read(Y.a, Y.c, (int) Math.min(j, 8192 - Y.c));
                if (read == -1) {
                    if (Y.b == Y.c) {
                        qd0Var.a = Y.b();
                        p17.b(Y);
                        return -1L;
                    }
                    return -1L;
                }
                Y.c += read;
                long j2 = read;
                qd0Var.w(qd0Var.x() + j2);
                return j2;
            } catch (AssertionError e) {
                if (se5.e(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }
        throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
    }

    @Override // o.bi7
    public l38 timeout() {
        return this.b;
    }

    public String toString() {
        return "source(" + this.a + ')';
    }
}
