package o;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
/* loaded from: classes3.dex */
public interface oa3 extends ku3 {
    ExtractResult extract(PageContext pageContext, pd3 pd3Var);

    boolean hostMatches(String str);

    boolean isUrlSupported(String str);

    WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest);

    boolean test(String str);
}
