package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.ca8;
import o.cr3;
import o.d37;
import o.el0;
import o.fl0;
import o.ik1;
import o.jv2;
import o.lp3;
import o.np3;
import o.pp3;
import o.tb6;
import o.ut;
import o.uu0;
import o.vu2;
import o.wq7;
import o.wu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public class StringsKt__StringsKt extends wq7 {
    public static final List A0(CharSequence charSequence, String str, boolean z, int i) {
        boolean z2;
        x0(i);
        int i2 = 0;
        int Y = Y(charSequence, str, 0, z);
        if (Y != -1 && i != 1) {
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i3 = 10;
            if (z2) {
                i3 = tb6.g(i, 10);
            }
            ArrayList arrayList = new ArrayList(i3);
            do {
                arrayList.add(charSequence.subSequence(i2, Y).toString());
                i2 = str.length() + Y;
                if (z2 && arrayList.size() == i - 1) {
                    break;
                }
                Y = Y(charSequence, str, i2, z);
            } while (Y != -1);
            arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
            return arrayList;
        }
        return uu0.d(charSequence.toString());
    }

    public static /* synthetic */ List B0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return y0(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List C0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return z0(charSequence, strArr, z, i);
    }

    public static final d37 D0(final CharSequence charSequence, String[] strArr, boolean z, int i) {
        cr3.f(charSequence, "<this>");
        cr3.f(strArr, "delimiters");
        return SequencesKt___SequencesKt.x(q0(charSequence, strArr, 0, z, i, 2, null), new vu2() { // from class: kotlin.text.StringsKt__StringsKt$splitToSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final String invoke(@NotNull pp3 pp3Var) {
                cr3.f(pp3Var, "it");
                return StringsKt__StringsKt.J0(charSequence, pp3Var);
            }
        });
    }

    public static /* synthetic */ d37 E0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return D0(charSequence, strArr, z, i);
    }

    public static final boolean F0(CharSequence charSequence, char c, boolean z) {
        cr3.f(charSequence, "<this>");
        if (charSequence.length() <= 0 || !fl0.d(charSequence.charAt(0), c, z)) {
            return false;
        }
        return true;
    }

    public static final boolean G0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(charSequence2, "prefix");
        if (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return wq7.M((String) charSequence, (String) charSequence2, false, 2, null);
        }
        return r0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean H0(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return F0(charSequence, c, z);
    }

    public static /* synthetic */ boolean I0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return G0(charSequence, charSequence2, z);
    }

    public static final String J0(CharSequence charSequence, pp3 pp3Var) {
        cr3.f(charSequence, "<this>");
        cr3.f(pp3Var, "range");
        return charSequence.subSequence(pp3Var.a().intValue(), pp3Var.b().intValue() + 1).toString();
    }

    public static final String K0(String str, char c, String str2) {
        cr3.f(str, "<this>");
        cr3.f(str2, "missingDelimiterValue");
        int b0 = b0(str, c, 0, false, 6, null);
        if (b0 != -1) {
            String substring = str.substring(b0 + 1, str.length());
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str2;
    }

    public static String L0(String str, String str2, String str3) {
        cr3.f(str, "<this>");
        cr3.f(str2, "delimiter");
        cr3.f(str3, "missingDelimiterValue");
        int c0 = c0(str, str2, 0, false, 6, null);
        if (c0 != -1) {
            String substring = str.substring(c0 + str2.length(), str.length());
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str3;
    }

    public static /* synthetic */ String M0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return K0(str, c, str2);
    }

    public static /* synthetic */ String N0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return L0(str, str2, str3);
    }

    public static final boolean O(CharSequence charSequence, char c, boolean z) {
        cr3.f(charSequence, "<this>");
        if (b0(charSequence, c, 0, z, 2, null) >= 0) {
            return true;
        }
        return false;
    }

    public static String O0(String str, char c, String str2) {
        cr3.f(str, "<this>");
        cr3.f(str2, "missingDelimiterValue");
        int g0 = g0(str, c, 0, false, 6, null);
        if (g0 != -1) {
            String substring = str.substring(g0 + 1, str.length());
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str2;
    }

    public static boolean P(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (c0(charSequence, (String) charSequence2, 0, z, 2, null) < 0) {
                return false;
            }
        } else if (a0(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static String P0(String str, String str2, String str3) {
        cr3.f(str, "<this>");
        cr3.f(str2, "delimiter");
        cr3.f(str3, "missingDelimiterValue");
        int h0 = h0(str, str2, 0, false, 6, null);
        if (h0 != -1) {
            String substring = str.substring(h0 + str2.length(), str.length());
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str3;
    }

    public static /* synthetic */ boolean Q(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return O(charSequence, c, z);
    }

    public static /* synthetic */ String Q0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return O0(str, c, str2);
    }

    public static /* synthetic */ boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return P(charSequence, charSequence2, z);
    }

    public static final String R0(String str, char c, String str2) {
        cr3.f(str, "<this>");
        cr3.f(str2, "missingDelimiterValue");
        int b0 = b0(str, c, 0, false, 6, null);
        if (b0 != -1) {
            String substring = str.substring(0, b0);
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str2;
    }

    public static final boolean S(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(charSequence2, "suffix");
        if (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return wq7.w((String) charSequence, (String) charSequence2, false, 2, null);
        }
        return r0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static String S0(String str, String str2, String str3) {
        cr3.f(str, "<this>");
        cr3.f(str2, "delimiter");
        cr3.f(str3, "missingDelimiterValue");
        int c0 = c0(str, str2, 0, false, 6, null);
        if (c0 != -1) {
            String substring = str.substring(0, c0);
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str3;
    }

    public static /* synthetic */ boolean T(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return S(charSequence, charSequence2, z);
    }

    public static /* synthetic */ String T0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return R0(str, c, str2);
    }

    public static final Pair U(CharSequence charSequence, Collection collection, int i, boolean z, boolean z2) {
        np3 m;
        Object obj;
        Object obj2;
        int h0;
        if (!z && collection.size() == 1) {
            String str = (String) CollectionsKt___CollectionsKt.v0(collection);
            if (!z2) {
                h0 = c0(charSequence, str, i, false, 4, null);
            } else {
                h0 = h0(charSequence, str, i, false, 4, null);
            }
            if (h0 < 0) {
                return null;
            }
            return ca8.a(Integer.valueOf(h0), str);
        }
        if (!z2) {
            m = new pp3(tb6.c(i, 0), charSequence.length());
        } else {
            m = tb6.m(tb6.g(i, W(charSequence)), 0);
        }
        if (charSequence instanceof String) {
            int d = m.d();
            int e = m.e();
            int f = m.f();
            if ((f > 0 && d <= e) || (f < 0 && e <= d)) {
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj2 = it2.next();
                            String str2 = (String) obj2;
                            if (wq7.B(str2, 0, (String) charSequence, d, str2.length(), z)) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    String str3 = (String) obj2;
                    if (str3 != null) {
                        return ca8.a(Integer.valueOf(d), str3);
                    }
                    if (d == e) {
                        break;
                    }
                    d += f;
                }
            }
        } else {
            int d2 = m.d();
            int e2 = m.e();
            int f2 = m.f();
            if ((f2 > 0 && d2 <= e2) || (f2 < 0 && e2 <= d2)) {
                while (true) {
                    Iterator it3 = collection.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj = it3.next();
                            String str4 = (String) obj;
                            if (r0(str4, 0, charSequence, d2, str4.length(), z)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    String str5 = (String) obj;
                    if (str5 != null) {
                        return ca8.a(Integer.valueOf(d2), str5);
                    }
                    if (d2 == e2) {
                        break;
                    }
                    d2 += f2;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String U0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return S0(str, str2, str3);
    }

    public static final pp3 V(CharSequence charSequence) {
        cr3.f(charSequence, "<this>");
        return new pp3(0, charSequence.length() - 1);
    }

    public static final String V0(String str, char c, String str2) {
        cr3.f(str, "<this>");
        cr3.f(str2, "missingDelimiterValue");
        int g0 = g0(str, c, 0, false, 6, null);
        if (g0 != -1) {
            String substring = str.substring(0, g0);
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str2;
    }

    public static int W(CharSequence charSequence) {
        cr3.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final String W0(String str, String str2, String str3) {
        cr3.f(str, "<this>");
        cr3.f(str2, "delimiter");
        cr3.f(str3, "missingDelimiterValue");
        int h0 = h0(str, str2, 0, false, 6, null);
        if (h0 != -1) {
            String substring = str.substring(0, h0);
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str3;
    }

    public static final int X(CharSequence charSequence, char c, int i, boolean z) {
        cr3.f(charSequence, "<this>");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c, i);
        }
        return d0(charSequence, new char[]{c}, i, z);
    }

    public static /* synthetic */ String X0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return V0(str, c, str2);
    }

    public static final int Y(CharSequence charSequence, String str, int i, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(str, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        return a0(charSequence, str, i, charSequence.length(), z, false, 16, null);
    }

    public static /* synthetic */ String Y0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return W0(str, str2, str3);
    }

    public static final int Z(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        np3 m;
        if (!z2) {
            m = new pp3(tb6.c(i, 0), tb6.g(i2, charSequence.length()));
        } else {
            m = tb6.m(tb6.g(i, W(charSequence)), tb6.c(i2, 0));
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int d = m.d();
            int e = m.e();
            int f = m.f();
            if ((f > 0 && d <= e) || (f < 0 && e <= d)) {
                while (!wq7.B((String) charSequence2, 0, (String) charSequence, d, charSequence2.length(), z)) {
                    if (d != e) {
                        d += f;
                    } else {
                        return -1;
                    }
                }
                return d;
            }
            return -1;
        }
        int d2 = m.d();
        int e2 = m.e();
        int f2 = m.f();
        if ((f2 > 0 && d2 <= e2) || (f2 < 0 && e2 <= d2)) {
            while (!r0(charSequence2, 0, charSequence, d2, charSequence2.length(), z)) {
                if (d2 != e2) {
                    d2 += f2;
                } else {
                    return -1;
                }
            }
            return d2;
        }
        return -1;
    }

    public static Boolean Z0(String str) {
        cr3.f(str, "<this>");
        if (cr3.a(str, "true")) {
            return Boolean.TRUE;
        }
        if (cr3.a(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static /* synthetic */ int a0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        boolean z3;
        if ((i3 & 16) != 0) {
            z3 = false;
        } else {
            z3 = z2;
        }
        return Z(charSequence, charSequence2, i, i2, z, z3);
    }

    public static CharSequence a1(CharSequence charSequence) {
        int i;
        cr3.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            if (!z) {
                i = i2;
            } else {
                i = length;
            }
            boolean c = el0.c(charSequence.charAt(i));
            if (!z) {
                if (!c) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!c) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i2, length + 1);
    }

    public static /* synthetic */ int b0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return X(charSequence, c, i, z);
    }

    public static /* synthetic */ int c0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Y(charSequence, str, i, z);
    }

    public static final int d0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ArraysKt___ArraysKt.P(cArr), i);
        }
        lp3 it2 = new pp3(tb6.c(i, 0), W(charSequence)).iterator();
        while (it2.hasNext()) {
            int a = it2.a();
            char charAt = charSequence.charAt(a);
            for (char c : cArr) {
                if (fl0.d(c, charAt, z)) {
                    return a;
                }
            }
        }
        return -1;
    }

    public static final int e0(CharSequence charSequence, char c, int i, boolean z) {
        cr3.f(charSequence, "<this>");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        return i0(charSequence, new char[]{c}, i, z);
    }

    public static final int f0(CharSequence charSequence, String str, int i, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(str, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(str, i);
        }
        return Z(charSequence, str, i, 0, z, true);
    }

    public static /* synthetic */ int g0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = W(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return e0(charSequence, c, i, z);
    }

    public static /* synthetic */ int h0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = W(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return f0(charSequence, str, i, z);
    }

    public static final int i0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ArraysKt___ArraysKt.P(cArr), i);
        }
        for (int g = tb6.g(i, W(charSequence)); -1 < g; g--) {
            char charAt = charSequence.charAt(g);
            for (char c : cArr) {
                if (fl0.d(c, charAt, z)) {
                    return g;
                }
            }
        }
        return -1;
    }

    public static final d37 j0(CharSequence charSequence) {
        cr3.f(charSequence, "<this>");
        return E0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List k0(CharSequence charSequence) {
        cr3.f(charSequence, "<this>");
        return SequencesKt___SequencesKt.E(j0(charSequence));
    }

    public static final CharSequence l0(CharSequence charSequence, int i, char c) {
        cr3.f(charSequence, "<this>");
        if (i >= 0) {
            if (i <= charSequence.length()) {
                return charSequence.subSequence(0, charSequence.length());
            }
            StringBuilder sb = new StringBuilder(i);
            lp3 it2 = new pp3(1, i - charSequence.length()).iterator();
            while (it2.hasNext()) {
                it2.a();
                sb.append(c);
            }
            sb.append(charSequence);
            return sb;
        }
        throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
    }

    public static String m0(String str, int i, char c) {
        cr3.f(str, "<this>");
        return l0(str, i, c).toString();
    }

    public static final d37 n0(CharSequence charSequence, final char[] cArr, int i, final boolean z, int i2) {
        x0(i2);
        return new ik1(charSequence, i, i2, new jv2() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((CharSequence) obj, ((Number) obj2).intValue());
            }

            @Nullable
            public final Pair<Integer, Integer> invoke(@NotNull CharSequence charSequence2, int i3) {
                cr3.f(charSequence2, "$this$$receiver");
                int d0 = StringsKt__StringsKt.d0(charSequence2, cArr, i3, z);
                if (d0 < 0) {
                    return null;
                }
                return ca8.a(Integer.valueOf(d0), 1);
            }
        });
    }

    public static final d37 o0(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        x0(i2);
        final List c = ut.c(strArr);
        return new ik1(charSequence, i, i2, new jv2() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((CharSequence) obj, ((Number) obj2).intValue());
            }

            @Nullable
            public final Pair<Integer, Integer> invoke(@NotNull CharSequence charSequence2, int i3) {
                Pair U;
                cr3.f(charSequence2, "$this$$receiver");
                U = StringsKt__StringsKt.U(charSequence2, c, i3, z, false);
                if (U != null) {
                    return ca8.a(U.getFirst(), Integer.valueOf(((String) U.getSecond()).length()));
                }
                return null;
            }
        });
    }

    public static /* synthetic */ d37 p0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return n0(charSequence, cArr, i, z, i2);
    }

    public static /* synthetic */ d37 q0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return o0(charSequence, strArr, i, z, i2);
    }

    public static final boolean r0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        cr3.f(charSequence, "<this>");
        cr3.f(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!fl0.d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String s0(String str, CharSequence charSequence) {
        cr3.f(str, "<this>");
        cr3.f(charSequence, "prefix");
        if (I0(str, charSequence, false, 2, null)) {
            String substring = str.substring(charSequence.length());
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String t0(String str, CharSequence charSequence) {
        cr3.f(str, "<this>");
        cr3.f(charSequence, "suffix");
        if (T(str, charSequence, false, 2, null)) {
            String substring = str.substring(0, str.length() - charSequence.length());
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String u0(String str, CharSequence charSequence) {
        cr3.f(str, "<this>");
        cr3.f(charSequence, "delimiter");
        return v0(str, charSequence, charSequence);
    }

    public static final String v0(String str, CharSequence charSequence, CharSequence charSequence2) {
        cr3.f(str, "<this>");
        cr3.f(charSequence, "prefix");
        cr3.f(charSequence2, "suffix");
        if (str.length() >= charSequence.length() + charSequence2.length() && I0(str, charSequence, false, 2, null) && T(str, charSequence2, false, 2, null)) {
            String substring = str.substring(charSequence.length(), str.length() - charSequence2.length());
            cr3.e(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static final CharSequence w0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        cr3.f(charSequence, "<this>");
        cr3.f(charSequence2, "replacement");
        if (i2 >= i) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i);
            cr3.e(sb, "append(...)");
            sb.append(charSequence2);
            sb.append(charSequence, i2, charSequence.length());
            cr3.e(sb, "append(...)");
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
    }

    public static final void x0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List y0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        cr3.f(charSequence, "<this>");
        cr3.f(cArr, "delimiters");
        if (cArr.length == 1) {
            return A0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable<pp3> k = SequencesKt___SequencesKt.k(p0(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(wu0.t(k, 10));
        for (pp3 pp3Var : k) {
            arrayList.add(J0(charSequence, pp3Var));
        }
        return arrayList;
    }

    public static final List z0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        cr3.f(charSequence, "<this>");
        cr3.f(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return A0(charSequence, str, z, i);
            }
        }
        Iterable<pp3> k = SequencesKt___SequencesKt.k(q0(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(wu0.t(k, 10));
        for (pp3 pp3Var : k) {
            arrayList.add(J0(charSequence, pp3Var));
        }
        return arrayList;
    }
}
