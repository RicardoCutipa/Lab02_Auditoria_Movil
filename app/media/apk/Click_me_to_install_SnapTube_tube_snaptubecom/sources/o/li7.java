package o;

import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class li7 {
    public static final li7 a = new li7();
    public static final List b = vu0.m(vu0.m('a', (char) 225, (char) 226, (char) 224, (char) 227), vu0.m('o', (char) 243, (char) 244, (char) 242, (char) 246), vu0.m('e', (char) 233, (char) 234, (char) 232, (char) 235), vu0.m('i', (char) 237, (char) 238, (char) 236, (char) 239), vu0.m('u', (char) 250, (char) 251, (char) 249, (char) 252), vu0.m('n', (char) 241), vu0.m('c', (char) 231));

    public static final String a(String str) {
        cr3.f(str, "query");
        if (StringsKt__StringsKt.P(str, "oe", true)) {
            return wq7.G(str, "oe", "œ", false, 4, null);
        }
        return wq7.G(str, "œ", "oe", false, 4, null);
    }

    public static final String d(String str) {
        boolean z;
        boolean z2;
        cr3.f(str, "query");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z3 = false;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            Iterator it2 = b.iterator();
            while (true) {
                if (it2.hasNext()) {
                    List list = (List) it2.next();
                    if (list.contains(Character.valueOf(Character.toLowerCase(charAt)))) {
                        sb.append(a.c(list));
                        z2 = true;
                        z = true;
                        break;
                    }
                } else {
                    z = z3;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                sb.append(a.b(charAt));
            }
            i++;
            z3 = z;
        }
        if (z3) {
            return "*" + ((Object) sb) + "*";
        }
        return null;
    }

    public static final boolean e(String str) {
        cr3.f(str, "query");
        if (StringsKt__StringsKt.P(str, "oe", true) || StringsKt__StringsKt.P(str, "œ", true)) {
            return true;
        }
        return false;
    }

    public final String b(char c) {
        String str = "[" + Character.toLowerCase(c) + Character.toUpperCase(c) + "]";
        cr3.e(str, "StringBuilder()\n      .a…nd(\"]\")\n      .toString()");
        return str;
    }

    public final String c(List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            char charValue = ((Character) it2.next()).charValue();
            sb.append(charValue);
            sb.append(Character.toUpperCase(charValue));
        }
        sb.append("]");
        String sb2 = sb.toString();
        cr3.e(sb2, "append.toString()");
        return sb2;
    }
}
