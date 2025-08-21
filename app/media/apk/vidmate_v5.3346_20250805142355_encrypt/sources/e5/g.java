package e5;

import java.util.Collection;
import java.util.Iterator;
import r4.j;
/* compiled from: StringsJVM.kt */
/* loaded from: classes.dex */
public class g extends f {
    public static final boolean w(String str) {
        boolean z5;
        boolean z6;
        if (str.length() == 0) {
            return true;
        }
        b5.c cVar = new b5.c(0, str.length() - 1);
        if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
            Iterator<Integer> it = cVar.iterator();
            while (((b5.b) it).f338c) {
                char charAt = str.charAt(((j) it).nextInt());
                if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                    z5 = false;
                    continue;
                } else {
                    z5 = true;
                    continue;
                }
                if (!z5) {
                    z6 = false;
                    break;
                }
            }
        }
        z6 = true;
        if (z6) {
            return true;
        }
        return false;
    }

    public static final boolean x(String str, int i6, String str2, int i7, int i8, boolean z5) {
        y4.f.f(str, "<this>");
        y4.f.f(str2, "other");
        if (!z5) {
            return str.regionMatches(i6, str2, i7, i8);
        }
        return str.regionMatches(z5, i6, str2, i7, i8);
    }

    public static String y(String str, String str2, String str3) {
        y4.f.f(str, "<this>");
        y4.f.f(str2, "oldValue");
        int C = i.C(0, str, str2, false);
        if (C >= 0) {
            int length = str2.length();
            int i6 = 1;
            if (length >= 1) {
                i6 = length;
            }
            int length2 = str3.length() + (str.length() - length);
            if (length2 >= 0) {
                StringBuilder sb = new StringBuilder(length2);
                int i7 = 0;
                do {
                    sb.append((CharSequence) str, i7, C);
                    sb.append(str3);
                    i7 = C + length;
                    if (C >= str.length()) {
                        break;
                    }
                    C = i.C(C + i6, str, str2, false);
                } while (C > 0);
                sb.append((CharSequence) str, i7, str.length());
                String sb2 = sb.toString();
                y4.f.e(sb2, "toString(...)");
                return sb2;
            }
            throw new OutOfMemoryError();
        }
        return str;
    }

    public static boolean z(String str, String str2) {
        y4.f.f(str, "<this>");
        y4.f.f(str2, "prefix");
        return str.startsWith(str2);
    }
}
