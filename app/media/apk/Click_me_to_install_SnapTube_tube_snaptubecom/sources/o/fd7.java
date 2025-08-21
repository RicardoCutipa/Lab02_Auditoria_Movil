package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.DownloadPartInfo;
import com.snaptube.video.videoextractor.model.OfficialStatus;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class fd7 {
    public static final Object b = new Object();
    public final List a = new ArrayList();

    public static void d(VideoInfo videoInfo, PageContext pageContext) {
        if (videoInfo != null && pageContext != null) {
            String h = pageContext.h(SiteExtractLog.INFO_COOKIE);
            if (h08.b(h)) {
                h = e(pageContext.i());
            }
            String i = pageContext.i();
            if (!h08.b(h) || !h08.b(i)) {
                for (DownloadInfo downloadInfo : videoInfo.getDownloadInfoList()) {
                    if (!su0.d(downloadInfo.getPartList())) {
                        DownloadPartInfo downloadPartInfo = downloadInfo.getPartList().get(0);
                        Map<String, String> headers = downloadPartInfo.getHeaders();
                        if (headers == null) {
                            headers = new HashMap<>();
                            downloadPartInfo.setHeaders(headers);
                        }
                        if (headers.get(HttpHeader.KEY_COOKIE) == null && !h08.b(h)) {
                            headers.put(HttpHeader.KEY_COOKIE, h);
                        }
                        headers.put(HttpHeader.KEY_REFERER, "https://www.tiktok.com/");
                    }
                }
            }
        }
    }

    public static String e(String str) {
        String str2;
        try {
            str2 = s51.a(str);
        } catch (Exception unused) {
            str2 = null;
        }
        if (h08.b(str2)) {
            return kn8.j().m(str);
        }
        return str2;
    }

    public static void j(String str, String str2, Exception exc, Map map) {
        String str3;
        String str4;
        if (!kn8.j().d().k()) {
            return;
        }
        Object obj = map.get("web_host");
        if ((obj instanceof String) && obj != "") {
            str3 = (String) obj;
        } else {
            str3 = "TikTok";
        }
        g78 property = k78.b().d().setProperty("url", str2).setProperty("web_host", str3);
        g78 property2 = property.setProperty("external_type", "lib_" + str);
        if (exc != null) {
            str4 = exc.toString();
        } else {
            str4 = "unknown";
        }
        property2.setProperty("error", str4).a();
    }

    public void b(nd7 nd7Var) {
        this.a.add(nd7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b6, code lost:
        r2 = r15;
        r11 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Exception] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.snaptube.video.videoextractor.model.VideoInfo c(final com.snaptube.video.videoextractor.model.PageContext r17) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.fd7.c(com.snaptube.video.videoextractor.model.PageContext):com.snaptube.video.videoextractor.model.VideoInfo");
    }

    public final boolean f(VideoInfo videoInfo) {
        String extractType = videoInfo.getExtractType();
        if (h08.b(extractType) || !extractType.endsWith("_photo") || do8.b(videoInfo)) {
            return false;
        }
        return true;
    }

    public final boolean g(PageContext pageContext, String str) {
        if (h(pageContext.i()) && !h08.a("extract_web_js", str)) {
            return true;
        }
        return false;
    }

    public final boolean h(String str) {
        String g = zb8.g(str);
        if (!h08.a("vm.tiktok.com", g) && !h08.a("vt.tiktok.com", g)) {
            return false;
        }
        return true;
    }

    public final ExtractException k(ExtractException extractException) {
        OfficialStatus c = kn8.j().e().c();
        if (c == null) {
            if (u28.a(ia2.a())) {
                return new ExtractException(105, extractException.getMessage(), extractException.getCause());
            }
            return extractException;
        }
        int a = mc5.a(c.d());
        if (a == 0) {
            return extractException;
        }
        String a2 = ja2.a(extractException.getMessage(), a, c.c());
        int errorCode = extractException.getErrorCode();
        if (u28.c(a)) {
            errorCode = 12;
        } else if (u28.b(a)) {
            errorCode = 104;
        }
        return new ExtractException(errorCode, a2, extractException.getCause());
    }
}
