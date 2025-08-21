package com.mbridge.msdk.mbsignalcommon.windvane;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.ad;
/* loaded from: classes3.dex */
public final class l extends com.mbridge.msdk.mbsignalcommon.base.b {
    public static boolean b = true;
    protected String a = null;
    private int c = 0;
    private d d;

    private WebResourceResponse a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && j.d(str)) {
                ad.c("WindVaneWebViewClient", "is image " + str);
                Bitmap b2 = com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.c.m().c()).b(str);
                ad.c("WindVaneWebViewClient", "find image from cache " + str);
                if (b2 != null && !b2.isRecycled()) {
                    return new WebResourceResponse(j.e(str), "utf-8", com.mbridge.msdk.foundation.same.c.a.a(b2));
                }
                return null;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.a = str;
        d dVar = this.d;
        if (dVar != null) {
            dVar.a(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse a = a(str);
        if (a != null) {
            ad.c("WindVaneWebViewClient", "find WebResourceResponse url is " + str);
            return a;
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
