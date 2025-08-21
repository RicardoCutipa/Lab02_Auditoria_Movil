package com.google.ads.interactivemedia.v3.internal;

import android.annotation.SuppressLint;
import android.webkit.WebView;
/* loaded from: classes2.dex */
public class v {
    private ap a;
    private w b;
    private double c;

    public v() {
        e();
        this.a = new ap((WebView) null);
    }

    public void a() {
    }

    public void b() {
        this.a.clear();
    }

    public final WebView c() {
        return (WebView) this.a.get();
    }

    public final boolean d() {
        if (this.a.get() != null) {
            return true;
        }
        return false;
    }

    public final void e() {
        this.c = ho.f();
        this.b = w.AD_STATE_IDLE;
    }

    public final void a(WebView webView) {
        this.a = new ap(webView);
    }

    public final void b(String str, double d) {
        if (d > this.c) {
            w wVar = this.b;
            w wVar2 = w.AD_STATE_HIDDEN;
            if (wVar != wVar2) {
                this.b = wVar2;
                o.a().b(c(), str);
            }
        }
    }

    public final void a(String str, double d) {
        if (d > this.c) {
            this.b = w.AD_STATE_VISIBLE;
            o.a().b(c(), str);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public v(WebView webView) {
        this();
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        a(webView);
    }

    public final void a(float f) {
        o.a().a(c(), f);
    }
}
