package com.google.ads.interactivemedia.v3.internal;

import android.webkit.WebView;
/* loaded from: classes2.dex */
final class p implements Runnable {
    private final /* synthetic */ WebView a;
    private final /* synthetic */ String b;

    public p(WebView webView, String str) {
        this.a = webView;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.loadUrl(this.b);
    }
}
