package com.google.ads.interactivemedia.v3.internal;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import o.ne6;
@SuppressLint({"SetJavaScriptEnabled", "NewApi"})
/* loaded from: classes2.dex */
public final class adz {
    private final aeb a;
    private final WebView b;

    public adz(Context context, aeb aebVar) {
        this((WebView) ne6.r("com.snaptube.ads.AdVastWebView").d(context).i(), aebVar);
    }

    public static final void c(String str) {
        if (adk.a(adk.LIFECYCLE)) {
            Log.d("IMASDK", str);
        }
    }

    public final WebView a() {
        return this.b;
    }

    public final void b(String str) {
        try {
            ado a = ado.a(str);
            a(false, a, str);
            this.a.a(a);
        } catch (IllegalArgumentException unused) {
            String valueOf = String.valueOf(str);
            String str2 = "Invalid internal message, ignoring. Please make sure the Google IMA SDK library is up to date. Message: ";
            if (valueOf.length() != 0) {
                str2 = "Invalid internal message, ignoring. Please make sure the Google IMA SDK library is up to date. Message: ".concat(valueOf);
            }
            Log.w("IMASDK", str2);
        } catch (Exception e) {
            String valueOf2 = String.valueOf(str);
            String str3 = "An internal error occured parsing message from javascript.  Message to be parsed: ";
            if (valueOf2.length() != 0) {
                str3 = "An internal error occured parsing message from javascript.  Message to be parsed: ".concat(valueOf2);
            }
            Log.e("IMASDK", str3, e);
        }
    }

    private adz(WebView webView, aeb aebVar) {
        this.a = aebVar;
        this.b = webView;
        webView.setBackgroundColor(0);
        webView.getSettings().setMixedContentMode(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new aea(this));
        webView.setWebChromeClient(new WebChromeClient() { // from class: com.google.ads.interactivemedia.v3.internal.adz.1
            @Override // android.webkit.WebChromeClient
            public Bitmap getDefaultVideoPoster() {
                Bitmap bitmap;
                try {
                    bitmap = super.getDefaultVideoPoster();
                } catch (Exception unused) {
                    bitmap = null;
                }
                if (bitmap == null) {
                    return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
                }
                return bitmap;
            }
        });
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(webView, true);
    }

    public final void a(String str) {
        this.b.loadUrl(str);
    }

    @TargetApi(19)
    public final void a(ado adoVar) {
        String e = adoVar.e();
        a(true, adoVar, e);
        try {
            this.b.evaluateJavascript(e, null);
        } catch (IllegalStateException unused) {
            this.b.loadUrl(e);
        }
    }

    private static final void a(boolean z, ado adoVar, String str) {
        String str2 = z ? "Sending javascript msg: " : "Received msg: ";
        if (adk.a(adk.VERBOSE)) {
            String valueOf = String.valueOf(adoVar);
            StringBuilder sb = new StringBuilder(str2.length() + 7 + valueOf.length() + String.valueOf(str).length());
            sb.append(str2);
            sb.append(valueOf);
            sb.append("; URL: ");
            sb.append(str);
            Log.d("IMASDK", sb.toString());
        } else if (adk.a(adk.ABRIDGED)) {
            String name = adoVar.a().name();
            String name2 = adoVar.b().name();
            StringBuilder sb2 = new StringBuilder(str2.length() + 17 + String.valueOf(name).length() + String.valueOf(name2).length());
            sb2.append(str2);
            sb2.append("Channel: ");
            sb2.append(name);
            sb2.append("; type: ");
            sb2.append(name2);
            Log.d("IMASDK", sb2.toString());
        }
    }
}
