package o;

import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;
/* loaded from: classes5.dex */
public abstract class d73 {
    public static final ByteString a;
    public static final ByteString b;

    static {
        ByteString.a aVar = ByteString.Companion;
        a = aVar.d("\"\\");
        b = aVar.d("\t ,=");
    }

    public static final List a(b23 b23Var, String str) {
        cr3.f(b23Var, "<this>");
        cr3.f(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = b23Var.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (wq7.x(str, b23Var.b(i), true)) {
                try {
                    c(new qd0().writeUtf8(b23Var.g(i)), arrayList);
                } catch (EOFException e) {
                    cr5.a.g().k("Unable to parse challenge", 5, e);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public static final boolean b(gk6 gk6Var) {
        cr3.f(gk6Var, "<this>");
        if (cr3.a(gk6Var.Z().h(), FirebasePerformance.HttpMethod.HEAD)) {
            return false;
        }
        int f = gk6Var.f();
        if (((f >= 100 && f < 200) || f == 204 || f == 304) && si8.v(gk6Var) == -1 && !wq7.x("chunked", gk6.o(gk6Var, "Transfer-Encoding", null, 2, null), true)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0079, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0079, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(o.qd0 r7, java.util.List r8) {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Le
            g(r7)
            java.lang.String r1 = e(r7)
            if (r1 != 0) goto Le
            return
        Le:
            boolean r2 = g(r7)
            java.lang.String r3 = e(r7)
            if (r3 != 0) goto L2c
            boolean r7 = r7.exhausted()
            if (r7 != 0) goto L1f
            return
        L1f:
            o.xj0 r7 = new o.xj0
            java.util.Map r0 = kotlin.collections.d.g()
            r7.<init>(r1, r0)
            r8.add(r7)
            return
        L2c:
            r4 = 61
            int r5 = o.si8.L(r7, r4)
            boolean r6 = g(r7)
            if (r2 != 0) goto L5c
            if (r6 != 0) goto L40
            boolean r2 = r7.exhausted()
            if (r2 == 0) goto L5c
        L40:
            o.xj0 r2 = new o.xj0
            java.lang.String r4 = "="
            java.lang.String r4 = o.wq7.C(r4, r5)
            java.lang.String r3 = o.cr3.o(r3, r4)
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r4 = "singletonMap<String, Str…ek + \"=\".repeat(eqCount))"
            o.cr3.e(r3, r4)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L5c:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = o.si8.L(r7, r4)
            int r5 = r5 + r6
        L66:
            if (r3 != 0) goto L77
            java.lang.String r3 = e(r7)
            boolean r5 = g(r7)
            if (r5 == 0) goto L73
            goto L79
        L73:
            int r5 = o.si8.L(r7, r4)
        L77:
            if (r5 != 0) goto L84
        L79:
            o.xj0 r4 = new o.xj0
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        L84:
            r6 = 1
            if (r5 <= r6) goto L88
            return
        L88:
            boolean r6 = g(r7)
            if (r6 == 0) goto L8f
            return
        L8f:
            r6 = 34
            boolean r6 = h(r7, r6)
            if (r6 == 0) goto L9c
            java.lang.String r6 = d(r7)
            goto La0
        L9c:
            java.lang.String r6 = e(r7)
        La0:
            if (r6 != 0) goto La3
            return
        La3:
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lac
            return
        Lac:
            boolean r3 = g(r7)
            if (r3 != 0) goto Lb9
            boolean r3 = r7.exhausted()
            if (r3 != 0) goto Lb9
            return
        Lb9:
            r3 = r0
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d73.c(o.qd0, java.util.List):void");
    }

    public static final String d(qd0 qd0Var) {
        if (qd0Var.readByte() == 34) {
            qd0 qd0Var2 = new qd0();
            while (true) {
                long n = qd0Var.n(a);
                if (n == -1) {
                    return null;
                }
                if (qd0Var.m(n) == 34) {
                    qd0Var2.s(qd0Var, n);
                    qd0Var.readByte();
                    return qd0Var2.readUtf8();
                } else if (qd0Var.x() == n + 1) {
                    return null;
                } else {
                    qd0Var2.s(qd0Var, n);
                    qd0Var.readByte();
                    qd0Var2.s(qd0Var, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public static final String e(qd0 qd0Var) {
        long n = qd0Var.n(b);
        if (n == -1) {
            n = qd0Var.x();
        }
        if (n != 0) {
            return qd0Var.readUtf8(n);
        }
        return null;
    }

    public static final void f(q51 q51Var, m73 m73Var, b23 b23Var) {
        cr3.f(q51Var, "<this>");
        cr3.f(m73Var, "url");
        cr3.f(b23Var, Format.Fields.HEADERS);
        if (q51Var == q51.b) {
            return;
        }
        List e = p51.j.e(m73Var, b23Var);
        if (e.isEmpty()) {
            return;
        }
        q51Var.saveFromResponse(m73Var, e);
    }

    public static final boolean g(qd0 qd0Var) {
        boolean z = false;
        while (!qd0Var.exhausted()) {
            byte m = qd0Var.m(0L);
            if (m == 44) {
                qd0Var.readByte();
                z = true;
            } else if (m != 32 && m != 9) {
                break;
            } else {
                qd0Var.readByte();
            }
        }
        return z;
    }

    public static final boolean h(qd0 qd0Var, byte b2) {
        if (!qd0Var.exhausted() && qd0Var.m(0L) == b2) {
            return true;
        }
        return false;
    }
}
