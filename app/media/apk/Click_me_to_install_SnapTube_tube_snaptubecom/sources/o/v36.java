package o;

import java.util.Map;
/* loaded from: classes5.dex */
public abstract class v36 {
    public static final Map a = kotlin.collections.d.j(ca8.a(ve6.b(String.class), ae0.D(zp7.a)), ca8.a(ve6.b(Character.TYPE), ae0.w(xk0.a)), ca8.a(ve6.b(char[].class), ae0.d()), ca8.a(ve6.b(Double.TYPE), ae0.x(lp1.a)), ca8.a(ve6.b(double[].class), ae0.e()), ca8.a(ve6.b(Float.TYPE), ae0.z(ln2.a)), ca8.a(ve6.b(float[].class), ae0.f()), ca8.a(ve6.b(Long.TYPE), ae0.B(yb4.a)), ca8.a(ve6.b(long[].class), ae0.i()), ca8.a(ve6.b(qb8.class), ae0.G(qb8.b)), ca8.a(ve6.b(rb8.class), ae0.r()), ca8.a(ve6.b(Integer.TYPE), ae0.A(kp3.a)), ca8.a(ve6.b(int[].class), ae0.g()), ca8.a(ve6.b(lb8.class), ae0.F(lb8.b)), ca8.a(ve6.b(mb8.class), ae0.q()), ca8.a(ve6.b(Short.TYPE), ae0.C(t87.a)), ca8.a(ve6.b(short[].class), ae0.n()), ca8.a(ve6.b(bc8.class), ae0.H(bc8.b)), ca8.a(ve6.b(cc8.class), ae0.s()), ca8.a(ve6.b(Byte.TYPE), ae0.v(ue0.a)), ca8.a(ve6.b(byte[].class), ae0.c()), ca8.a(ve6.b(xa8.class), ae0.E(xa8.b)), ca8.a(ve6.b(ya8.class), ae0.p()), ca8.a(ve6.b(Boolean.TYPE), ae0.u(tb0.a)), ca8.a(ve6.b(boolean[].class), ae0.b()), ca8.a(ve6.b(dd8.class), ae0.I(dd8.a)), ca8.a(ve6.b(zx1.class), ae0.y(zx1.b)));

    public static final j37 a(String str, r36 r36Var) {
        cr3.f(str, "serialName");
        cr3.f(r36Var, "kind");
        d(str);
        return new t36(str, r36Var);
    }

    public static final ux3 b(ex3 ex3Var) {
        cr3.f(ex3Var, "<this>");
        return (ux3) a.get(ex3Var);
    }

    public static final String c(String str) {
        String valueOf;
        if (str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char charAt = str.charAt(0);
            if (Character.isLowerCase(charAt)) {
                valueOf = fl0.e(charAt);
            } else {
                valueOf = String.valueOf(charAt);
            }
            sb.append((Object) valueOf);
            String substring = str.substring(1);
            cr3.e(substring, "this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            return sb.toString();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(java.lang.String r4) {
        /*
            java.util.Map r0 = o.v36.a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r0.next()
            o.ex3 r1 = (o.ex3) r1
            java.lang.String r1 = r1.d()
            o.cr3.c(r1)
            java.lang.String r1 = c(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "kotlin."
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r3 = 1
            boolean r2 = o.wq7.x(r4, r2, r3)
            if (r2 != 0) goto L40
            boolean r2 = o.wq7.x(r4, r1, r3)
            if (r2 != 0) goto L40
            goto La
        L40:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r4 = " there already exist "
            r2.append(r4)
            java.lang.String r4 = c(r1)
            r2.append(r4)
            java.lang.String r4 = "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.String r4 = kotlin.text.StringsKt__IndentKt.f(r4)
            r0.<init>(r4)
            throw r0
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.v36.d(java.lang.String):void");
    }
}
