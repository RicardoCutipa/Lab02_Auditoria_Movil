package o;

import android.text.TextUtils;
import android.util.Log;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.SoundCloudVideoExtractor;
import com.snaptube.video.videoextractor.model.DetailPageRules;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class s54 extends ad7 {
    public DetailPageRules.SiteRules h;

    public s54() {
        super(SiteInjectCode.LOCAL_BUNDLE, null, null);
        try {
            if (kn8.j() == null) {
                kn8.n(new kh(), new hh(), new ci(), new gh());
                b();
            }
            k78.b().e(new i78() { // from class: o.r54
                @Override // o.i78
                public final g78 a() {
                    return new ln8();
                }
            });
            hu3.b().e(new xo());
            this.h = kn8.j().l();
        } catch (IOException | InvocationTargetException unused) {
            Log.e("site:bundle", "initialize VideoExtractorManager failed");
        }
    }

    public static String c(Map map) {
        if (map != null && map.size() != 0) {
            b03 b = new c03().e().b();
            StringBuilder sb = new StringBuilder("{\n");
            for (String str : map.keySet()) {
                sb.append("\t");
                sb.append(str);
                sb.append(":");
                e(b, sb, map.get(str));
                sb.append("\n");
            }
            sb.append("}");
            return sb.toString();
        }
        return "";
    }

    public static void e(b03 b03Var, StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else if (!obj.getClass().isPrimitive() && !(obj instanceof Number) && !(obj instanceof String)) {
            try {
                sb.append(b03Var.x(obj));
            } catch (Exception unused) {
                sb.append(obj);
            }
        } else {
            sb.append(obj);
        }
    }

    public final void b() {
        kn8 j = kn8.j();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.snaptube.video.videoextractor.impl.d());
        arrayList.add(new as4());
        arrayList.add(new e87());
        arrayList.add(new f87());
        arrayList.add(new com.snaptube.video.videoextractor.impl.c());
        arrayList.add(new com.snaptube.video.videoextractor.impl.v());
        arrayList.add(new com.snaptube.video.videoextractor.impl.i(true));
        arrayList.add(new ij0());
        arrayList.add(new com.snaptube.video.videoextractor.impl.n());
        arrayList.add(new com.snaptube.video.videoextractor.impl.p());
        arrayList.add(new com.snaptube.video.videoextractor.impl.u());
        arrayList.add(new com.snaptube.video.videoextractor.impl.r());
        arrayList.add(new com.snaptube.video.videoextractor.impl.b());
        arrayList.add(new com.snaptube.video.videoextractor.impl.h());
        arrayList.add(new com.snaptube.video.videoextractor.impl.j());
        if (n53.c()) {
            arrayList.add(new eg());
        }
        arrayList.add(new com.snaptube.video.videoextractor.impl.y());
        arrayList.add(new com.snaptube.video.videoextractor.impl.x());
        arrayList.add(new com.snaptube.video.videoextractor.impl.e());
        arrayList.add(new sn3());
        arrayList.add(new com.snaptube.video.videoextractor.impl.m());
        arrayList.add(new com.snaptube.video.videoextractor.impl.l());
        arrayList.add(new com.snaptube.video.videoextractor.impl.k());
        arrayList.add(new com.snaptube.video.videoextractor.impl.o());
        arrayList.add(new tq5());
        arrayList.add(new com.snaptube.video.videoextractor.impl.w());
        arrayList.add(new we7());
        arrayList.add(new ye7());
        arrayList.add(new r18());
        arrayList.add(new e42());
        arrayList.add(new com.snaptube.video.videoextractor.impl.q());
        if (gm3.d().c().b()) {
            arrayList.add(new com.snaptube.video.videoextractor.impl.s());
        }
        if (d()) {
            arrayList.add(new s69());
            arrayList.add(new SoundCloudVideoExtractor());
            arrayList.add(new hb0());
        }
        j.a(arrayList);
    }

    public final boolean d() {
        if (ax5.c(ax5.a()) >= 5250000) {
            return true;
        }
        return false;
    }

    @Override // o.ad7, o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        String[] f;
        String str;
        f(pageContext);
        HashMap hashMap = new HashMap();
        SiteExtractLog siteExtractLog = new SiteExtractLog();
        int i = 0;
        for (String str2 : pageContext.f()) {
            hashMap.put(str2, pageContext.e(str2));
            siteExtractLog.putInfo(str2, pageContext.e(str2));
        }
        ExtractResult extractResult = new ExtractResult();
        extractResult.r(pageContext);
        try {
            siteExtractLog.putInfo("url", pageContext.j());
            extractResult.u(jn8.convert(kn8.j().b(pageContext.j(), hashMap)));
            return extractResult;
        } catch (ExtractException e) {
            Log.d("site:bundle", e.toString());
            int errorCode = e.getErrorCode();
            if (errorCode >= 0) {
                i = errorCode;
            }
            if (i < 100 && i != 12 && e.getCause() != null && (e.getCause() instanceof IOException)) {
                i = 14;
            }
            la2 extractInfo = e.getExtractInfo();
            if (extractInfo != null && extractInfo.b() != null && (str = (String) extractInfo.b().get("body")) != null) {
                siteExtractLog.putInfo("body", str);
            }
            j68.c(c(siteExtractLog.getExtractInfo()));
            siteExtractLog.putInfo(SiteExtractLog.INFO_EXTRACT_MSG, Log.getStackTraceString(e));
            throw new com.snaptube.extractor.pluginlib.common.ExtractException(i, e.getMessage(), e, siteExtractLog);
        } catch (URISyntaxException e2) {
            j68.c(c(siteExtractLog.getExtractInfo()));
            siteExtractLog.putInfo(SiteExtractLog.INFO_EXTRACT_MSG, Log.getStackTraceString(e2));
            throw new com.snaptube.extractor.pluginlib.common.ExtractException(1, "wrong uri syntax", siteExtractLog);
        }
    }

    public final void f(PageContext pageContext) {
        String j = pageContext.j();
        if ((j.contains("animeflv.net") || j.contains("animeyt.tv") || j.contains("pornhub.com") || j.contains("instagram.com") || j.contains("twitter.com") || "x.com".equals(yb8.c(j))) && pageContext.e(SiteExtractLog.INFO_COOKIE) == null && pageContext.e("userAgent") == null) {
            String b = p73.b(pageContext.j());
            if (!TextUtils.isEmpty(b)) {
                pageContext.n(SiteExtractLog.INFO_COOKIE, b);
            }
            Object a = pg8.a();
            if (a != null) {
                pageContext.n("userAgent", a);
            }
        }
    }

    @Override // o.ad7, o.fg3, o.oa3
    public boolean hostMatches(String str) {
        return jn8.hostMatches(str, this.h);
    }

    @Override // o.ad7, o.fg3, o.oa3
    public boolean isUrlSupported(String str) {
        return jn8.isUrlSupported(str, this.h, true);
    }
}
