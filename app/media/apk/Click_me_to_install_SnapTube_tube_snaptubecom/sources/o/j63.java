package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.text.StringsKt__StringsKt;
import o.gk6;
import okhttp3.internal.connection.RealConnection;
/* loaded from: classes5.dex */
public final class j63 implements h62 {
    public static final d h = new d(null);
    public final ee5 a;
    public final RealConnection b;
    public final ud0 c;
    public final td0 d;
    public int e;
    public final c23 f;
    public b23 g;

    /* loaded from: classes5.dex */
    public abstract class a implements bi7 {
        public final iq2 a;
        public boolean b;
        public final /* synthetic */ j63 c;

        public a(j63 j63Var) {
            cr3.f(j63Var, "this$0");
            this.c = j63Var;
            this.a = new iq2(j63Var.c.timeout());
        }

        public final boolean a() {
            return this.b;
        }

        public final void b() {
            if (this.c.e == 6) {
                return;
            }
            if (this.c.e == 5) {
                this.c.o(this.a);
                this.c.e = 6;
                return;
            }
            throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(this.c.e)));
        }

        public final void c(boolean z) {
            this.b = z;
        }

        @Override // o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            try {
                return this.c.c.read(qd0Var, j);
            } catch (IOException e) {
                this.c.b().y();
                b();
                throw e;
            }
        }

        @Override // o.bi7
        public l38 timeout() {
            return this.a;
        }
    }

    /* loaded from: classes5.dex */
    public final class b implements zc7 {
        public final iq2 a;
        public boolean b;
        public final /* synthetic */ j63 c;

        public b(j63 j63Var) {
            cr3.f(j63Var, "this$0");
            this.c = j63Var;
            this.a = new iq2(j63Var.d.timeout());
        }

        @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.d.writeUtf8("0\r\n\r\n");
            this.c.o(this.a);
            this.c.e = 3;
        }

        @Override // o.zc7, java.io.Flushable
        public synchronized void flush() {
            if (this.b) {
                return;
            }
            this.c.d.flush();
        }

        @Override // o.zc7
        public void s(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "source");
            if (!this.b) {
                if (j == 0) {
                    return;
                }
                this.c.d.writeHexadecimalUnsignedLong(j);
                this.c.d.writeUtf8("\r\n");
                this.c.d.s(qd0Var, j);
                this.c.d.writeUtf8("\r\n");
                return;
            }
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }

        @Override // o.zc7
        public l38 timeout() {
            return this.a;
        }
    }

    /* loaded from: classes5.dex */
    public final class c extends a {
        public final m73 d;
        public long e;
        public boolean f;
        public final /* synthetic */ j63 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(j63 j63Var, m73 m73Var) {
            super(j63Var);
            cr3.f(j63Var, "this$0");
            cr3.f(m73Var, "url");
            this.g = j63Var;
            this.d = m73Var;
            this.e = -1L;
            this.f = true;
        }

        @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f && !si8.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.g.b().y();
                b();
            }
            c(true);
        }

        public final void d() {
            if (this.e != -1) {
                this.g.c.readUtf8LineStrict();
            }
            try {
                this.e = this.g.c.readHexadecimalUnsignedLong();
                String obj = StringsKt__StringsKt.a1(this.g.c.readUtf8LineStrict()).toString();
                if (this.e >= 0 && (obj.length() <= 0 || wq7.M(obj, ";", false, 2, null))) {
                    if (this.e == 0) {
                        this.f = false;
                        j63 j63Var = this.g;
                        j63Var.g = j63Var.f.a();
                        ee5 ee5Var = this.g.a;
                        cr3.c(ee5Var);
                        q51 n = ee5Var.n();
                        m73 m73Var = this.d;
                        b23 b23Var = this.g.g;
                        cr3.c(b23Var);
                        d73.f(n, m73Var, b23Var);
                        b();
                        return;
                    }
                    return;
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.e + obj + '\"');
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // o.j63.a, o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            if (j >= 0) {
                if (!a()) {
                    if (!this.f) {
                        return -1L;
                    }
                    long j2 = this.e;
                    if (j2 == 0 || j2 == -1) {
                        d();
                        if (!this.f) {
                            return -1L;
                        }
                    }
                    long read = super.read(qd0Var, Math.min(j, this.e));
                    if (read != -1) {
                        this.e -= read;
                        return read;
                    }
                    this.g.b().y();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    b();
                    throw protocolException;
                }
                throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
            }
            throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
        }
    }

    /* loaded from: classes5.dex */
    public static final class d {
        public d() {
        }

        public /* synthetic */ d(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public final class e extends a {
        public long d;
        public final /* synthetic */ j63 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(j63 j63Var, long j) {
            super(j63Var);
            cr3.f(j63Var, "this$0");
            this.e = j63Var;
            this.d = j;
            if (j == 0) {
                b();
            }
        }

        @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.d != 0 && !si8.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.e.b().y();
                b();
            }
            c(true);
        }

        @Override // o.j63.a, o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            if (j >= 0) {
                if (!a()) {
                    long j2 = this.d;
                    if (j2 == 0) {
                        return -1L;
                    }
                    long read = super.read(qd0Var, Math.min(j2, j));
                    if (read != -1) {
                        long j3 = this.d - read;
                        this.d = j3;
                        if (j3 == 0) {
                            b();
                        }
                        return read;
                    }
                    this.e.b().y();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    b();
                    throw protocolException;
                }
                throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
            }
            throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
        }
    }

    /* loaded from: classes5.dex */
    public final class f implements zc7 {
        public final iq2 a;
        public boolean b;
        public final /* synthetic */ j63 c;

        public f(j63 j63Var) {
            cr3.f(j63Var, "this$0");
            this.c = j63Var;
            this.a = new iq2(j63Var.d.timeout());
        }

        @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.o(this.a);
            this.c.e = 3;
        }

        @Override // o.zc7, java.io.Flushable
        public void flush() {
            if (this.b) {
                return;
            }
            this.c.d.flush();
        }

        @Override // o.zc7
        public void s(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "source");
            if (!this.b) {
                si8.l(qd0Var.x(), 0L, j);
                this.c.d.s(qd0Var, j);
                return;
            }
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }

        @Override // o.zc7
        public l38 timeout() {
            return this.a;
        }
    }

    /* loaded from: classes5.dex */
    public final class g extends a {
        public boolean d;
        public final /* synthetic */ j63 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(j63 j63Var) {
            super(j63Var);
            cr3.f(j63Var, "this$0");
            this.e = j63Var;
        }

        @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.d) {
                b();
            }
            c(true);
        }

        @Override // o.j63.a, o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            if (j >= 0) {
                if (!a()) {
                    if (this.d) {
                        return -1L;
                    }
                    long read = super.read(qd0Var, j);
                    if (read == -1) {
                        this.d = true;
                        b();
                        return -1L;
                    }
                    return read;
                }
                throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
            }
            throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
        }
    }

    public j63(ee5 ee5Var, RealConnection realConnection, ud0 ud0Var, td0 td0Var) {
        cr3.f(realConnection, "connection");
        cr3.f(ud0Var, "source");
        cr3.f(td0Var, "sink");
        this.a = ee5Var;
        this.b = realConnection;
        this.c = ud0Var;
        this.d = td0Var;
        this.f = new c23(ud0Var);
    }

    @Override // o.h62
    public zc7 a(di6 di6Var, long j) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        if (di6Var.a() != null && di6Var.a().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (p(di6Var)) {
            return r();
        }
        if (j != -1) {
            return u();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // o.h62
    public RealConnection b() {
        return this.b;
    }

    @Override // o.h62
    public bi7 c(gk6 gk6Var) {
        cr3.f(gk6Var, "response");
        if (!d73.b(gk6Var)) {
            return t(0L);
        }
        if (q(gk6Var)) {
            return s(gk6Var.Z().k());
        }
        long v = si8.v(gk6Var);
        if (v != -1) {
            return t(v);
        }
        return v();
    }

    @Override // o.h62
    public void cancel() {
        b().d();
    }

    @Override // o.h62
    public void d(di6 di6Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        qi6 qi6Var = qi6.a;
        Proxy.Type type = b().z().b().type();
        cr3.e(type, "connection.route().proxy.type()");
        x(di6Var.f(), qi6Var.a(di6Var, type));
    }

    @Override // o.h62
    public long e(gk6 gk6Var) {
        cr3.f(gk6Var, "response");
        if (!d73.b(gk6Var)) {
            return 0L;
        }
        if (q(gk6Var)) {
            return -1L;
        }
        return si8.v(gk6Var);
    }

    @Override // o.h62
    public void finishRequest() {
        this.d.flush();
    }

    @Override // o.h62
    public void flushRequest() {
        this.d.flush();
    }

    public final void o(iq2 iq2Var) {
        l38 i = iq2Var.i();
        iq2Var.j(l38.e);
        i.a();
        i.b();
    }

    public final boolean p(di6 di6Var) {
        return wq7.x("chunked", di6Var.d("Transfer-Encoding"), true);
    }

    public final boolean q(gk6 gk6Var) {
        return wq7.x("chunked", gk6.o(gk6Var, "Transfer-Encoding", null, 2, null), true);
    }

    public final zc7 r() {
        int i = this.e;
        if (i == 1) {
            this.e = 2;
            return new b(this);
        }
        throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(i)).toString());
    }

    @Override // o.h62
    public gk6.a readResponseHeaders(boolean z) {
        int i = this.e;
        if (i != 1 && i != 3) {
            throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(i)).toString());
        }
        try {
            no7 a2 = no7.d.a(this.f.b());
            gk6.a l = new gk6.a().q(a2.a).g(a2.b).n(a2.c).l(this.f.a());
            if (z && a2.b == 100) {
                return null;
            }
            if (a2.b == 100) {
                this.e = 3;
                return l;
            }
            this.e = 4;
            return l;
        } catch (EOFException e2) {
            throw new IOException(cr3.o("unexpected end of stream on ", b().z().a().l().u()), e2);
        }
    }

    public final bi7 s(m73 m73Var) {
        int i = this.e;
        if (i == 4) {
            this.e = 5;
            return new c(this, m73Var);
        }
        throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(i)).toString());
    }

    public final bi7 t(long j) {
        int i = this.e;
        if (i == 4) {
            this.e = 5;
            return new e(this, j);
        }
        throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(i)).toString());
    }

    public final zc7 u() {
        int i = this.e;
        if (i == 1) {
            this.e = 2;
            return new f(this);
        }
        throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(i)).toString());
    }

    public final bi7 v() {
        int i = this.e;
        if (i == 4) {
            this.e = 5;
            b().y();
            return new g(this);
        }
        throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(i)).toString());
    }

    public final void w(gk6 gk6Var) {
        cr3.f(gk6Var, "response");
        long v = si8.v(gk6Var);
        if (v == -1) {
            return;
        }
        bi7 t = t(v);
        si8.M(t, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        t.close();
    }

    public final void x(b23 b23Var, String str) {
        cr3.f(b23Var, Format.Fields.HEADERS);
        cr3.f(str, "requestLine");
        int i = this.e;
        if (i == 0) {
            this.d.writeUtf8(str).writeUtf8("\r\n");
            int size = b23Var.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.d.writeUtf8(b23Var.b(i2)).writeUtf8(": ").writeUtf8(b23Var.g(i2)).writeUtf8("\r\n");
            }
            this.d.writeUtf8("\r\n");
            this.e = 1;
            return;
        }
        throw new IllegalStateException(cr3.o("state: ", Integer.valueOf(i)).toString());
    }
}
