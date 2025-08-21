package com.bytedance.sdk.openadsdk.core.widget.EW;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.utils.Mw;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class NP implements EW {
    DF EW;
    private com.bytedance.sdk.component.seu.Zd NP;
    private AtomicInteger lc = null;
    private boolean Zd = false;

    public void EW(boolean z) {
        this.Zd = z;
        if (z) {
            this.lc = new AtomicInteger(PS.Zd().ltG());
        } else {
            this.lc = new AtomicInteger(PS.Zd().Jd());
        }
    }

    public void NP() {
        AtomicInteger atomicInteger = this.lc;
        if (atomicInteger != null && atomicInteger.get() <= 0) {
            return;
        }
        try {
            this.lc.get();
        } catch (Exception unused) {
        }
        String Zd = com.bytedance.sdk.component.adexpress.EW.NP.NP.Zd(null);
        if (this.Zd) {
            String Zd2 = com.bytedance.sdk.component.adexpress.EW.NP.NP.Zd("v3");
            if (Zd != null && Zd.equals(Zd2)) {
                return;
            }
            Zd = Zd2;
        }
        if (TextUtils.isEmpty(Zd)) {
            return;
        }
        try {
            com.bytedance.sdk.component.seu.Zd zd = new com.bytedance.sdk.component.seu.Zd(new MutableContextWrapper(PS.EW()));
            this.NP = zd;
            if (zd.getWebView() == null) {
                return;
            }
            this.NP.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.EW.NP.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }
            });
            EW(this.NP);
            Uri build = Uri.parse(Zd).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            DF df = new DF(this.NP.getContext());
            this.EW = df;
            df.NP(this.NP).EW(this).EW(this.NP);
            com.bytedance.sdk.component.adexpress.oA.oA.EW().EW(this.NP, this.EW);
            this.NP.a_(build.toString());
        } catch (Exception unused2) {
        }
    }

    private void EW(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null || zd.getWebView() == null) {
            return;
        }
        try {
            lc.EW(PS.EW()).EW(false).EW(zd.getWebView());
            zd.setVerticalScrollBarEnabled(false);
            zd.setHorizontalScrollBarEnabled(false);
            zd.EW(true);
            zd.AJB();
            zd.setUserAgentString(Mw.EW(zd.getWebView(), (int) BuildConfig.VERSION_CODE));
            zd.setMixedContentMode(0);
            zd.setJavaScriptEnabled(true);
            zd.setJavaScriptCanOpenWindowsAutomatically(true);
            zd.setDomStorageEnabled(true);
            zd.setDatabaseEnabled(true);
            zd.setAppCacheEnabled(true);
            zd.setAllowFileAccess(false);
            zd.setSupportZoom(true);
            zd.setBuiltInZoomControls(true);
            zd.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            zd.setUseWideViewPort(true);
        } catch (Exception e) {
            ypP.EW("WebViewPool", e.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.EW.EW
    public void EW() {
        if (this.Zd) {
            com.bytedance.sdk.component.adexpress.oA.oA.EW().NP(this.NP);
        } else {
            com.bytedance.sdk.component.adexpress.oA.oA.EW().lc(this.NP);
        }
        AtomicInteger atomicInteger = this.lc;
        if (atomicInteger != null) {
            atomicInteger.get();
            this.lc.decrementAndGet();
            if (this.lc.get() > 0) {
                NP();
            }
        }
    }
}
