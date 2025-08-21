package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import com.snaptube.extractor.pluginlib.utils.RegexParser;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
/* loaded from: classes3.dex */
public abstract class ba9 {
    public static final Pattern a = Pattern.compile("player/([a-z0-9]{8})/");
    public static final Pattern b = Pattern.compile("player\\\\/([a-z0-9]{8})\\\\/");
    public static final Pattern c = Pattern.compile("\"jsUrl\":\"(/s/player/[A-Za-z0-9]+/player_ias\\.vflset/[A-Za-z_-]+/base\\.js)\"");
    public static final Pattern d = Pattern.compile(".*/s/player/([A-Za-z0-9]+)/.*");
    public static String e;

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return String.format("https://www.youtube.com/s/player/%s/player_ias.vflset/en_US/base.js", str);
    }

    public static String b(String str) {
        if (str.startsWith("//")) {
            return "https:" + str;
        } else if (str.startsWith("/")) {
            return "https://www.youtube.com" + str;
        } else {
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038 A[Catch: Exception -> 0x001f, TRY_LEAVE, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:4:0x0018, B:12:0x002c, B:14:0x0038, B:9:0x0021), top: B:18:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(java.lang.String r3) {
        /*
            com.snaptube.extractor.pluginlib.youtube.ClientConfig r0 = com.snaptube.extractor.pluginlib.youtube.ClientConfig.DESKTOP     // Catch: java.lang.Exception -> L1f
            java.lang.String r0 = r0.getExtractorType()     // Catch: java.lang.Exception -> L1f
            o.gm3 r1 = o.gm3.d()     // Catch: java.lang.Exception -> L1f
            o.xb3 r1 = r1.f()     // Catch: java.lang.Exception -> L1f
            java.lang.String r1 = r1.l(r0)     // Catch: java.lang.Exception -> L1f
            boolean r2 = android.text.TextUtils.equals(r3, r1)     // Catch: java.lang.Exception -> L1f
            if (r2 != 0) goto L21
            boolean r1 = h(r3, r1)     // Catch: java.lang.Exception -> L1f
            if (r1 == 0) goto L2c
            goto L21
        L1f:
            r3 = move-exception
            goto L47
        L21:
            java.lang.String r1 = o.gu5.b(r0)     // Catch: java.lang.Exception -> L1f
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L1f
            if (r2 != 0) goto L2c
            return r1
        L2c:
            java.lang.String r1 = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36"
            java.lang.String r1 = o.p73.h(r3, r1)     // Catch: java.lang.Exception -> L1f
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L1f
            if (r2 != 0) goto L46
            o.gm3 r2 = o.gm3.d()     // Catch: java.lang.Exception -> L1f
            o.xb3 r2 = r2.f()     // Catch: java.lang.Exception -> L1f
            r2.b(r0, r3)     // Catch: java.lang.Exception -> L1f
            o.gu5.d(r0, r1)     // Catch: java.lang.Exception -> L1f
        L46:
            return r1
        L47:
            com.snaptube.extractor.pluginlib.sites.youtube.ParsingException r0 = new com.snaptube.extractor.pluginlib.sites.youtube.ParsingException
            java.lang.String r1 = "Could not get JavaScript base player's code"
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ba9.c(java.lang.String):java.lang.String");
    }

    public static String d(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = f();
            }
            String b2 = b(str2);
            new URL(b2);
            return c(b2);
        } catch (Exception e2) {
            if (!TextUtils.isEmpty(str)) {
                Throwable b3 = y18.b(e2);
                if (!(b3 instanceof SSLException) && !(b3 instanceof ConnectException) && !(b3 instanceof SocketTimeoutException)) {
                    String b4 = b(e(str));
                    try {
                        k("embed", j(b4));
                        new URL(b4);
                        return c(b4);
                    } catch (MalformedURLException e3) {
                        throw new ParsingException("The extracted and built JavaScript URL is invalid", e3);
                    }
                }
                throw new ParsingException("ignore embed fallback when network error occur", e2);
            }
            throw new ParsingException("ignore embed fallback if video id is empty", e2);
        }
    }

    public static String e(String str) {
        try {
            String h = p73.h("https://www.youtube.com/embed/" + str, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36");
            Iterator<Element> it2 = Jsoup.parse(h).select("script").attr("name", "player/base").iterator();
            while (it2.hasNext()) {
                String attr = it2.next().attr("src");
                if (attr.contains("base.js")) {
                    return attr;
                }
            }
            try {
                return RegexParser.d(c, h);
            } catch (RegexParser.RegexException e2) {
                throw new ParsingException("Embedded watch page didn't provide JavaScript base player's URL", e2);
            }
        } catch (Exception e3) {
            throw new ParsingException("Could not fetch embedded watch page", e3);
        }
    }

    public static String f() {
        try {
            try {
                String d2 = RegexParser.d(b, p73.h("https://www.youtube.com/iframe_api", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36"));
                k("iframe", d2);
                return String.format("https://www.youtube.com/s/player/%s/player_ias.vflset/en_US/base.js", d2);
            } catch (RegexParser.RegexException e2) {
                throw new ParsingException("IFrame resource didn't provide JavaScript base player's hash", e2);
            }
        } catch (Exception e3) {
            throw new ParsingException("Could not fetch IFrame resource", e3);
        }
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1);
    }

    public static boolean h(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Pattern pattern = a;
            Matcher matcher = pattern.matcher(str);
            Matcher matcher2 = pattern.matcher(str2);
            if (matcher.find() && matcher2.find()) {
                return TextUtils.equals(matcher.group(1), matcher2.group(1));
            }
        }
        return false;
    }

    public static boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return a.matcher(str).find();
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Matcher matcher = d.matcher(str);
        if (!matcher.find()) {
            return "";
        }
        return matcher.group(1);
    }

    public static void k(String str, String str2) {
        String str3 = str + "_" + str2;
        if (TextUtils.isEmpty(e)) {
            e = str3;
            return;
        }
        e += str3;
    }
}
