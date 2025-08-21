package com.snaptube.extractor.pluginlib;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.widget.Toast;
import com.snaptube.extractor.pluginlib.ExtractorWrapper;
import com.snaptube.extractor.pluginlib.common.ExtractionException;
import com.snaptube.extractor.pluginlib.models.ExtractError;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.ab2;
import o.ax5;
import o.bb2;
import o.cd7;
import o.fg3;
import o.ga2;
import o.gm3;
import o.hb9;
import o.ka2;
import o.km5;
import o.kn8;
import o.oa2;
import o.pd3;
import o.qa3;
import o.x83;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class ExtractorWrapper implements qa3 {
    private static final Pattern PATTER_URL_FIX = Pattern.compile("^(\\S+).*", 32);
    public static final String TAG = "ExtractorWrapper";
    private final bb2 extractSourceTracker;
    private final List<fg3> mSites;
    private final Handler mainHandler;

    /* loaded from: classes3.dex */
    public class a implements pd3 {
        public final /* synthetic */ km5 d;

        public a(km5 km5Var) {
            this.d = km5Var;
        }

        @Override // o.pd3
        public void a(ExtractResult extractResult) {
            this.d.a(extractResult);
        }
    }

    public ExtractorWrapper(List<fg3> list) {
        this.mSites = list == null ? new LinkedList<>() : list;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.extractSourceTracker = new bb2();
    }

    private fg3 findSite(String str) {
        if (str != null && !str.isEmpty()) {
            for (fg3 fg3Var : this.mSites) {
                if (fg3Var.hostMatches(str)) {
                    return fg3Var;
                }
            }
        }
        return null;
    }

    public static String fixHiddenFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.startsWith(".")) {
            return str;
        }
        return str.replaceAll("^\\.", "_");
    }

    private static String fixTabChar(String str) {
        if (ax5.b() > 73400000) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str.replaceAll("\t", "_");
    }

    private void fixTitle(ExtractResult extractResult) {
        if (extractResult != null && extractResult.j() != null) {
            VideoInfo j = extractResult.j();
            String title = j.getTitle();
            if (TextUtils.isEmpty(title)) {
                return;
            }
            j.setTitle(fixHiddenFile(fixTabChar(title)));
        }
    }

    private String fixUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Matcher matcher = PATTER_URL_FIX.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$extract$0(bb2.b bVar, String str) {
        Toast.makeText(bVar.b(), str, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$extract$1(PageContext pageContext, pd3 pd3Var, String str, String str2) {
        pageContext.n("redirected_url", str2);
        ExtractResult extractResult = new ExtractResult();
        extractResult.r(pageContext);
        extractResult.q("url_redirect_success");
        pd3Var.a(extractResult);
    }

    public String extract(String str, Object obj) throws Exception {
        final PageContext b = PageContext.b(new JSONObject(str));
        boolean equals = "player".equals(ab2.c(b.j()));
        b.r(ab2.e(b.j(), "extract_from"));
        if (equals) {
            b.n("from_player", Boolean.TRUE);
        }
        if (!equals && hb9.B(b.j())) {
            x83 a2 = gm3.d().a();
            a2.checkAndWait(TimeUnit.SECONDS.toMillis(10L));
            if (!a2.isAvailable(true)) {
                final bb2.b h = this.extractSourceTracker.h(obj);
                if (h.c()) {
                    final String str2 = "Code:" + gm3.d().a().getLastHttpStatusCode() + " This website is not available in your country or region.";
                    if (h.b() != null) {
                        this.mainHandler.post(new Runnable() { // from class: o.yb2
                            @Override // java.lang.Runnable
                            public final void run() {
                                ExtractorWrapper.lambda$extract$0(bb2.b.this, str2);
                            }
                        });
                        Log.i(TAG, "from choose format fragment");
                    }
                    if (h.a() != null) {
                        this.mainHandler.post(h.a());
                    }
                    throw new ExtractionException(ExtractError.NOT_SUPPORTED, str2);
                }
            }
        }
        km5 i = km5.i(obj);
        final a aVar = new a(i);
        String j = b.j();
        try {
            b.r(fixUrl(j));
            kn8.j().p(new oa2() { // from class: o.zb2
                @Override // o.oa2
                public final void a(String str3, String str4) {
                    ExtractorWrapper.lambda$extract$1(PageContext.this, aVar, str3, str4);
                }
            });
            fg3 findSite = findSite(b.j());
            if (i == null) {
                aVar = null;
            }
            ExtractResult extract = findSite.extract(b, aVar);
            b.r(j);
            kn8.j().p(null);
            ga2.d();
            fixTitle(extract);
            if (extract == null) {
                return null;
            }
            return extract.v().toString();
        } catch (Throwable th) {
            try {
                ka2.c(th);
                throw th;
            } catch (Throwable th2) {
                b.r(j);
                kn8.j().p(null);
                ga2.d();
                throw th2;
            }
        }
    }

    public String getInjectionCode(String str) throws Exception {
        JSONObject jSONObject;
        fg3 findSite = findSite(str);
        if (findSite != null) {
            jSONObject = findSite.getInjectionCode(str);
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }

    public Boolean hostMatches(String str) {
        boolean z;
        if (findSite(str) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isJavaScriptControlled(String str) {
        boolean z;
        fg3 findSite = findSite(str);
        if (findSite != null && findSite.isJavaScriptControlled(str)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isUrlSupported(String str) {
        boolean z;
        fg3 findSite = findSite(str);
        if (findSite != null && findSite.isUrlSupported(str)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return cd7.d(webResourceRequest);
    }

    public Boolean test(String str) {
        boolean z;
        fg3 findSite = findSite(str);
        if (findSite != null && findSite.test(str)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
