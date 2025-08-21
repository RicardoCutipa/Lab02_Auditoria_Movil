package com.snaptube.ads.view;

import android.content.Context;
import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import o.v00;
/* loaded from: classes3.dex */
public class AdWebView extends BaseAdWebView {
    public AdWebView(Context context) {
        super(context);
        f();
        getSettings().setJavaScriptEnabled(true);
        e();
        setPluginState(true);
        setBackgroundColor(getResources().getColor(17170445));
    }

    public final void e() {
        getSettings().setDomStorageEnabled(true);
        getSettings().setCacheMode(-1);
    }

    public final void f() {
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        getSettings().setSupportZoom(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
    }

    public void g(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            loadData(v00.f(str.getBytes(), 1), "text/html", "base64");
        } else {
            loadData(str, "text/html", "utf-8");
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        WebSettings settings;
        if (this.a || (settings = getSettings()) == null) {
            return;
        }
        settings.setJavaScriptEnabled(false);
        super.stopLoading();
        settings.setJavaScriptEnabled(true);
    }
}
