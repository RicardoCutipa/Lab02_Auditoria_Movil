package com.bytedance.sdk.component.utils;

import android.annotation.TargetApi;
import android.webkit.WebView;
/* loaded from: classes.dex */
public class YB {
    private static final EW EW = new NP();

    /* loaded from: classes.dex */
    public static class EW {
        private EW() {
        }

        public void EW(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    @TargetApi(19)
    /* loaded from: classes.dex */
    public static class NP extends EW {
        private NP() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.YB.EW
        public void EW(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    boolean z = th instanceof IllegalStateException;
                }
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void EW(WebView webView, String str) {
        EW.EW(webView, str);
    }
}
