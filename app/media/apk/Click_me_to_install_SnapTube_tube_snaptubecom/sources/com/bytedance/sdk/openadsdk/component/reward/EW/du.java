package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.openadsdk.core.WDI;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class du implements com.bytedance.sdk.openadsdk.ypP.oIF {
    private int AJB;
    private final Activity EW;
    private final com.bytedance.sdk.openadsdk.core.model.UtC NP;
    private ImageView Zd;
    private com.bytedance.sdk.openadsdk.core.NP.oIF bTk;
    private volatile boolean dZO;
    private com.bytedance.sdk.component.seu.Zd lc;
    private boolean oA;
    private final AtomicBoolean oIF = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW seu;

    public du(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.seu = ew;
        this.NP = ew.NP;
        this.EW = ew.uZU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd() {
        EW(Integer.MAX_VALUE, (String) null);
    }

    private void oA() {
        this.lc.f_();
        EW(this.lc);
        this.lc.setDisplayZoomControls(false);
        this.lc.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.du.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (i == 100) {
                    du.this.Zd();
                }
            }
        });
        this.lc.setWebViewClient(new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.du.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                du.this.Zd();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                String str;
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (!webResourceRequest.isForMainFrame()) {
                    return;
                }
                int statusCode = webResourceResponse.getStatusCode();
                if (webResourceRequest.getUrl() != null) {
                    str = webResourceRequest.getUrl().toString();
                } else {
                    str = null;
                }
                du.this.EW(statusCode, str);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (du.this.EW(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    public boolean lc() {
        if (!this.oA) {
            return false;
        }
        ImageView imageView = this.Zd;
        if (imageView != null) {
            imageView.performClick();
            return true;
        }
        com.bytedance.sdk.component.seu.Zd zd = this.lc;
        if (zd == null) {
            return false;
        }
        this.bTk.onClick(zd);
        return true;
    }

    public void NP() {
        DeviceUtils.AudioInfoReceiver.NP(this);
        com.bytedance.sdk.component.seu.Zd zd = this.lc;
        if (zd != null) {
            WDI.EW(zd.getWebView());
        }
    }

    public void EW() {
        DeviceUtils.AudioInfoReceiver.EW(this);
        this.AJB = DeviceUtils.oIF();
        if (this.NP.Pfm() != null) {
            this.bTk = new com.bytedance.sdk.openadsdk.core.NP.oIF("VAST_END_CARD", this.NP.Pfm()) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.du.1
            };
            com.bytedance.sdk.openadsdk.core.dms.lc lc = this.NP.Pfm().lc();
            if (lc != null) {
                String oA = lc.oA();
                if (!TextUtils.isEmpty(oA)) {
                    this.oA = true;
                    this.Zd = (ImageView) this.seu.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.dZO);
                    EW(lc.NP(), lc.lc());
                    com.bytedance.sdk.openadsdk.seu.Zd.EW(oA).EW(lc.NP()).NP(lc.lc()).oA(jio.Zd(com.bytedance.sdk.openadsdk.core.PS.EW())).Zd(jio.lc(com.bytedance.sdk.openadsdk.core.PS.EW())).lc(2).EW(new com.bytedance.sdk.openadsdk.seu.NP(this.NP, oA, new EW(this.Zd, oA, this, this.oIF)));
                    return;
                }
                com.bytedance.sdk.component.seu.Zd zd = (com.bytedance.sdk.component.seu.Zd) this.seu.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.seu);
                this.lc = zd;
                if (zd == null) {
                    return;
                }
                oA();
                String Zd = lc.Zd();
                if (Zd != null) {
                    this.oA = true;
                    if (Zd.startsWith("http")) {
                        this.lc.a_(Zd);
                        return;
                    }
                    String EW2 = com.bytedance.sdk.openadsdk.core.dms.oA.EW(Zd);
                    String str = TextUtils.isEmpty(EW2) ? Zd : EW2;
                    this.lc.setDefaultTextEncodingName("UTF -8");
                    this.lc.EW(null, str, "text/html", "UTF-8", null);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class EW implements com.bytedance.sdk.component.oA.Mw<Bitmap> {
        private final WeakReference<ImageView> EW;
        private final String NP;
        private final AtomicBoolean Zd;
        private final WeakReference<du> lc;

        public EW(ImageView imageView, String str, du duVar, AtomicBoolean atomicBoolean) {
            this.EW = new WeakReference<>(imageView);
            this.NP = str;
            this.lc = new WeakReference<>(duVar);
            this.Zd = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
            du duVar;
            ImageView imageView = this.EW.get();
            if (imageView == null || (duVar = this.lc.get()) == null || yb == null) {
                return;
            }
            Bitmap NP = yb.NP();
            if (NP == null) {
                duVar.EW(-1, this.NP);
                return;
            }
            imageView.setImageBitmap(NP);
            this.Zd.set(true);
            duVar.Zd();
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(int i, String str, @Nullable Throwable th) {
            du duVar;
            ImageView imageView = this.EW.get();
            if (imageView == null || (duVar = this.lc.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            duVar.EW(-2, this.NP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final int i, final String str) {
        String str2;
        if (this.dZO) {
            return;
        }
        this.dZO = true;
        if (this.NP.Pfm() != null) {
            str2 = this.NP.Pfm().YB();
        } else {
            str2 = "";
        }
        final String str3 = str2;
        if (i == Integer.MAX_VALUE) {
            com.bytedance.sdk.openadsdk.Zd.lc.NP(this.NP, str3, "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(new com.bytedance.sdk.component.dZO.dZO("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.du.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i);
                        jSONObject.put("error_code", i);
                        String str4 = str;
                        if (str4 != null) {
                            jSONObject.put("url", str4);
                        }
                        com.bytedance.sdk.openadsdk.Zd.lc.NP(du.this.NP, str3, "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void EW(com.bytedance.sdk.component.seu.Zd zd) {
        zd.setVerticalScrollBarEnabled(false);
        zd.setHorizontalScrollBarEnabled(false);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(String str) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC;
        if (str == null || (utC = this.NP) == null || utC.Pfm() == null || this.bTk == null) {
            return false;
        }
        this.NP.Pfm().oIF(str);
        this.bTk.onClick(this.lc);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void EW(int i, int i2) {
        float f;
        float f2;
        if (i == 0 || i2 == 0 || this.Zd == null) {
            return;
        }
        int lc = jio.lc((Context) this.EW);
        int Zd = jio.Zd((Context) this.EW);
        if (i / i2 <= lc / Zd) {
            lc = (int) Math.ceil(f2 * f);
        } else {
            Zd = (int) Math.ceil(f2 / f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Zd.getLayoutParams();
        layoutParams.width = lc;
        layoutParams.height = Zd;
        layoutParams.gravity = 17;
        this.Zd.setLayoutParams(layoutParams);
        this.Zd.setOnClickListener(this.bTk);
        this.Zd.setOnTouchListener(this.bTk);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean EW(PS ps) {
        com.bytedance.sdk.openadsdk.core.dms.lc lc;
        if (this.oA) {
            if (this.Zd != null && this.oIF.get()) {
                this.Zd.setVisibility(0);
            } else {
                com.bytedance.sdk.component.seu.Zd zd = this.lc;
                if (zd != null) {
                    zd.setVisibility(0);
                    if (this.lc.getWebView() != null) {
                        this.lc.getWebView().setOnTouchListener(this.bTk);
                    }
                }
            }
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.NP;
            if (utC == null || utC.Pfm() == null || (lc = this.NP.Pfm().lc()) == null) {
                return true;
            }
            lc.NP(ps != null ? ps.oIF() : -1L);
            return true;
        }
        return false;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.oA oAVar) {
        com.bytedance.sdk.openadsdk.core.NP.oIF oif = this.bTk;
        if (oif != null) {
            oif.EW(oAVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ypP.oIF
    public void EW(int i) {
        int i2 = this.AJB;
        if (i2 == 0 && i > 0) {
            this.NP.Pfm().EW().seu(this.seu.rHn.oIF());
        } else if (i2 > 0 && i == 0) {
            this.NP.Pfm().EW().dZO(this.seu.rHn.oIF());
        }
        this.AJB = i;
    }
}
