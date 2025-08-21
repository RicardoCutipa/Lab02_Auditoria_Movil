package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class hn3 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public hn3(String str, String str2) {
        String str3;
        String str4;
        String str5 = null;
        if (!h08.b(str2)) {
            this.c = str2;
            Matcher matcher = com.snaptube.video.videoextractor.impl.i.f493o.matcher(str);
            if (matcher.matches()) {
                str3 = matcher.group(1);
                str4 = matcher.group(2);
                if (h08.b(str3) || h08.b(str4)) {
                    throw new ExtractException("match username or storyId fail from " + str, (la2) null, 15);
                }
            } else {
                Matcher matcher2 = com.snaptube.video.videoextractor.impl.i.q.matcher(str);
                if (matcher2.matches()) {
                    str3 = null;
                    str5 = d(matcher2.group(1));
                    str4 = null;
                } else {
                    throw new ExtractException("story match fail");
                }
            }
            this.e = str5;
            this.a = str3;
            this.b = str4;
            this.d = "https://www.instagram.com" + str;
            return;
        }
        throw new ExtractException("cookie is empty", (la2) null, 101);
    }

    public static String i(String str) {
        String B = gz8.B(str, "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1");
        if (!h08.b(B)) {
            Matcher matcher = Pattern.compile("StoriesPage_(\\d+)").matcher(B);
            if (matcher.find()) {
                return matcher.group(1);
            }
            return null;
        }
        return null;
    }

    public static String j(String str) {
        try {
            return i(str);
        } catch (Exception unused) {
            return "";
        }
    }

    public List a() {
        return c("Instagram 146.0.0.27.125 (iPhone12,1; iOS 13_3; en_US; en-US; scale=2.00; 1656x3584; 190542906)");
    }

    public List b() {
        return c("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36");
    }

    public final List c(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("Content-Type", "application/json; charset=utf-8"));
        arrayList.add(new HttpHeader(HttpHeader.KEY_ACCEPT_LANGUAGE, "en-US,en;q=0.8"));
        arrayList.add(new HttpHeader("User-Agent", str));
        arrayList.add(new HttpHeader(HttpHeader.KEY_COOKIE, this.c));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
        if (r1.startsWith("highlight:") != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String d(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            byte[] r1 = o.w00.a(r5)     // Catch: java.io.IOException -> L14
            java.lang.String r2 = "UTF-8"
            java.lang.String r1 = o.id3.b(r1, r2)     // Catch: java.io.IOException -> L14
            java.lang.String r2 = "highlight:"
            boolean r2 = r1.startsWith(r2)     // Catch: java.io.IOException -> L14
            if (r2 == 0) goto L18
            goto L19
        L14:
            r1 = move-exception
            r1.printStackTrace()
        L18:
            r1 = r0
        L19:
            boolean r2 = o.h08.b(r1)
            if (r2 != 0) goto L20
            return r1
        L20:
            com.snaptube.video.videoextractor.ExtractException r1 = new com.snaptube.video.videoextractor.ExtractException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "decode highlightId fail from "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r2 = 15
            r1.<init>(r5, r0, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.hn3.d(java.lang.String):java.lang.String");
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        if (!h08.b(this.e)) {
            return this.e;
        }
        if (l()) {
            return "highlight:" + this.b;
        }
        return h();
    }

    public String h() {
        String str;
        try {
            str = k();
        } catch (Exception unused) {
            str = null;
        }
        if (h08.b(str)) {
            return i(this.d);
        }
        return str;
    }

    public final String k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("User-Agent", "Instagram 146.0.0.27.125 (iPhone12,1; iOS 13_3; en_US; en-US; scale=2.00; 1656x3584; 190542906)"));
        arrayList.add(new HttpHeader(HttpHeader.KEY_COOKIE, this.c));
        JSONObject jSONObject = new JSONObject(gz8.C("https://i.instagram.com/api/v1/users/web_profile_info/?username=" + this.a, arrayList)).getJSONObject("data").getJSONObject("user");
        try {
            return jSONObject.getString("id");
        } catch (Exception unused) {
            return jSONObject.get("id").toString();
        }
    }

    public boolean l() {
        return h08.a(this.a, "highlights");
    }

    public String m(String str) {
        return gz8.C("https://i.instagram.com/api/v1/feed/reels_media/?reel_ids=" + str, a());
    }
}
