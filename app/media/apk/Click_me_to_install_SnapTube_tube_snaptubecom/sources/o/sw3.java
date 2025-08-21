package o;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public class sw3 implements Closeable, Flushable {
    public static final Pattern j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] k = new String[128];
    public static final String[] l;
    public final Writer a;
    public int[] b = new int[32];
    public int c = 0;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public String h;
    public boolean i;

    static {
        for (int i = 0; i <= 31; i++) {
            k[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public sw3(Writer writer) {
        y(6);
        this.e = ":";
        this.i = true;
        Objects.requireNonNull(writer, "out == null");
        this.a = writer;
    }

    public static boolean r(Class cls) {
        if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            return false;
        }
        return true;
    }

    public final void U(int i) {
        this.b[this.c - 1] = i;
    }

    public final void Y(boolean z) {
        this.g = z;
    }

    public final void Z(String str) {
        if (str.length() == 0) {
            this.d = null;
            this.e = ":";
            return;
        }
        this.d = str;
        this.e = ": ";
    }

    public final void a() {
        int x = x();
        if (x == 5) {
            this.a.write(44);
        } else if (x != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        u();
        U(4);
    }

    public final void b() {
        int x = x();
        if (x != 1) {
            if (x != 2) {
                if (x != 4) {
                    if (x != 6) {
                        if (x == 7) {
                            if (!this.f) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    U(7);
                    return;
                }
                this.a.append((CharSequence) this.e);
                U(5);
                return;
            }
            this.a.append(',');
            u();
            return;
        }
        U(2);
        u();
    }

    public sw3 c() {
        x0();
        return w(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
        int i = this.c;
        if (i <= 1 && (i != 1 || this.b[i - 1] == 7)) {
            this.c = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public sw3 d() {
        x0();
        return w(3, '{');
    }

    public final void d0(boolean z) {
        this.f = z;
    }

    public final void e0(boolean z) {
        this.i = z;
    }

    public final sw3 f(int i, int i2, char c) {
        int x = x();
        if (x != i2 && x != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.h == null) {
            this.c--;
            if (x == i2) {
                u();
            }
            this.a.write(c);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.h);
    }

    public void flush() {
        if (this.c != 0) {
            this.a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public sw3 g() {
        return f(1, 2, ']');
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.g
            if (r0 == 0) goto L7
            java.lang.String[] r0 = o.sw3.l
            goto L9
        L7:
            java.lang.String[] r0 = o.sw3.k
        L9:
            java.io.Writer r1 = r8.a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.a
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.a
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.sw3.g0(java.lang.String):void");
    }

    public sw3 k() {
        return f(3, 5, '}');
    }

    public final boolean l() {
        return this.i;
    }

    public sw3 l0(double d) {
        x0();
        if (!this.f && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        b();
        this.a.append((CharSequence) Double.toString(d));
        return this;
    }

    public final boolean m() {
        return this.g;
    }

    public sw3 n0(long j2) {
        x0();
        b();
        this.a.write(Long.toString(j2));
        return this;
    }

    public boolean o() {
        return this.f;
    }

    public sw3 o0(Boolean bool) {
        String str;
        if (bool == null) {
            return v();
        }
        x0();
        b();
        Writer writer = this.a;
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    public sw3 q0(Number number) {
        if (number == null) {
            return v();
        }
        x0();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!r(cls) && !j.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + obj);
        }
        b();
        this.a.append((CharSequence) obj);
        return this;
    }

    public sw3 r0(String str) {
        if (str == null) {
            return v();
        }
        x0();
        b();
        g0(str);
        return this;
    }

    public sw3 t(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.h == null) {
            if (this.c != 0) {
                this.h = str;
                return this;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    public final void u() {
        if (this.d == null) {
            return;
        }
        this.a.write(10);
        int i = this.c;
        for (int i2 = 1; i2 < i; i2++) {
            this.a.write(this.d);
        }
    }

    public sw3 v() {
        if (this.h != null) {
            if (this.i) {
                x0();
            } else {
                this.h = null;
                return this;
            }
        }
        b();
        this.a.write("null");
        return this;
    }

    public final sw3 w(int i, char c) {
        b();
        y(i);
        this.a.write(c);
        return this;
    }

    public sw3 w0(boolean z) {
        String str;
        x0();
        b();
        Writer writer = this.a;
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    public final int x() {
        int i = this.c;
        if (i != 0) {
            return this.b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void x0() {
        if (this.h != null) {
            a();
            g0(this.h);
            this.h = null;
        }
    }

    public final void y(int i) {
        int i2 = this.c;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            this.b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        iArr2[i3] = i;
    }
}
