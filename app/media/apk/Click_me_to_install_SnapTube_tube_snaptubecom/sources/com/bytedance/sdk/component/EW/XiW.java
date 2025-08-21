package com.bytedance.sdk.component.EW;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
/* loaded from: classes.dex */
public class XiW extends EW {
    static final /* synthetic */ boolean AJB = true;
    protected String dZO;
    protected WebView seu;

    @Override // com.bytedance.sdk.component.EW.EW
    public Context EW(AJB ajb) {
        Context context = ajb.oA;
        if (context != null) {
            return context;
        }
        WebView webView = ajb.EW;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.EW.EW
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    public void NP(AJB ajb) {
        this.seu = ajb.EW;
        this.dZO = ajb.lc;
        if (ajb.Wd) {
            return;
        }
        lc();
    }

    public void Zd() {
        this.seu.removeJavascriptInterface(this.dZO);
    }

    @Override // com.bytedance.sdk.component.EW.EW
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void lc() {
        if (!AJB && this.seu == null) {
            throw new AssertionError();
        }
        this.seu.addJavascriptInterface(this, this.dZO);
    }

    @Override // com.bytedance.sdk.component.EW.EW
    public String EW() {
        return this.seu.getUrl();
    }

    @Override // com.bytedance.sdk.component.EW.EW
    public void NP() {
        super.NP();
        Zd();
    }

    @Override // com.bytedance.sdk.component.EW.EW
    public void EW(String str, Mw mw) {
        if (mw != null && !TextUtils.isEmpty(mw.dZO)) {
            String str2 = mw.dZO;
            EW(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.EW(str, mw);
    }

    @Override // com.bytedance.sdk.component.EW.EW
    public void EW(String str) {
        EW(str, "javascript:" + this.dZO + "._handleMessageFromToutiao(" + str + ")");
    }

    private void EW(String str, final String str2) {
        if (this.bTk || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.EW.XiW.1
            @Override // java.lang.Runnable
            public void run() {
                if (XiW.this.bTk) {
                    return;
                }
                try {
                    XiW.this.seu.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.Zd.post(runnable);
        } else {
            runnable.run();
        }
    }
}
