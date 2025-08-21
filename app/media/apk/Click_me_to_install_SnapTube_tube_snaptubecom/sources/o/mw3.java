package o;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* loaded from: classes2.dex */
public final class mw3 extends sw3 {
    public static final Writer p = new a();
    public static final sv3 q = new sv3(MetricTracker.Action.CLOSED);
    public final List m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public av3 f607o;

    /* loaded from: classes2.dex */
    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public mw3() {
        super(p);
        this.m = new ArrayList();
        this.f607o = lv3.a;
    }

    public final void A0(av3 av3Var) {
        if (this.n != null) {
            if (!av3Var.m() || l()) {
                ((nv3) z0()).p(this.n, av3Var);
            }
            this.n = null;
        } else if (this.m.isEmpty()) {
            this.f607o = av3Var;
        } else {
            av3 z0 = z0();
            if (z0 instanceof ou3) {
                ((ou3) z0).p(av3Var);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // o.sw3
    public sw3 c() {
        ou3 ou3Var = new ou3();
        A0(ou3Var);
        this.m.add(ou3Var);
        return this;
    }

    @Override // o.sw3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.m.isEmpty()) {
            this.m.add(q);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // o.sw3
    public sw3 d() {
        nv3 nv3Var = new nv3();
        A0(nv3Var);
        this.m.add(nv3Var);
        return this;
    }

    @Override // o.sw3
    public sw3 g() {
        if (!this.m.isEmpty() && this.n == null) {
            if (z0() instanceof ou3) {
                List list = this.m;
                list.remove(list.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // o.sw3
    public sw3 k() {
        if (!this.m.isEmpty() && this.n == null) {
            if (z0() instanceof nv3) {
                List list = this.m;
                list.remove(list.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // o.sw3
    public sw3 l0(double d) {
        if (!o() && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
        }
        A0(new sv3(Double.valueOf(d)));
        return this;
    }

    @Override // o.sw3
    public sw3 n0(long j) {
        A0(new sv3(Long.valueOf(j)));
        return this;
    }

    @Override // o.sw3
    public sw3 o0(Boolean bool) {
        if (bool == null) {
            return v();
        }
        A0(new sv3(bool));
        return this;
    }

    @Override // o.sw3
    public sw3 q0(Number number) {
        if (number == null) {
            return v();
        }
        if (!o()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        A0(new sv3(number));
        return this;
    }

    @Override // o.sw3
    public sw3 r0(String str) {
        if (str == null) {
            return v();
        }
        A0(new sv3(str));
        return this;
    }

    @Override // o.sw3
    public sw3 t(String str) {
        Objects.requireNonNull(str, "name == null");
        if (!this.m.isEmpty() && this.n == null) {
            if (z0() instanceof nv3) {
                this.n = str;
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // o.sw3
    public sw3 v() {
        A0(lv3.a);
        return this;
    }

    @Override // o.sw3
    public sw3 w0(boolean z) {
        A0(new sv3(Boolean.valueOf(z)));
        return this;
    }

    public av3 y0() {
        if (this.m.isEmpty()) {
            return this.f607o;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.m);
    }

    public final av3 z0() {
        List list = this.m;
        return (av3) list.get(list.size() - 1);
    }

    @Override // o.sw3, java.io.Flushable
    public void flush() {
    }
}
