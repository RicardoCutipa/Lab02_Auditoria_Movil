package com.bytedance.sdk.openadsdk.core.widget.EW;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.ypP;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class lc {
    private final WeakReference<Context> EW;
    private boolean NP = true;
    private final boolean lc = true;
    private final boolean Zd = true;
    private final boolean oA = false;
    private final boolean bTk = true;
    private boolean oIF = true;

    private lc(Context context) {
        this.EW = new WeakReference<>(context);
    }

    public static lc EW(Context context) {
        return new lc(context);
    }

    public lc NP(boolean z) {
        this.NP = z;
        return this;
    }

    public static void NP(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            ypP.NP(th.toString());
        }
    }

    public lc EW(boolean z) {
        this.oIF = z;
        return this;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void EW(WebView webView) {
        if (webView == null || this.EW.get() == null) {
            return;
        }
        NP(webView);
        WebSettings settings = webView.getSettings();
        EW(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            ypP.EW("SSWebSettings", e.getMessage());
        }
        try {
            if (this.NP) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            ypP.EW("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.oIF) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            ypP.EW("SSWebSettings", th2.getMessage());
        }
    }

    private void EW(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            ypP.NP(th.toString());
        }
    }
}
