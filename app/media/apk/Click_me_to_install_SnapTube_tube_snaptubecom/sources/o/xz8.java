package o;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.plugin.HostConfigType;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class xz8 {
    public static final xz8 a = new xz8();

    public final boolean a(WebViewClient webViewClient, WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean didCrash;
        String str;
        cr3.f(webViewClient, HostConfigType.CLIENT);
        cr3.f(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(renderProcessGoneDetail, "detail");
        String name = webViewClient.getClass().getName();
        String name2 = webView.getClass().getName();
        String name3 = webView.getContext().getClass().getName();
        didCrash = renderProcessGoneDetail.didCrash();
        if (!didCrash) {
            str = ", System killed the WebView rendering process to reclaim memory. Recreating...";
        } else {
            str = ", The WebView rendering process crashed!";
        }
        String str2 = "WebViewClient:" + name + ", WebView:" + name2 + " , context:" + name3 + str;
        try {
            ViewParent parent = webView.getParent();
            cr3.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(webView);
            webView.destroy();
        } catch (Throwable th) {
            str2 = str2 + "The WebView remove crashed! " + th.getMessage();
        }
        ProductionEnv.errorLog("WebViewRenderProcessHelper", new RuntimeException(str2));
        return true;
    }
}
