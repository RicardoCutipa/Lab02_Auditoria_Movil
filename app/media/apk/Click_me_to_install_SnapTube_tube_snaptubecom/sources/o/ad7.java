package o;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import java.util.regex.Pattern;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class ad7 implements fg3 {
    public final Pattern[] d;
    public final Pattern[] e;
    public final iu3 f;
    public SiteExtractLog g = new SiteExtractLog();

    public ad7(SiteInjectCode siteInjectCode, String[] strArr, String[] strArr2) {
        this.f = new iu3(siteInjectCode);
        this.e = a(strArr);
        this.d = a(strArr2);
    }

    public final Pattern[] a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        Pattern[] patternArr = new Pattern[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            patternArr[i] = Pattern.compile(strArr[i]);
        }
        return patternArr;
    }

    @Override // o.fg3, o.oa3
    public abstract /* synthetic */ ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception;

    @Override // o.fg3, o.ku3
    public JSONObject getInjectionCode(String str) throws Exception {
        return this.f.getInjectionCode(str);
    }

    @Override // o.fg3, o.oa3
    public boolean hostMatches(String str) {
        String host;
        if (this.e == null || (host = Uri.parse(str).getHost()) == null) {
            return false;
        }
        for (Pattern pattern : this.e) {
            if (pattern.matcher(host).matches()) {
                return true;
            }
        }
        return false;
    }

    @Override // o.fg3, o.ku3
    public boolean isJavaScriptControlled(String str) {
        return this.f.isJavaScriptControlled(str);
    }

    @Override // o.fg3, o.oa3
    public boolean isUrlSupported(String str) {
        if (this.d == null) {
            return false;
        }
        Uri parse = Uri.parse(str);
        String path = parse.getPath();
        if (parse.getQuery() != null) {
            path = path + "?" + parse.getQuery();
        }
        for (Pattern pattern : this.d) {
            if (pattern.matcher(path).matches()) {
                return true;
            }
        }
        return false;
    }

    @Override // o.oa3
    public /* synthetic */ WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return na3.a(this, webResourceRequest);
    }

    @Override // o.fg3, o.oa3
    public boolean test(String str) {
        if (hostMatches(str) && isUrlSupported(str)) {
            return true;
        }
        return false;
    }
}
