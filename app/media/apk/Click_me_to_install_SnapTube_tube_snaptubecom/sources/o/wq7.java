package o;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public class wq7 extends vq7 {
    public static boolean A(CharSequence charSequence) {
        cr3.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            pp3 V = StringsKt__StringsKt.V(charSequence);
            if (!(V instanceof Collection) || !((Collection) V).isEmpty()) {
                Iterator it2 = V.iterator();
                while (it2.hasNext()) {
                    if (!el0.c(charSequence.charAt(((lp3) it2).a()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean B(String str, int i, String str2, int i2, int i3, boolean z) {
        cr3.f(str, "<this>");
        cr3.f(str2, "other");
        if (!z) {
            return str.regionMatches(i, str2, i2, i3);
        }
        return str.regionMatches(z, i, str2, i2, i3);
    }

    public static String C(CharSequence charSequence, int i) {
        cr3.f(charSequence, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return "";
            }
            if (i != 1) {
                int length = charSequence.length();
                if (length == 0) {
                    return "";
                }
                if (length != 1) {
                    StringBuilder sb = new StringBuilder(charSequence.length() * i);
                    lp3 it2 = new pp3(1, i).iterator();
                    while (it2.hasNext()) {
                        it2.a();
                        sb.append(charSequence);
                    }
                    String sb2 = sb.toString();
                    cr3.c(sb2);
                    return sb2;
                }
                char charAt = charSequence.charAt(0);
                char[] cArr = new char[i];
                for (int i2 = 0; i2 < i; i2++) {
                    cArr[i2] = charAt;
                }
                return new String(cArr);
            }
            return charSequence.toString();
        }
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
    }

    public static final String D(String str, char c, char c2, boolean z) {
        cr3.f(str, "<this>");
        if (!z) {
            String replace = str.replace(c, c2);
            cr3.e(replace, "replace(...)");
            return replace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (fl0.d(charAt, c, z)) {
                charAt = c2;
            }
            sb.append(charAt);
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "toString(...)");
        return sb2;
    }

    public static final String E(String str, String str2, String str3, boolean z) {
        cr3.f(str, "<this>");
        cr3.f(str2, "oldValue");
        cr3.f(str3, "newValue");
        int i = 0;
        int Y = StringsKt__StringsKt.Y(str, str2, 0, z);
        if (Y < 0) {
            return str;
        }
        int length = str2.length();
        int c = tb6.c(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) str, i, Y);
                sb.append(str3);
                i = Y + length;
                if (Y >= str.length()) {
                    break;
                }
                Y = StringsKt__StringsKt.Y(str, str2, Y + c, z);
            } while (Y > 0);
            sb.append((CharSequence) str, i, str.length());
            String sb2 = sb.toString();
            cr3.e(sb2, "toString(...)");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String F(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return D(str, c, c2, z);
    }

    public static /* synthetic */ String G(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return E(str, str2, str3, z);
    }

    public static final String H(String str, String str2, String str3, boolean z) {
        cr3.f(str, "<this>");
        cr3.f(str2, "oldValue");
        cr3.f(str3, "newValue");
        int c0 = StringsKt__StringsKt.c0(str, str2, 0, z, 2, null);
        if (c0 >= 0) {
            return StringsKt__StringsKt.w0(str, c0, str2.length() + c0, str3).toString();
        }
        return str;
    }

    public static /* synthetic */ String I(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return H(str, str2, str3, z);
    }

    public static boolean J(String str, String str2, int i, boolean z) {
        cr3.f(str, "<this>");
        cr3.f(str2, "prefix");
        if (!z) {
            return str.startsWith(str2, i);
        }
        return B(str, i, str2, 0, str2.length(), z);
    }

    public static boolean K(String str, String str2, boolean z) {
        cr3.f(str, "<this>");
        cr3.f(str2, "prefix");
        if (!z) {
            return str.startsWith(str2);
        }
        return B(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean L(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return J(str, str2, i, z);
    }

    public static /* synthetic */ boolean M(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return K(str, str2, z);
    }

    public static String q(String str) {
        cr3.f(str, "<this>");
        Locale locale = Locale.getDefault();
        cr3.e(locale, "getDefault(...)");
        return r(str, locale);
    }

    public static final String r(String str, Locale locale) {
        cr3.f(str, "<this>");
        cr3.f(locale, "locale");
        if (str.length() > 0) {
            char charAt = str.charAt(0);
            if (Character.isLowerCase(charAt)) {
                StringBuilder sb = new StringBuilder();
                char titleCase = Character.toTitleCase(charAt);
                if (titleCase != Character.toUpperCase(charAt)) {
                    sb.append(titleCase);
                } else {
                    String substring = str.substring(0, 1);
                    cr3.e(substring, "substring(...)");
                    cr3.d(substring, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = substring.toUpperCase(locale);
                    cr3.e(upperCase, "toUpperCase(...)");
                    sb.append(upperCase);
                }
                String substring2 = str.substring(1);
                cr3.e(substring2, "substring(...)");
                sb.append(substring2);
                String sb2 = sb.toString();
                cr3.e(sb2, "toString(...)");
                return sb2;
            }
            return str;
        }
        return str;
    }

    public static String s(char[] cArr) {
        cr3.f(cArr, "<this>");
        return new String(cArr);
    }

    public static String t(char[] cArr, int i, int i2) {
        cr3.f(cArr, "<this>");
        kotlin.collections.b.Companion.a(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    public static String u(byte[] bArr) {
        cr3.f(bArr, "<this>");
        return new String(bArr, gl0.b);
    }

    public static boolean v(String str, String str2, boolean z) {
        cr3.f(str, "<this>");
        cr3.f(str2, "suffix");
        if (!z) {
            return str.endsWith(str2);
        }
        return B(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean w(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return v(str, str2, z);
    }

    public static boolean x(String str, String str2, boolean z) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        } else if (!z) {
            return str.equals(str2);
        } else {
            return str.equalsIgnoreCase(str2);
        }
    }

    public static /* synthetic */ boolean y(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return x(str, str2, z);
    }

    public static Comparator z(zp7 zp7Var) {
        cr3.f(zp7Var, "<this>");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        cr3.e(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }
}
