package com.mopub.common;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mopub.common.b;
import com.mopub.common.util.Drawables;
import java.util.EnumSet;
import o.xz8;
import o.zu4;
/* loaded from: classes3.dex */
public class a extends WebViewClient {
    public static final EnumSet b = EnumSet.of(UrlAction.HANDLE_PHONE_SCHEME, UrlAction.OPEN_APP_MARKET, UrlAction.OPEN_IN_APP_BROWSER, UrlAction.HANDLE_SHARE_TWEET, UrlAction.FOLLOW_DEEP_LINK_WITH_FALLBACK, UrlAction.FOLLOW_DEEP_LINK);
    public MoPubBrowser a;

    /* renamed from: com.mopub.common.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0337a implements b.f {
        public C0337a() {
        }

        @Override // com.mopub.common.b.f
        public void a(String str, UrlAction urlAction) {
            if (urlAction.equals(UrlAction.OPEN_IN_APP_BROWSER)) {
                a.this.a.G0().loadUrl(str);
            } else {
                a.this.a.finish();
            }
        }

        @Override // com.mopub.common.b.f
        public void b(String str, UrlAction urlAction) {
        }
    }

    public a(MoPubBrowser moPubBrowser) {
        this.a = moPubBrowser;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Drawable createDrawable;
        Drawable createDrawable2;
        super.onPageFinished(webView, str);
        if (webView.canGoBack()) {
            createDrawable = Drawables.LEFT_ARROW.createDrawable(this.a);
        } else {
            createDrawable = Drawables.UNLEFT_ARROW.createDrawable(this.a);
        }
        this.a.B0().setImageDrawable(createDrawable);
        if (webView.canGoForward()) {
            createDrawable2 = Drawables.RIGHT_ARROW.createDrawable(this.a);
        } else {
            createDrawable2 = Drawables.UNRIGHT_ARROW.createDrawable(this.a);
        }
        this.a.D0().setImageDrawable(createDrawable2);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.a.D0().setImageDrawable(Drawables.UNRIGHT_ARROW.createDrawable(this.a));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        zu4.a("MoPubBrowser error: " + str);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return xz8.a.a(this, webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new b.d().c(b).d().b(new C0337a()).a().g(this.a.getApplicationContext(), str, true, null);
    }
}
