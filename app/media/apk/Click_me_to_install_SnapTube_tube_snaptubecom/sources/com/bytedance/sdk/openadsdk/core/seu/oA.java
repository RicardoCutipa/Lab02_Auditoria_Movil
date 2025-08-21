package com.bytedance.sdk.openadsdk.core.seu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.openadsdk.core.seu.lc;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA extends com.bytedance.sdk.component.seu.Zd implements lc.InterfaceC0165lc {
    private List<String> AJB;
    protected boolean EW;
    protected boolean NP;
    private NP YB;
    AtomicBoolean Zd;
    private lc bTk;
    private String dZO;
    private long dms;
    AtomicBoolean lc;
    private rHn oA;
    private com.bytedance.sdk.openadsdk.core.model.UtC oIF;
    private int seu;
    private int ypP;

    /* loaded from: classes.dex */
    public static class EW extends Zd.EW {
        public static final Set<String> EW = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.seu.oA.EW.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };
        lc.InterfaceC0165lc NP;

        public EW(lc.InterfaceC0165lc interfaceC0165lc) {
            this.NP = interfaceC0165lc;
        }

        private void EW(String str) {
            int lastIndexOf;
            lc.InterfaceC0165lc interfaceC0165lc;
            if (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf(".")) > 0) {
                if (!EW.contains(str.substring(lastIndexOf).toLowerCase()) || (interfaceC0165lc = this.NP) == null) {
                    return;
                }
                interfaceC0165lc.NP(str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            lc.InterfaceC0165lc interfaceC0165lc = this.NP;
            if (interfaceC0165lc != null) {
                interfaceC0165lc.EW();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest != null && webResourceResponse != null && webResourceRequest.getUrl() != null) {
                if (webResourceRequest.isForMainFrame()) {
                    EW(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
                }
                EW(webResourceRequest.getUrl().toString());
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.NP.EW(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return;
            }
            EW(webResourceRequest.getUrl().toString());
        }

        private void EW(String str, int i, String str2) {
            lc.InterfaceC0165lc interfaceC0165lc = this.NP;
            if (interfaceC0165lc != null) {
                interfaceC0165lc.EW(106, i);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface NP {
        View EW();

        void EW(int i, int i2);

        void EW(View view, int i);

        View NP();

        void e_();
    }

    public oA(Context context) {
        super(context);
        this.EW = false;
        this.NP = false;
        this.lc = new AtomicBoolean(false);
        this.Zd = new AtomicBoolean(false);
        this.seu = 0;
    }

    private void PS() {
        if (this.AJB == null) {
            com.bytedance.sdk.openadsdk.Zd.lc.NP(this.oIF, this.dZO, "dsp_html_success_url", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(new com.bytedance.sdk.component.dZO.dZO("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.seu.oA.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (oA.this.AJB != null && oA.this.Zd.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            for (String str : oA.this.AJB) {
                                jSONArray.put(str);
                            }
                            jSONObject.put("url", jSONArray);
                            com.bytedance.sdk.openadsdk.Zd.lc.NP(oA.this.oIF, oA.this.dZO, "dsp_html_error_url", jSONObject);
                            oA.this.AJB = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    public void Jjt() {
        NP np = this.YB;
        if (np != null) {
            np.e_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.dms);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.oIF, this.dZO, "render_html_success", jSONObject);
    }

    public void Mw() {
        String str;
        this.lc.set(false);
        String tKy = this.oIF.tKy();
        if (TextUtils.isEmpty(tKy)) {
            return;
        }
        String EW2 = com.bytedance.sdk.openadsdk.core.dms.oA.EW(tKy);
        if (TextUtils.isEmpty(EW2)) {
            str = tKy;
        } else {
            str = EW2;
        }
        this.seu = 0;
        EW(null, str, "text/html", "UTF-8", null);
        this.dms = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.component.seu.Zd, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.EW) {
            this.bTk.EW(getWebView());
        }
    }

    @Override // com.bytedance.sdk.component.seu.Zd, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.bTk.EW();
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.ypP / 100.0f);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.oIF, this.dZO, "load_rate", jSONObject);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.NP = z;
        this.bTk.EW(z);
    }

    @Override // com.bytedance.sdk.component.seu.Zd
    public void ypP() {
        this.bTk.NP();
        super.ypP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.lc.InterfaceC0165lc
    public void NP(String str) {
        if (this.AJB == null) {
            this.AJB = new ArrayList();
        }
        this.AJB.add(str);
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, NP np, String str) {
        this.YB = np;
        this.oIF = utC;
        this.dZO = str;
        this.bTk = new lc();
        this.oA = new rHn(getContext());
        setWebViewClient(new EW(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.seu.oA.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                oA.this.ypP = i;
                super.onProgressChanged(webView, i);
                if (i >= 100) {
                    oA.this.EW();
                }
            }
        });
        com.bytedance.sdk.component.utils.oIF.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.oA.2
            @Override // java.lang.Runnable
            @SuppressLint({"ClickableViewAccessibility"})
            public void run() {
                WebView webView = oA.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.seu.oA.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            oA.this.oA.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }
        });
    }

    /* loaded from: classes.dex */
    public static class lc {
        protected int EW = 0;
        private com.bytedance.sdk.openadsdk.core.dms.bTk NP = com.bytedance.sdk.openadsdk.core.dms.bTk.EW();

        public void EW(WebView webView) {
            if (webView != null && this.EW == 0) {
                if (this.NP == null) {
                    this.NP = com.bytedance.sdk.openadsdk.core.dms.bTk.EW();
                }
                this.NP.EW(webView);
                this.NP.NP();
                this.EW = 1;
            }
        }

        public void NP() {
            EW();
        }

        public void EW(boolean z) {
            com.bytedance.sdk.openadsdk.core.dms.bTk btk;
            if (this.EW == 1 && z && (btk = this.NP) != null) {
                btk.lc();
                this.EW = 3;
            }
        }

        public void EW(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
            com.bytedance.sdk.openadsdk.core.dms.bTk btk = this.NP;
            if (btk != null) {
                btk.EW(view, friendlyObstructionPurpose);
            }
        }

        public void EW() {
            com.bytedance.sdk.openadsdk.core.dms.bTk btk;
            int i = this.EW;
            if (i != 0 && i != 4 && (btk = this.NP) != null) {
                btk.Zd();
            }
            this.EW = 4;
            this.NP = null;
        }
    }

    public void EW(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.bTk.EW(view, friendlyObstructionPurpose);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.seu.lc.InterfaceC0165lc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.seu.oA.EW(java.lang.String):void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.lc.InterfaceC0165lc
    public void EW(int i, int i2) {
        NP np = this.YB;
        if (np != null) {
            np.EW(i, i2);
        }
        this.seu = i2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i2);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.dms);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.oIF, this.dZO, "render_html_fail", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.lc.InterfaceC0165lc
    public void EW() {
        if (this.lc.compareAndSet(false, true)) {
            this.EW = true;
            this.bTk.EW(getWebView());
            this.bTk.EW(this.NP);
            Jjt();
            PS();
        }
    }
}
