package com.google.ads.interactivemedia.v3.internal;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public final class zl extends abx {
    private static final Writer a = new zm();
    private static final xe b = new xe(MetricTracker.Action.CLOSED);
    private final List<wz> c;
    private String d;
    private wz e;

    public zl() {
        super(a);
        this.c = new ArrayList();
        this.e = xb.a;
    }

    private final wz j() {
        List<wz> list = this.c;
        return list.get(list.size() - 1);
    }

    public final wz a() {
        if (this.c.isEmpty()) {
            return this.e;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.c);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx b() throws IOException {
        wx wxVar = new wx();
        a(wxVar);
        this.c.add(wxVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx c() throws IOException {
        if (!this.c.isEmpty() && this.d == null) {
            if (j() instanceof wx) {
                List<wz> list = this.c;
                list.remove(list.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.c.isEmpty()) {
            this.c.add(b);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx d() throws IOException {
        xc xcVar = new xc();
        a(xcVar);
        this.c.add(xcVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx e() throws IOException {
        if (!this.c.isEmpty() && this.d == null) {
            if (j() instanceof xc) {
                List<wz> list = this.c;
                list.remove(list.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx f() throws IOException {
        a(xb.a);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx, java.io.Flushable
    public final void flush() throws IOException {
    }

    private final void a(wz wzVar) {
        if (this.d != null) {
            if (!(wzVar instanceof xb) || i()) {
                ((xc) j()).a(this.d, wzVar);
            }
            this.d = null;
        } else if (this.c.isEmpty()) {
            this.e = wzVar;
        } else {
            wz j = j();
            if (j instanceof wx) {
                ((wx) j).a(wzVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx b(String str) throws IOException {
        if (str == null) {
            return f();
        }
        a(new xe(str));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx a(String str) throws IOException {
        if (!this.c.isEmpty() && this.d == null) {
            if (j() instanceof xc) {
                this.d = str;
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx a(boolean z) throws IOException {
        a(new xe(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx a(Boolean bool) throws IOException {
        if (bool == null) {
            return f();
        }
        a(new xe(bool));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx a(long j) throws IOException {
        a(new xe(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abx
    public final abx a(Number number) throws IOException {
        if (number == null) {
            return f();
        }
        if (!g()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        a(new xe(number));
        return this;
    }
}
