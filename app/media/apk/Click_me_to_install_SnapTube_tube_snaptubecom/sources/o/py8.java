package o;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class py8 {
    public static final py8 a = new py8();

    public static final void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(webResourceRequest, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(webResourceResponse, "errorResponse");
        if (webResourceResponse.getStatusCode() == 429) {
            String originalUrl = webView.getOriginalUrl();
            String uri = webResourceRequest.getUrl().toString();
            cr3.e(uri, "url.toString()");
            if (StringsKt__StringsKt.R(uri, "instagram.com/accounts/login/?", false, 2, null) && !TextUtils.equals(originalUrl, "https://www.instagram.com/")) {
                webView.loadUrl("https://www.instagram.com/");
            }
        }
    }
}
