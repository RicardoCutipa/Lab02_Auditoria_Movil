package o;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.premium.extractor.TraceContext;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class hb2 implements oa3 {
    public List d = new ArrayList();

    /* loaded from: classes4.dex */
    public class a implements pd3 {
        public final /* synthetic */ pd3 d;
        public final /* synthetic */ PageContext e;

        public a(pd3 pd3Var, PageContext pageContext) {
            this.d = pd3Var;
            this.e = pageContext;
        }

        @Override // o.pd3
        public void a(ExtractResult extractResult) {
            this.d.a(hb2.g(this.e, extractResult));
        }
    }

    /* loaded from: classes4.dex */
    public class b implements pu2 {
        public b() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public oa3 call(String str) {
            return hb2.this.e(str);
        }
    }

    public static ExtractResult g(PageContext pageContext, ExtractResult extractResult) {
        if (pageContext != null && extractResult != null && extractResult.j() != null) {
            if (TextUtils.isEmpty(extractResult.j().getSource())) {
                extractResult.j().setSource(pageContext.j());
            }
            if (TextUtils.isEmpty(extractResult.j().getTitle())) {
                extractResult.j().setTitle(pageContext.i("title"));
            }
            if (TextUtils.isEmpty(extractResult.j().getThumbnailUrl())) {
                extractResult.j().setThumbnailUrl(pageContext.i("thumbnail_url"));
            }
            if (extractResult.j().getDurationInSecond() == 0 && pageContext.e(IntentUtil.DURATION) != null) {
                extractResult.j().setDurationInSecond(Long.parseLong(pageContext.i(IntentUtil.DURATION)));
            }
        }
        return extractResult;
    }

    public synchronized void c(oa3 oa3Var) {
        this.d.add(oa3Var);
    }

    public final boolean d() {
        for (oa3 oa3Var : this.d) {
        }
        return false;
    }

    public final synchronized oa3 e(String str) {
        for (oa3 oa3Var : this.d) {
            if (oa3Var.hostMatches(str)) {
                return oa3Var;
            }
        }
        return null;
    }

    @Override // o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        oa3 e;
        String j = pageContext.j();
        hd7 hd7Var = null;
        if (d()) {
            e = null;
            for (int i = 0; i < 3 && (e = (oa3) gn6.e(f(j, i))) == null; i++) {
            }
        } else {
            e = e(j);
        }
        if (e == null) {
            TraceContext.log("Can't find a proper extractor for url:", j);
            StringBuilder sb = new StringBuilder();
            sb.append("extractors: ");
            for (oa3 oa3Var : this.d) {
                sb.append(oa3Var.getClass().getSimpleName());
                sb.append(", ");
                if (oa3Var instanceof hd7) {
                    hd7Var = (hd7) oa3Var;
                }
            }
            sb.append("\n");
            if (hd7Var != null) {
                sb.append("SiteExtractor: ");
                sb.append(hd7Var.c());
                sb.append("\n");
            }
            TraceContext.log(sb.toString());
            throw new ExtractException(1, "Can't find a proper extractor:" + this.d.size() + " url:" + j);
        } else if (pd3Var == null) {
            return g(pageContext, e.extract(pageContext, null));
        } else {
            return g(pageContext, e.extract(pageContext, new a(pd3Var, pageContext)));
        }
    }

    public final rx.c f(String str, int i) {
        return rx.c.O(str).q(i * 2, TimeUnit.SECONDS).S(new b());
    }

    @Override // o.ku3
    public JSONObject getInjectionCode(String str) throws Exception {
        oa3 e = e(str);
        if (e == null) {
            return null;
        }
        return e.getInjectionCode(str);
    }

    @Override // o.oa3
    public boolean hostMatches(String str) {
        if (e(str) != null) {
            return true;
        }
        return false;
    }

    @Override // o.ku3
    public boolean isJavaScriptControlled(String str) {
        oa3 e = e(str);
        if (e != null && e.isJavaScriptControlled(str)) {
            return true;
        }
        return false;
    }

    @Override // o.oa3
    public boolean isUrlSupported(String str) {
        oa3 e = e(str);
        if (e != null && e.isUrlSupported(str)) {
            return true;
        }
        return false;
    }

    @Override // o.oa3
    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        for (oa3 oa3Var : this.d) {
            WebResourceResponse shouldInterceptRequest = oa3Var.shouldInterceptRequest(webResourceRequest);
            if (shouldInterceptRequest != null) {
                return shouldInterceptRequest;
            }
        }
        return null;
    }

    @Override // o.oa3
    public boolean test(String str) {
        oa3 e = e(str);
        if (e != null && e.test(str)) {
            return true;
        }
        return false;
    }
}
