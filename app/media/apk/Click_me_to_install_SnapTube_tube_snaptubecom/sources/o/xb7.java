package o;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class xb7 extends x73 {
    public static final a d = new a(null);
    public final l0 b;
    public final com.snaptube.premium.hybrid.listener.b c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb7(l0 l0Var, com.snaptube.premium.hybrid.listener.b bVar) {
        super(l0Var);
        cr3.f(l0Var, "mHybrid");
        this.b = l0Var;
        this.c = bVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        ProductionEnv.debugLog("SimpleWebViewClient", "onPageFinished, url: " + str);
        com.snaptube.premium.hybrid.listener.b bVar = this.c;
        if (bVar != null) {
            bVar.e(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        ProductionEnv.debugLog("SimpleWebViewClient", "onPageStarted. url: " + str);
        com.snaptube.premium.hybrid.listener.b bVar = this.c;
        if (bVar != null) {
            bVar.v(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        ProductionEnv.debugLog("SimpleWebViewClient", "onReceivedError. errorCode: " + i + ", description: " + str + ", failingUrl: " + str2);
        com.snaptube.premium.hybrid.listener.b bVar = this.c;
        if (bVar != null) {
            bVar.s(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView != null && renderProcessGoneDetail != null) {
            return xz8.a.a(this, webView, renderProcessGoneDetail);
        }
        return true;
    }

    @Override // o.x73, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ProductionEnv.debugLog("SimpleWebViewClient", "shouldOverrideUrlLoading. url: " + str);
        com.snaptube.premium.hybrid.listener.b bVar = this.c;
        if (bVar != null && bVar.n(webView, str)) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
