package com.snaptube.premium.hybrid.listener;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.hybrid.listener.b;
import o.dq3;
import o.wq7;
/* loaded from: classes4.dex */
public final class a implements b {
    @Override // com.snaptube.premium.hybrid.listener.b
    public void e(WebView webView, String str) {
        b.a.a(this, webView, str);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public boolean n(WebView webView, String str) {
        Intent b;
        if (webView != null && str != null) {
            if (wq7.M(str, "intent://", false, 2, null) && (b = dq3.b(str)) != null) {
                NavigationManager.q1(webView.getContext(), b);
                return true;
            } else if (wq7.M(str, "market://", false, 2, null)) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(268435456);
                NavigationManager.q1(webView.getContext(), intent);
                return true;
            } else {
                return b.a.g(this, webView, str);
            }
        }
        return b.a.g(this, webView, str);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void s(WebView webView, int i, String str, String str2) {
        b.a.e(this, webView, i, str, str2);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void u(WebView webView, int i) {
        b.a.c(this, webView, i);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void v(WebView webView, String str, Bitmap bitmap) {
        b.a.b(this, webView, str, bitmap);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void w(WebView webView, String str) {
        b.a.d(this, webView, str);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public boolean x(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return b.a.f(this, webView, valueCallback, fileChooserParams);
    }
}
