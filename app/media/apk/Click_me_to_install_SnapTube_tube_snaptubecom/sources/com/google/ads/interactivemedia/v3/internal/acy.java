package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class acy extends WebChromeClient {
    final /* synthetic */ aeb a;
    final /* synthetic */ List b;
    private final /* synthetic */ Context c;

    public acy(Context context, aeb aebVar, List list) {
        this.c = context;
        this.a = aebVar;
        this.b = list;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        webViewTransport.setWebView(new WebView(this.c));
        webViewTransport.getWebView().setWebViewClient(new acz(this));
        message.sendToTarget();
        return true;
    }
}
