package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
/* loaded from: classes4.dex */
public class hg8 {
    public static VideoInfo a(PageContext pageContext, vl0 vl0Var, boolean z) {
        oa2 k;
        if (!z) {
            return (VideoInfo) vl0Var.apply(pageContext);
        }
        String i = pageContext.i();
        String g = pageContext.g();
        boolean b = h08.b(g);
        if (b) {
            long currentTimeMillis = System.currentTimeMillis();
            Exception e = null;
            try {
                g = gz8.p(pageContext.i(), null, null);
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th) {
                b(pageContext, System.currentTimeMillis() - currentTimeMillis, g, null);
                throw th;
            }
            b(pageContext, System.currentTimeMillis() - currentTimeMillis, g, e);
        }
        if (!h08.b(g) && !h08.a(g, i)) {
            pageContext.n(g);
            pageContext.m(g);
            if (b && (k = kn8.j().k()) != null) {
                k.a(i, g);
            }
        }
        try {
            return (VideoInfo) vl0Var.apply(pageContext);
        } finally {
            pageContext.n(i);
        }
    }

    public static void b(PageContext pageContext, long j, String str, Exception exc) {
        String str2;
        Object cause;
        if (!kn8.j().d().j()) {
            return;
        }
        g78 eventName = k78.b().c().setEventName("ExtractVideoInfo");
        StringBuilder sb = new StringBuilder();
        sb.append("url_redirect_");
        if (!h08.b(str)) {
            str2 = "ok";
        } else {
            str2 = "fail";
        }
        sb.append(str2);
        g78 property = eventName.setAction(sb.toString()).setProperty("event_url", pageContext.i()).setProperty("url", str).setProperty(SiteExtractLog.INFO_HOST, zb8.g(pageContext.i())).setProperty("extractor_type", pageContext.c()).setProperty("elapsed", Long.valueOf(j));
        if (exc == null) {
            cause = "";
        } else {
            cause = exc.getCause();
        }
        property.setProperty("error", cause).a();
    }
}
