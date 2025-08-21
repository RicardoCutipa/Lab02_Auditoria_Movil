package com.google.ads.interactivemedia.v3.internal;

import android.webkit.WebView;
/* loaded from: classes2.dex */
final class y implements Runnable {
    private WebView a;
    private final /* synthetic */ x b;

    public y(x xVar) {
        WebView webView;
        this.b = xVar;
        webView = xVar.a;
        this.a = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.destroy();
    }
}
