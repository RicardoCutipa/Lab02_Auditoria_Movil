package o;

import com.snaptube.extractor.pluginlib.models.Format;
import java.io.CharArrayWriter;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class zb8 {
    public static final Charset a = Charset.forName("UTF8");
    public static final Pattern c = Pattern.compile("^(?:(\\w+):/)?/?([^/]*?([\\w-]+\\.?[\\w-]+))(/.*|$)");
    public static BitSet b = new BitSet(256);

    static {
        for (int i = 97; i <= 122; i++) {
            b.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            b.set(i2);
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            b.set(i3);
        }
        b.set(43);
        b.set(45);
        b.set(95);
        b.set(46);
        b.set(42);
        b.set(40);
        b.set(41);
        b.set(47);
        b.set(58);
        b.set(64);
    }

    public static void a(StringBuilder sb, String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (b.get(charAt)) {
                sb.append(charAt);
            } else if (charAt == '\\') {
                sb.append('/');
            } else if (charAt == '%') {
                char charAt2 = str.charAt(i + 1);
                int i3 = i + 2;
                char charAt3 = str.charAt(i3);
                if (Character.digit(charAt2, 16) != -1 && Character.digit(charAt3, 16) != -1) {
                    sb.append('%');
                    sb.append(charAt2);
                    sb.append(charAt3);
                    i = i3;
                } else {
                    sb.append("%25");
                }
            } else {
                i += b(sb, str, i, i2) - 1;
            }
            i++;
        }
    }

    public static int b(StringBuilder sb, String str, int i, int i2) {
        char charAt;
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        int i3 = i;
        while (i3 < i2 && (charAt = str.charAt(i3)) != '%' && !b.get(charAt)) {
            charArrayWriter.write(charAt);
            i3++;
        }
        charArrayWriter.flush();
        byte[] bytes = charArrayWriter.toString().getBytes(a);
        for (byte b2 : bytes) {
            sb.append('%');
            sb.append("0123456789abcdef".charAt((b2 >> 4) & 15));
            sb.append("0123456789abcdef".charAt(b2 & 15));
        }
        return i3 - i;
    }

    public static String c(String str) {
        int i;
        if (oq7.g(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int indexOf = str.indexOf("://");
        int i2 = 0;
        if (indexOf < 0) {
            sb.append(Format.DOWNLOAD_HTTP);
            if (str.startsWith("//")) {
                i2 = 2;
            }
        } else {
            int i3 = indexOf + 3;
            sb.append((CharSequence) str, 0, i3);
            i2 = i3;
        }
        int indexOf2 = str.indexOf(47, i2);
        if (indexOf2 < 0) {
            i = str.length();
        } else {
            i = indexOf2 + 1;
        }
        sb.append((CharSequence) str, i2, i);
        if (i < str.length()) {
            int indexOf3 = str.indexOf(35, i);
            if (indexOf3 < 0) {
                indexOf3 = str.length();
            }
            int indexOf4 = str.indexOf(63);
            if (indexOf4 > indexOf3 || indexOf4 < 0) {
                indexOf4 = indexOf3;
            }
            d(sb, str, i, indexOf4);
            e(sb, str, indexOf4, indexOf3);
            if (indexOf3 < str.length()) {
                sb.append('#');
                a(sb, str, indexOf3 + 1, str.length());
            }
        }
        return sb.toString();
    }

    public static void d(StringBuilder sb, String str, int i, int i2) {
        int i3;
        while (i < i2) {
            int indexOf = str.indexOf(47, i);
            if (indexOf >= 0 && indexOf <= i2) {
                i3 = indexOf + 1;
            } else {
                i3 = i2;
            }
            a(sb, str, i, i3);
            i = i3;
        }
    }

    public static void e(StringBuilder sb, String str, int i, int i2) {
        int i3 = i + 1;
        int i4 = i3;
        while (i4 < i2) {
            int indexOf = str.indexOf(38, i4);
            if (indexOf < 0 || indexOf > i2) {
                indexOf = i2;
            }
            int indexOf2 = str.indexOf(61, i4);
            if (indexOf2 > indexOf) {
                indexOf2 = indexOf;
            }
            if (i4 != i3) {
                sb.append('&');
            } else {
                sb.append('?');
            }
            if (indexOf2 >= 0) {
                a(sb, str, i4, indexOf2);
                sb.append('=');
                a(sb, str, indexOf2 + 1, indexOf);
            } else {
                a(sb, str, i4, indexOf);
            }
            i4 = indexOf + 1;
        }
    }

    public static String f(String str, String str2) {
        try {
            return new URL(new URL(str), str2).toString();
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public static String g(String str) {
        if (str != null) {
            Matcher matcher = c.matcher(str);
            if (matcher.matches()) {
                return matcher.group(2);
            }
        }
        return null;
    }

    public static String h(String str) {
        if (h08.b(str)) {
            return null;
        }
        try {
            return new URL(str).getPath();
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public static String i(String str) {
        Matcher matcher = c.matcher(str);
        if (matcher.matches()) {
            return matcher.group(4);
        }
        return null;
    }

    public static String j(URI uri) {
        StringBuilder sb = new StringBuilder();
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        sb.append(path);
        String rawQuery = uri.getRawQuery();
        if (!h08.b(rawQuery)) {
            sb.append('?');
            sb.append(rawQuery);
        }
        String fragment = uri.getFragment();
        if (!h08.b(fragment)) {
            sb.append('#');
            sb.append(fragment);
        }
        return sb.toString();
    }

    public static boolean k(String str, Pattern pattern) {
        try {
            String path = new URI(str).getPath();
            if (!h08.b(path)) {
                return pattern.matcher(path).matches();
            }
            return false;
        } catch (URISyntaxException unused) {
            return false;
        }
    }

    public static boolean l(String str, String str2) {
        String h = h(str);
        if (h08.b(h)) {
            return false;
        }
        return h.startsWith(str2);
    }

    public static Map m(String str) {
        String n;
        String str2;
        HashMap hashMap = new HashMap();
        if (oq7.i(str)) {
            Scanner scanner = new Scanner(str);
            try {
                scanner.useDelimiter("&");
                while (scanner.hasNext()) {
                    String next = scanner.next();
                    int indexOf = next.indexOf(61);
                    if (indexOf == -1) {
                        str2 = n(next.trim());
                        n = null;
                    } else {
                        String n2 = n(next.substring(0, indexOf).trim());
                        n = n(next.substring(indexOf + 1).trim());
                        str2 = n2;
                    }
                    hashMap.put(str2, n);
                }
                scanner.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        scanner.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        return hashMap;
    }

    public static String n(String str) {
        if (oq7.g(str)) {
            return "";
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String o(String str) {
        return p(str, true);
    }

    public static String p(String str, boolean z) {
        if (oq7.i(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                str = null;
            }
        }
        if (str != null && !z) {
            return str.replace("+", "%20");
        }
        return str;
    }
}
