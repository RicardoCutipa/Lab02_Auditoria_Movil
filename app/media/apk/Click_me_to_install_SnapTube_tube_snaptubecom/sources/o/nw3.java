package o;
/* loaded from: classes4.dex */
public class nw3 {
    public static void a(StringBuilder sb, int i) {
        for (int i2 = 12; i2 >= 0; i2 -= 4) {
            int i3 = (i >> i2) & 15;
            if (i3 > 10) {
                sb.append((char) (i3 + 87));
            } else {
                sb.append(i3);
            }
        }
    }

    public static boolean b(String str, int i) {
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

    public static String c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        int i2 = 0;
        while (i != -1) {
            i = str.indexOf("\\U", i2);
            if (i != -1) {
                sb.append((CharSequence) str, i2, i);
                if (!b(str, i)) {
                    i2 = e(sb, str, i + 2);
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

    public static av3 d(String str) {
        qv3 qv3Var = new qv3();
        if (str.contains("\\U")) {
            str = c(str);
        }
        return qv3Var.b(str);
    }

    public static int e(StringBuilder sb, String str, int i) {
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
            a(sb, (i7 >> 10) + 55296);
            sb.append("\\u");
            a(sb, (i7 & 1023) + 56320);
        } else if (i4 < 65536) {
            sb.append("\\u");
            a(sb, i4);
        } else {
            throw new IllegalArgumentException("Invalid escape sequence" + str.substring(i, i2));
        }
        return i2;
    }
}
