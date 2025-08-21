package o;
/* loaded from: classes5.dex */
public abstract class iq7 {
    public static final String[] a;
    public static final byte[] b;

    static {
        String[] strArr = new String[93];
        for (int i = 0; i < 32; i++) {
            char e = e(i >> 12);
            char e2 = e(i >> 8);
            char e3 = e(i >> 4);
            char e4 = e(i);
            strArr[i] = "\\u" + e + e2 + e3 + e4;
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        a = strArr;
        byte[] bArr = new byte[93];
        for (int i2 = 0; i2 < 32; i2++) {
            bArr[i2] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        b = bArr;
    }

    public static final byte[] a() {
        return b;
    }

    public static final String[] b() {
        return a;
    }

    public static final void c(StringBuilder sb, String str) {
        cr3.f(sb, "<this>");
        cr3.f(str, "value");
        sb.append('\"');
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            String[] strArr = a;
            if (charAt < strArr.length && strArr[charAt] != null) {
                sb.append((CharSequence) str, i, i2);
                sb.append(strArr[charAt]);
                i = i2 + 1;
            }
        }
        if (i != 0) {
            sb.append((CharSequence) str, i, str.length());
        } else {
            sb.append(str);
        }
        sb.append('\"');
    }

    public static final Boolean d(String str) {
        cr3.f(str, "<this>");
        if (wq7.x(str, "true", true)) {
            return Boolean.TRUE;
        }
        if (wq7.x(str, "false", true)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final char e(int i) {
        int i2;
        int i3 = i & 15;
        if (i3 < 10) {
            i2 = i3 + 48;
        } else {
            i2 = i3 + 87;
        }
        return (char) i2;
    }
}
