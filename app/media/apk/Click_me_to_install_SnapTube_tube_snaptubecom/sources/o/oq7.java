package o;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
/* loaded from: classes4.dex */
public class oq7 {
    public static final Charset a = Charset.forName("UTF-8");

    public static String a(String str, String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (!h08.b(strArr[i])) {
                if (i > 0 && !h08.b(strArr[i - 1])) {
                    sb.append(str);
                }
                sb.append(strArr[i]);
            }
        }
        return sb.toString();
    }

    public static String b(String str, String str2) {
        if (str == null) {
            return str2;
        }
        return str;
    }

    public static boolean c(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            return str.equals(str2);
        }
        return false;
    }

    public static byte[] d(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return str.getBytes(charset);
    }

    public static byte[] e(String str) {
        return d(str, a);
    }

    public static boolean f(String str) {
        if (g(str)) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean g(String str) {
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean h(String str) {
        return !f(str);
    }

    public static boolean i(String str) {
        return !g(str);
    }

    public static boolean j(String str) {
        if (str != null && !str.isEmpty() && !str.equalsIgnoreCase("null")) {
            return false;
        }
        return true;
    }

    public static String k(String str, int i) {
        if (g(str)) {
            return str;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length <= i) {
            return str;
        }
        byte[] bArr = new byte[i];
        System.arraycopy(bytes, 0, bArr, 0, i);
        while (i > 0) {
            try {
                return new String(bArr, 0, i, StandardCharsets.UTF_8);
            } catch (Exception unused) {
                i--;
            }
        }
        return new String(bArr, 0, i, StandardCharsets.UTF_8);
    }
}
