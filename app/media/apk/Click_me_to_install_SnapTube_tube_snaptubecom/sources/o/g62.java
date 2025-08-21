package o;

import androidx.core.app.NotificationCompat;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.IOException;
import java.net.ProtocolException;
import o.cd6;
import o.gk6;
import okhttp3.internal.connection.RealConnection;
/* loaded from: classes5.dex */
public final class g62 {
    public final oc6 a;
    public final a52 b;
    public final i62 c;
    public final h62 d;
    public boolean e;
    public final RealConnection f;

    /* loaded from: classes5.dex */
    public final class a extends eq2 {
        public final long b;
        public boolean c;
        public long d;
        public boolean e;
        public final /* synthetic */ g62 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g62 g62Var, zc7 zc7Var, long j) {
            super(zc7Var);
            cr3.f(g62Var, "this$0");
            cr3.f(zc7Var, "delegate");
            this.f = g62Var;
            this.b = j;
        }

        private final IOException a(IOException iOException) {
            if (this.c) {
                return iOException;
            }
            this.c = true;
            return this.f.a(this.d, false, true, iOException);
        }

        @Override // o.eq2, o.zc7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            this.e = true;
            long j = this.b;
            if (j != -1 && this.d != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // o.eq2, o.zc7, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // o.eq2, o.zc7
        public void s(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "source");
            if (!this.e) {
                long j2 = this.b;
                if (j2 != -1 && this.d + j > j2) {
                    throw new ProtocolException("expected " + this.b + " bytes but received " + (this.d + j));
                }
                try {
                    super.s(qd0Var, j);
                    this.d += j;
                    return;
                } catch (IOException e) {
                    throw a(e);
                }
            }
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }
    }

    /* loaded from: classes5.dex */
    public final class b extends fq2 {
        public final long a;
        public long b;
        public boolean c;
        public boolean d;
        public boolean e;
        public final /* synthetic */ g62 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(g62 g62Var, bi7 bi7Var, long j) {
            super(bi7Var);
            cr3.f(g62Var, "this$0");
            cr3.f(bi7Var, "delegate");
            this.f = g62Var;
            this.a = j;
            this.c = true;
            if (j == 0) {
                a(null);
            }
        }

        public final IOException a(IOException iOException) {
            if (this.d) {
                return iOException;
            }
            this.d = true;
            if (iOException == null && this.c) {
                this.c = false;
                this.f.i().w(this.f.g());
            }
            return this.f.a(this.b, true, false, iOException);
        }

        @Override // o.fq2, o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            this.e = true;
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // o.fq2, o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            if (!this.e) {
                try {
                    long read = delegate().read(qd0Var, j);
                    if (this.c) {
                        this.c = false;
                        this.f.i().w(this.f.g());
                    }
                    if (read == -1) {
                        a(null);
                        return -1L;
                    }
                    long j2 = this.b + read;
                    long j3 = this.a;
                    if (j3 != -1 && j2 > j3) {
                        throw new ProtocolException("expected " + this.a + " bytes but received " + j2);
                    }
                    this.b = j2;
                    if (j2 == j3) {
                        a(null);
                    }
                    return read;
                } catch (IOException e) {
                    throw a(e);
                }
            }
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }
    }

    public g62(oc6 oc6Var, a52 a52Var, i62 i62Var, h62 h62Var) {
        cr3.f(oc6Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(a52Var, "eventListener");
        cr3.f(i62Var, "finder");
        cr3.f(h62Var, Format.Fields.CODEC);
        this.a = oc6Var;
        this.b = a52Var;
        this.c = i62Var;
        this.d = h62Var;
        this.f = h62Var.b();
    }

    public final IOException a(long j, boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            t(iOException);
        }
        if (z2) {
            if (iOException != null) {
                this.b.s(this.a, iOException);
            } else {
                this.b.q(this.a, j);
            }
        }
        if (z) {
            if (iOException != null) {
                this.b.x(this.a, iOException);
            } else {
                this.b.v(this.a, j);
            }
        }
        return this.a.s(this, z2, z, iOException);
    }

    public final void b() {
        this.d.cancel();
    }

    public final zc7 c(di6 di6Var, boolean z) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        this.e = z;
        fi6 a2 = di6Var.a();
        cr3.c(a2);
        long contentLength = a2.contentLength();
        this.b.r(this.a);
        return new a(this, this.d.a(di6Var, contentLength), contentLength);
    }

    public final void d() {
        this.d.cancel();
        this.a.s(this, true, true, null);
    }

    public final void e() {
        try {
            this.d.finishRequest();
        } catch (IOException e) {
            this.b.s(this.a, e);
            t(e);
            throw e;
        }
    }

    public final void f() {
        try {
            this.d.flushRequest();
        } catch (IOException e) {
            this.b.s(this.a, e);
            t(e);
            throw e;
        }
    }

    public final oc6 g() {
        return this.a;
    }

    public final RealConnection h() {
        return this.f;
    }

    public final a52 i() {
        return this.b;
    }

    public final i62 j() {
        return this.c;
    }

    public final boolean k() {
        return !cr3.a(this.c.d().l().i(), this.f.z().a().l().i());
    }

    public final boolean l() {
        return this.e;
    }

    public final cd6.d m() {
        this.a.z();
        return this.d.b().w(this);
    }

    public final void n() {
        this.d.b().y();
    }

    public final void o() {
        this.a.s(this, true, false, null);
    }

    public final hk6 p(gk6 gk6Var) {
        cr3.f(gk6Var, "response");
        try {
            String o2 = gk6.o(gk6Var, "Content-Type", null, 2, null);
            long e = this.d.e(gk6Var);
            return new tc6(o2, e, se5.d(new b(this, this.d.c(gk6Var), e)));
        } catch (IOException e2) {
            this.b.x(this.a, e2);
            t(e2);
            throw e2;
        }
    }

    public final gk6.a q(boolean z) {
        try {
            gk6.a readResponseHeaders = this.d.readResponseHeaders(z);
            if (readResponseHeaders != null) {
                readResponseHeaders.m(this);
            }
            return readResponseHeaders;
        } catch (IOException e) {
            this.b.x(this.a, e);
            t(e);
            throw e;
        }
    }

    public final void r(gk6 gk6Var) {
        cr3.f(gk6Var, "response");
        this.b.y(this.a, gk6Var);
    }

    public final void s() {
        this.b.z(this.a);
    }

    public final void t(IOException iOException) {
        this.c.h(iOException);
        this.d.b().F(this.a, iOException);
    }

    public final void u() {
        a(-1L, true, true, null);
    }

    public final void v(di6 di6Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        try {
            this.b.u(this.a);
            this.d.d(di6Var);
            this.b.t(this.a, di6Var);
        } catch (IOException e) {
            this.b.s(this.a, e);
            t(e);
            throw e;
        }
    }
}
