package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes2.dex */
public final class zj extends abu {
    private static final Reader b = new zk();
    private static final Object c = new Object();
    private Object[] d;
    private int e;
    private String[] f;
    private int[] g;

    public zj(wz wzVar) {
        super(b);
        this.d = new Object[32];
        this.e = 0;
        this.f = new String[32];
        this.g = new int[32];
        a(wzVar);
    }

    private final Object t() {
        return this.d[this.e - 1];
    }

    private final Object u() {
        Object[] objArr = this.d;
        int i = this.e - 1;
        this.e = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    private final String v() {
        return " at path " + p();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final void a() throws IOException {
        a(abw.BEGIN_ARRAY);
        a(((wx) t()).iterator());
        this.g[this.e - 1] = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final void b() throws IOException {
        a(abw.END_ARRAY);
        u();
        u();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final void c() throws IOException {
        a(abw.BEGIN_OBJECT);
        a(((xc) t()).h().iterator());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d = new Object[]{c};
        this.e = 1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final void d() throws IOException {
        a(abw.END_OBJECT);
        u();
        u();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final boolean e() throws IOException {
        abw f = f();
        if (f != abw.END_OBJECT && f != abw.END_ARRAY) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final abw f() throws IOException {
        while (this.e != 0) {
            Object t = t();
            if (t instanceof Iterator) {
                boolean z = this.d[this.e - 2] instanceof xc;
                Iterator it2 = (Iterator) t;
                if (it2.hasNext()) {
                    if (z) {
                        return abw.NAME;
                    }
                    a(it2.next());
                } else if (z) {
                    return abw.END_OBJECT;
                } else {
                    return abw.END_ARRAY;
                }
            } else if (t instanceof xc) {
                return abw.BEGIN_OBJECT;
            } else {
                if (t instanceof wx) {
                    return abw.BEGIN_ARRAY;
                }
                if (t instanceof xe) {
                    xe xeVar = (xe) t;
                    if (xeVar.j()) {
                        return abw.STRING;
                    }
                    if (xeVar.h()) {
                        return abw.BOOLEAN;
                    }
                    if (xeVar.i()) {
                        return abw.NUMBER;
                    }
                    throw new AssertionError();
                } else if (t instanceof xb) {
                    return abw.NULL;
                } else {
                    if (t == c) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    throw new AssertionError();
                }
            }
        }
        return abw.END_DOCUMENT;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final String g() throws IOException {
        a(abw.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) t()).next();
        String str = (String) entry.getKey();
        this.f[this.e - 1] = str;
        a(entry.getValue());
        return str;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final String h() throws IOException {
        abw f = f();
        abw abwVar = abw.STRING;
        if (f != abwVar && f != abw.NUMBER) {
            throw new IllegalStateException("Expected " + abwVar + " but was " + f + v());
        }
        String b2 = ((xe) u()).b();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return b2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final boolean i() throws IOException {
        a(abw.BOOLEAN);
        boolean f = ((xe) u()).f();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final void j() throws IOException {
        a(abw.NULL);
        u();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final double k() throws IOException {
        abw f = f();
        abw abwVar = abw.NUMBER;
        if (f != abwVar && f != abw.STRING) {
            throw new IllegalStateException("Expected " + abwVar + " but was " + f + v());
        }
        double c2 = ((xe) t()).c();
        if (!q() && (Double.isNaN(c2) || Double.isInfinite(c2))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + c2);
        }
        u();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return c2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final long l() throws IOException {
        abw f = f();
        abw abwVar = abw.NUMBER;
        if (f != abwVar && f != abw.STRING) {
            throw new IllegalStateException("Expected " + abwVar + " but was " + f + v());
        }
        long d = ((xe) t()).d();
        u();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return d;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final int m() throws IOException {
        abw f = f();
        abw abwVar = abw.NUMBER;
        if (f != abwVar && f != abw.STRING) {
            throw new IllegalStateException("Expected " + abwVar + " but was " + f + v());
        }
        int e = ((xe) t()).e();
        u();
        int i = this.e;
        if (i > 0) {
            int[] iArr = this.g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return e;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final void n() throws IOException {
        if (f() == abw.NAME) {
            g();
            this.f[this.e - 2] = "null";
        } else {
            u();
            int i = this.e;
            if (i > 0) {
                this.f[i - 1] = "null";
            }
        }
        int i2 = this.e;
        if (i2 > 0) {
            int[] iArr = this.g;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    public final void o() throws IOException {
        a(abw.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) t()).next();
        a(entry.getValue());
        a(new xe((String) entry.getKey()));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final String p() {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (i < this.e) {
            Object[] objArr = this.d;
            Object obj = objArr[i];
            if (obj instanceof wx) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.g[i]);
                    sb.append(']');
                }
            } else if (obj instanceof xc) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String str = this.f[i];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.abu
    public final String toString() {
        return zj.class.getSimpleName();
    }

    private final void a(abw abwVar) throws IOException {
        if (f() == abwVar) {
            return;
        }
        throw new IllegalStateException("Expected " + abwVar + " but was " + f() + v());
    }

    private final void a(Object obj) {
        int i = this.e;
        Object[] objArr = this.d;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i << 1];
            int[] iArr = new int[i << 1];
            String[] strArr = new String[i << 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.g, 0, iArr, 0, this.e);
            System.arraycopy(this.f, 0, strArr, 0, this.e);
            this.d = objArr2;
            this.g = iArr;
            this.f = strArr;
        }
        Object[] objArr3 = this.d;
        int i2 = this.e;
        this.e = i2 + 1;
        objArr3[i2] = obj;
    }
}
