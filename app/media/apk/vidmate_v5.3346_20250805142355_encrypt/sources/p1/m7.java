package p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public abstract class m7 {

    /* renamed from: a  reason: collision with root package name */
    public String f3808a;

    /* renamed from: b  reason: collision with root package name */
    public int f3809b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f3810c;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f3811d;
    public Long e;

    /* renamed from: f  reason: collision with root package name */
    public Long f3812f;

    public m7(String str, int i6) {
        this.f3808a = str;
        this.f3809b = i6;
    }

    public static Boolean b(Boolean bool, boolean z5) {
        boolean z6;
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue() != z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        return Boolean.valueOf(z6);
    }

    public static Boolean c(String str, n1.g0 g0Var, m3 m3Var) {
        String x5;
        List<String> A;
        String str2;
        int i6;
        a1.n.g(g0Var);
        if (str == null || !g0Var.u() || g0Var.v() == 1) {
            return null;
        }
        if (g0Var.v() == 7) {
            if (g0Var.B() == 0) {
                return null;
            }
        } else if (!g0Var.w()) {
            return null;
        }
        int v5 = g0Var.v();
        boolean z5 = g0Var.z();
        if (!z5 && v5 != 2 && v5 != 7) {
            x5 = g0Var.x().toUpperCase(Locale.ENGLISH);
        } else {
            x5 = g0Var.x();
        }
        if (g0Var.B() == 0) {
            A = null;
        } else {
            A = g0Var.A();
            if (!z5) {
                ArrayList arrayList = new ArrayList(A.size());
                for (String str3 : A) {
                    arrayList.add(str3.toUpperCase(Locale.ENGLISH));
                }
                A = Collections.unmodifiableList(arrayList);
            }
        }
        if (v5 == 2) {
            str2 = x5;
        } else {
            str2 = null;
        }
        if (v5 == 7) {
            if (A == null || A.size() == 0) {
                return null;
            }
        } else if (x5 == null) {
            return null;
        }
        if (!z5 && v5 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i7.f3635a[p.i.b(v5)]) {
            case 1:
                if (z5) {
                    i6 = 0;
                } else {
                    i6 = 66;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str2, i6).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (m3Var == null) {
                        return null;
                    }
                    m3Var.f3770j.a(str2, "Invalid regular expression in REGEXP audience filter. expression");
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(x5));
            case 3:
                return Boolean.valueOf(str.endsWith(x5));
            case 4:
                return Boolean.valueOf(str.contains(x5));
            case 5:
                return Boolean.valueOf(str.equals(x5));
            case 6:
                return Boolean.valueOf(A.contains(str));
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
        if (r4 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Boolean d(java.math.BigDecimal r9, n1.e0 r10, double r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.m7.d(java.math.BigDecimal, n1.e0, double):java.lang.Boolean");
    }

    public abstract int a();

    public abstract boolean e();

    public abstract boolean f();
}
