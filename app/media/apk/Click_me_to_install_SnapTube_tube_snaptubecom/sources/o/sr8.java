package o;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.views.BaseWebChromeClient;
import com.snaptube.util.ProductionEnv;
import com.tobiasrohloff.view.NestedScrollWebView;
import java.lang.ref.WeakReference;
import kotlin.text.StringsKt__StringsKt;
import o.wa0;
/* loaded from: classes4.dex */
public final class sr8 implements DownloadListener {
    public static final a e = new a(null);
    public final WeakReference a;
    public WebViewClient b;
    public BaseWebChromeClient c;
    public final WebView d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String b(String str) {
            cr3.f(str, "url");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            int g0 = StringsKt__StringsKt.g0(str, '#', 0, false, 6, null);
            if (g0 > 0) {
                str = str.substring(0, g0);
                cr3.e(str, "substring(...)");
            }
            int g02 = StringsKt__StringsKt.g0(str, '?', 0, false, 6, null);
            if (g02 > 0) {
                str = str.substring(0, g02);
                cr3.e(str, "substring(...)");
            }
            int g03 = StringsKt__StringsKt.g0(str, '/', 0, false, 6, null);
            if (g03 >= 0) {
                String substring = str.substring(g03 + 1);
                cr3.e(substring, "substring(...)");
                return substring;
            }
            return str;
        }

        public final void c(WebView webView) {
            String userAgentString = webView.getSettings().getUserAgentString();
            if (!TextUtils.isEmpty(userAgentString)) {
                cr3.e(userAgentString, "userAgent");
                if (StringsKt__StringsKt.R(userAgentString, "; wv)", false, 2, null)) {
                    webView.getSettings().setUserAgentString(wq7.G(userAgentString, "; wv)", ")", false, 4, null));
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void F1(WebView webView, String str);

        void I1(WebView webView);

        boolean O1(ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams);

        void T1(WebView webView, Bitmap bitmap);

        void U(View view, WebChromeClient.CustomViewCallback customViewCallback);

        void U1();

        void d0(ValueCallback valueCallback, String str, String str2);

        void e(WebView webView, String str);

        boolean e2(WebView webView, boolean z, boolean z2, Message message);

        void f2(WebView webView, String str, boolean z);

        void i(WebView webView, String str);

        void j(WebView webView, String str);

        boolean n(WebView webView, String str);

        boolean o(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult);

        void onDownloadStart(String str, String str2, String str3, String str4, long j);

        void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

        void s(WebView webView, int i, String str, String str2);

        boolean s2(WebView webView, String str);

        void u(WebView webView, int i);

        void v(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

        void v2(WebView webView, String str, Intent intent);

        WebResourceResponse w(WebView webView, WebResourceRequest webResourceRequest);

        WebResourceResponse x(WebView webView, String str);
    }

    public sr8(b bVar, WebView webView, long j) {
        cr3.f(bVar, "delegate");
        cr3.f(webView, "webView");
        this.a = new WeakReference(bVar);
        this.d = webView;
        l(webView, j);
    }

    public static final String a(String str) {
        return e.b(str);
    }

    public final WebChromeClient b() {
        return this.c;
    }

    public final WebViewClient c() {
        return this.b;
    }

    public final boolean d() {
        BaseWebChromeClient baseWebChromeClient = this.c;
        if (baseWebChromeClient != null) {
            cr3.c(baseWebChromeClient);
            if (baseWebChromeClient.isVideoFullscreen()) {
                BaseWebChromeClient baseWebChromeClient2 = this.c;
                cr3.c(baseWebChromeClient2);
                baseWebChromeClient2.onBackPressed();
                return true;
            }
        }
        WebView webView = this.d;
        if (webView != null && webView.canGoBack()) {
            this.d.goBack();
            return true;
        }
        return false;
    }

    public final boolean e() {
        WebView webView = this.d;
        if (webView != null && webView.canGoForward()) {
            this.d.goForward();
            return true;
        }
        return false;
    }

    public final void f(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "https://www.google.com/";
        }
        WebView webView = this.d;
        if (webView != null) {
            lz8.f().k(webView, str);
        }
    }

    public final void g() {
        h();
    }

    public final void h() {
        WebView webView = this.d;
        if (webView != null) {
            webView.stopLoading();
            ViewGroup viewGroup = null;
            this.d.setWebChromeClient(null);
            this.d.setDownloadListener(null);
            ViewParent parent = this.d.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            }
            if (viewGroup != null) {
                viewGroup.removeView(this.d);
            }
            this.d.removeAllViews();
            this.d.destroy();
        }
    }

    public final void i() {
        WebView webView;
        if (vv7.a(11) && (webView = this.d) != null) {
            webView.onResume();
        }
    }

    public final void j() {
        String str;
        WebView webView;
        if (vv7.a(11)) {
            try {
                if (Config.I3()) {
                    WebView webView2 = this.d;
                    if (webView2 != null) {
                        str = webView2.getUrl();
                    } else {
                        str = null;
                    }
                    if (VideoWebViewFragment.S3(str) && (webView = this.d) != null) {
                        webView.reload();
                    }
                }
                WebView webView3 = this.d;
                if (webView3 != null) {
                    webView3.onPause();
                }
            } catch (RuntimeException e2) {
                ProductionEnv.throwExceptForDebugging(e2);
            }
        }
        BaseWebChromeClient baseWebChromeClient = this.c;
        if (baseWebChromeClient != null && baseWebChromeClient.isVideoFullscreen()) {
            baseWebChromeClient.onHideCustomView();
        }
    }

    public final void k() {
        BaseWebChromeClient baseWebChromeClient = this.c;
        if (baseWebChromeClient != null) {
            baseWebChromeClient.onBackPressed();
        }
        WebView webView = this.d;
        if (webView != null) {
            webView.reload();
        }
    }

    public final void l(WebView webView, long j) {
        cr3.f(webView, "webView");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setAllowFileAccessFromFileURLs(true);
        webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
        webView.getSettings().setSupportMultipleWindows(true);
        if (z35.G(webView.getContext())) {
            webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        WebViewClient gr8Var = new gr8((b) this.a.get());
        this.b = gr8Var;
        webView.setWebViewClient(gr8Var);
        BaseWebChromeClient baseWebChromeClient = new BaseWebChromeClient(webView.getContext(), (b) this.a.get(), j, NestedScrollWebView.f);
        this.c = baseWebChromeClient;
        webView.setWebChromeClient(baseWebChromeClient);
        webView.setDownloadListener(this);
        WebView.setWebContentsDebuggingEnabled(t57.m());
        webView.setBackgroundResource(R.color.transparent);
        e.c(webView);
        wa0.a.b(webView);
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        WebView webView;
        cr3.f(str, "url");
        cr3.f(str2, "userAgent");
        cr3.f(str3, "contentDisposition");
        cr3.f(str4, "mimetype");
        wa0.b bVar = wa0.a;
        if (!bVar.c(str)) {
            b bVar2 = (b) this.a.get();
            if (bVar2 != null) {
                bVar2.onDownloadStart(str, str2, str3, str4, j);
                return;
            }
            return;
        }
        ya0 a2 = bVar.a(str);
        if (a2 != null && (webView = this.d) != null) {
            webView.loadUrl(a2.b(str));
        }
    }
}
