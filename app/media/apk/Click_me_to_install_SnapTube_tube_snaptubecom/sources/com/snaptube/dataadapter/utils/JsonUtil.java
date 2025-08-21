package com.snaptube.dataadapter.utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import o.av3;
import o.nv3;
import o.ou3;
/* loaded from: classes3.dex */
public class JsonUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public static String absUrl(String str, String str2) {
        try {
            return new URL(new URL(str), str2).toString();
        } catch (MalformedURLException unused) {
            return str2;
        }
    }

    private static void appendUtf16(StringBuilder sb, int i) {
        for (int i2 = 12; i2 >= 0; i2 -= 4) {
            int i3 = (i >> i2) & 15;
            if (i3 > 10) {
                sb.append((char) (i3 + 87));
            } else {
                sb.append(i3);
            }
        }
    }

    public static av3 find(av3 av3Var, String... strArr) {
        for (String str : strArr) {
            av3 av3Var2 = null;
            if (av3Var == null) {
                return null;
            }
            if (av3Var.n()) {
                nv3 g = av3Var.g();
                if (g.z(str)) {
                    av3Var = g.v(str);
                } else {
                    Iterator it2 = g.u().iterator();
                    while (it2.hasNext() && (av3Var2 = find((av3) ((Map.Entry) it2.next()).getValue(), str)) == null) {
                    }
                }
            } else if (av3Var.l()) {
                ou3 f = av3Var.f();
                for (int i = 0; i < f.size() && (av3Var2 = find(f.r(i), str)) == null; i++) {
                }
            }
            av3Var = av3Var2;
        }
        return av3Var;
    }

    public static ou3 findArray(av3 av3Var, String... strArr) {
        av3 find = find(av3Var, strArr);
        if (find == null) {
            return null;
        }
        return find.f();
    }

    public static nv3 findObject(av3 av3Var, String... strArr) {
        av3 find = find(av3Var, strArr);
        if (find == null) {
            return null;
        }
        return find.g();
    }

    public static boolean isEmpty(ou3 ou3Var) {
        if (ou3Var != null && ou3Var.size() > 0) {
            return false;
        }
        return true;
    }

    private static boolean isEscapedSlash(String str, int i) {
        int i2 = 0;
        while (i > 0 && str.charAt(i) == '\\') {
            i2++;
            i--;
        }
        if ((i2 & 1) == 1) {
            return false;
        }
        return true;
    }

    public static String normalizeAsciiJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replaceAll("\\\\x7b", "{").replaceAll("\\\\x22", "\"").replaceAll("\\\\x5b", "[").replaceAll("\\\\x7d", "}").replaceAll("\\\\x5d", "]").replaceAll("\\\\x27", "'").replaceAll("\\\\x3d", "=").replaceAll("\\\\\\\\", "\\\\");
    }

    public static String normalizeJson(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        int i2 = 0;
        while (i != -1) {
            i = str.indexOf("\\U", i2);
            if (i != -1) {
                sb.append((CharSequence) str, i2, i);
                if (!isEscapedSlash(str, i)) {
                    i2 = translateUtf16(sb, str, i + 2);
                } else {
                    sb.append('\\');
                    i2 = i + 1;
                }
            }
        }
        if (i2 < str.length()) {
            sb.append((CharSequence) str, i2, str.length());
        }
        return sb.toString();
    }

    public static Integer optInt(av3 av3Var, Integer num) {
        if (av3Var != null && av3Var.o()) {
            return Integer.valueOf(av3Var.e());
        }
        return num;
    }

    public static Long optLong(av3 av3Var, Long l) {
        if (av3Var != null && av3Var.o()) {
            return Long.valueOf(av3Var.i());
        }
        return l;
    }

    public static String optString(av3 av3Var, String str) {
        if (av3Var != null && av3Var.o()) {
            return av3Var.k();
        }
        return str;
    }

    private static int translateUtf16(StringBuilder sb, String str, int i) {
        int i2;
        boolean z;
        int i3;
        if (str.charAt(i) == '+') {
            i2 = i + 6;
            i++;
        } else {
            i2 = i + 8;
        }
        boolean z2 = false;
        int i4 = 0;
        for (int i5 = i; i5 < i2; i5++) {
            char charAt = str.charAt(i5);
            int i6 = i4 << 4;
            if (charAt >= '0' && charAt <= '9') {
                i3 = charAt - '0';
            } else if (charAt >= 'a' && charAt <= 'f') {
                i3 = charAt - 'W';
            } else if (charAt < 'A' || charAt > 'F') {
                throw new NumberFormatException("\\U" + str.substring(i, i2));
            } else {
                i3 = charAt - '7';
            }
            i4 = i6 + i3;
        }
        if (i4 >= 65536) {
            z = true;
        } else {
            z = false;
        }
        if (i4 <= 1114111) {
            z2 = true;
        }
        if (z2 & z) {
            int i7 = i4 - 65536;
            sb.append("\\u");
            appendUtf16(sb, (i7 >> 10) + 55296);
            sb.append("\\u");
            appendUtf16(sb, (i7 & 1023) + 56320);
        } else if (i4 < 65536) {
            sb.append("\\u");
            appendUtf16(sb, i4);
        } else {
            throw new IllegalArgumentException("Invalid escape sequence" + str.substring(i, i2));
        }
        return i2;
    }

    public static String absUrl(String str, av3 av3Var) {
        if (av3Var == null) {
            return null;
        }
        return absUrl(str, av3Var.k());
    }
}
