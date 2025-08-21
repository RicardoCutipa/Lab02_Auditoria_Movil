package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class c16 extends ao8 {
    public String c;
    public String d;

    private String n() {
        if (h08.b(this.d)) {
            this.d = k();
        }
        return this.d;
    }

    @Override // o.nd7
    public String a(String str) {
        String j = j();
        String d = w28.d(j, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/90.0.4430.212 Safari/537.36");
        return "https://www.tiktok.com/api/item/detail/?" + j + "&X-Bogus=" + d;
    }

    @Override // o.nd7
    public String d() {
        return "post_detail_api";
    }

    @Override // o.nd7
    public VideoInfo e(PageContext pageContext, String str, String str2) {
        return f(new ls3(new JSONObject(str), str2), str2);
    }

    @Override // o.nd7
    public j73 g(PageContext pageContext, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader(HttpHeader.KEY_REFERER, "https://www.tiktok.com/"));
        arrayList.add(new HttpHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/90.0.4430.212 Safari/537.36"));
        String str2 = (String) pageContext.d().get(SiteExtractLog.INFO_COOKIE);
        if (!h08.b(str2)) {
            arrayList.add(new HttpHeader(HttpHeader.KEY_COOKIE, str2));
        }
        return gz8.y(str, arrayList);
    }

    @Override // o.ao8
    public void h(PageContext pageContext) {
        String h = zb8.h(pageContext.i());
        if (!h08.b(h)) {
            if (h.contains("video") || h.startsWith("/v/")) {
                throw new ExtractException(15, "video url is unSupported for PostDetailApiExtractor");
            }
        }
    }

    public final String j() {
        return "WebIdLastTime=" + m() + "&aid=1998&app_language=en&app_name=tiktok_web&browser_language=en&browser_name=Mozilla&browser_online=true&browser_platform=Win32&browser_version=5.0%20%28Windows%29&channel=tiktok_web&cookie_enabled=true&device_id=" + n() + "&device_platform=web_pc&focus_state=true&from_page=user&history_len=4&is_fullscreen=false&is_page_visible=true&language=en&os=windows&priority_region=BR&region=BR&root_referer=https%3A%2F%2Fwww.tiktok.com%2F&screen_height=1080&screen_width=1920&webcast_language=en&msToken=" + o() + "&itemId=" + this.a;
    }

    public final String k() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 19; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public final String l() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 126; i++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+-".charAt(random.nextInt(64)));
        }
        return ((Object) sb) + "==";
    }

    public final String m() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public final String o() {
        if (!h08.b(this.c)) {
            return this.c;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("magic", "538969122"));
        arrayList.add(new HttpHeader("version", "1"));
        arrayList.add(new HttpHeader("dataType", "8"));
        arrayList.add(new HttpHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/90.0.4430.212 Safari/537.36"));
        try {
            String c = t51.c(gz8.F("https://mssdk.tiktokw.us/web/report?msToken=1Ab-7YxR9lUHSem0PraI_XzdKmpHb6j50L8AaXLAd2aWTdoJCYLfX_67rVQFE4UwwHVHmyG_NfIipqrlLT3kCXps-5PYlNAqtdwEg7TrDyTAfCKyBrOLmhMUjB55oW8SPZ4_EkNxNFUdV7MquA==", arrayList, "3BvqYbNXLLOcZehvxZVbjpAu7vq82RoWmFSJHLFwzDwJIZevE0AeilQfP55LridxmdGGjknoksqIsLqlMHMif0IFK/Br7JWqxOHnYuMwVCnttFc0Y4MFvdVWM5FECiEulJC0Dc+eeVsNSrFnAc9K7fazqdglyJgGLSfXIJmgyCvvQ4pg0u5HBVVugLSWs242X42fjoWymaUCLZJQo6vi6WLyuV7l5IC3Mg+lelr5xBQD6Q7hBIFEw8zzxJ1n2DyA4xLbOHTQdKvEtsK7XzyWwjpRnojPTbBl69Zosnuru+lOBIl+tFu/+hCQ1m0jYZwTP4rVE75L3Du6+KZ5v/9TyFYjq7y3y9bGLP4d7yQueJbF90G1yrZ6htElrZ2vqZKDrIqBVbmOZr/nph12k2JKrITtN0R/pMsp0sJ4gesQnXxcD/pLOFAINHk7umgbe6LzJ7+TLUdGuO4M7xiEg/jCqhjgJX1izZ4NPoBDp35zRxj6Y6OrcstlTN/cv5sz663+Nco/mEwhGq2VwrL4gAIAPycndIsb48dPdtngmLqNDNN0ZyVRjgqVIDXXrxigXCkR9CH89Dlrrb7QQqWVgRXz9/k5ihEM43BR3sd3mMU/XgFLN1Aoxf6GzzdxP2QPBI75/ZoHoAmu54v8gTmA3ntCGlEF0zgaFGTdpkGdb+oZgyQM4pw1aAyxmFINXkpD3IKKoGev9kD9gTFnhiQMGCMemhZS7ZYdbuGu0Cb+lQKaL/QTt80FMyGmW8kzVy9xW/ja9BcdEJYRoaufuFRkBFG5ay8x4WHLR6hEapXqQial/cREbLL4sQytpjtmnndFqvT7xN5DhgsLY2Z7451MJhD6NJXKNrMafGZSbItzQWY=").e(), "msToken");
            if (!h08.b(c)) {
                this.c = c;
                return c;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return l();
    }
}
