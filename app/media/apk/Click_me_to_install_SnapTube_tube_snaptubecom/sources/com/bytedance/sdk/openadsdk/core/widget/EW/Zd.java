package com.bytedance.sdk.openadsdk.core.widget.EW;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.Zd.YB;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.utils.Mw;
/* loaded from: classes.dex */
public class Zd extends WebChromeClient {
    private static final String EW = WebChromeClient.class.getSimpleName();
    private final DF NP;
    private com.bytedance.sdk.openadsdk.common.Zd Zd;
    private YB lc;

    public Zd(DF df) {
        this.NP = df;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str)) {
            EW(str);
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        YB yb = this.lc;
        if (yb != null) {
            yb.EW(webView, i);
        }
        com.bytedance.sdk.openadsdk.common.Zd zd = this.Zd;
        if (zd != null) {
            zd.EW(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    private boolean EW(@NonNull final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                Wd.lc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.EW.Zd.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Mw.EW(Uri.parse(str), Zd.this.NP);
                    }
                });
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public Zd(DF df, YB yb, com.bytedance.sdk.openadsdk.common.Zd zd) {
        this(df, yb);
        this.Zd = zd;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !EW(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    public Zd(DF df, YB yb) {
        this.NP = df;
        this.lc = yb;
    }
}
