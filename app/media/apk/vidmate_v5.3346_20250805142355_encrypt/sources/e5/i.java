package e5;
/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public class i extends g {
    public static boolean A(String str, String str2) {
        y4.f.f(str, "<this>");
        if (D(str, str2, 0, false, 2) < 0) {
            return false;
        }
        return true;
    }

    public static final int B(CharSequence charSequence) {
        y4.f.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int C(int i6, CharSequence charSequence, String str, boolean z5) {
        y4.f.f(charSequence, "<this>");
        y4.f.f(str, "string");
        if (!z5 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i6);
        }
        int length = charSequence.length();
        if (i6 < 0) {
            i6 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        b5.c cVar = new b5.c(i6, length);
        if (charSequence instanceof String) {
            int i7 = cVar.f334b;
            int i8 = cVar.f335c;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (!g.x(str, 0, (String) charSequence, i6, str.length(), z5)) {
                    if (i6 != i7) {
                        i6 += i8;
                    }
                }
                return i6;
            }
        } else {
            int i9 = cVar.f334b;
            int i10 = cVar.f335c;
            if ((i10 > 0 && i6 <= i9) || (i10 < 0 && i9 <= i6)) {
                while (!E(str, charSequence, i6, str.length(), z5)) {
                    if (i6 != i9) {
                        i6 += i10;
                    }
                }
                return i6;
            }
        }
        return -1;
    }

    public static /* synthetic */ int D(CharSequence charSequence, String str, int i6, boolean z5, int i7) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return C(i6, charSequence, str, z5);
    }

    public static final boolean E(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z5) {
        y4.f.f(charSequence, "<this>");
        y4.f.f(charSequence2, "other");
        if (i6 < 0 || charSequence.length() - i7 < 0 || i6 > charSequence2.length() - i7) {
            return false;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            if (!c1.a.k(charSequence.charAt(0 + i8), charSequence2.charAt(i6 + i8), z5)) {
                return false;
            }
        }
        return true;
    }

    public static final void F(int i6) {
        boolean z5;
        if (i6 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i6).toString());
    }

    public static String G(String str) {
        y4.f.f(str, "<this>");
        y4.f.f(str, "missingDelimiterValue");
        int lastIndexOf = str.lastIndexOf(46, B(str));
        if (lastIndexOf != -1) {
            String substring = str.substring(lastIndexOf + 1, str.length());
            y4.f.e(substring, "substring(...)");
            return substring;
        }
        return str;
    }
}
