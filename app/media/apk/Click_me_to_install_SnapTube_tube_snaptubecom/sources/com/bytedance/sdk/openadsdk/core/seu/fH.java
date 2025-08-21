package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fH extends com.bytedance.sdk.component.adexpress.oA.EW {
    private JSONObject AJB;
    private DF Jjt;
    private com.bytedance.sdk.component.adexpress.NP.oIF Mw;
    private UtC.EW PS;
    private volatile int UtC;
    private final Map<String, com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk> Wd;
    private com.bytedance.sdk.openadsdk.Zd.Zd.oA YB;
    com.bytedance.sdk.openadsdk.utils.EW bTk;
    private String dZO;
    private com.bytedance.sdk.openadsdk.Zd.YB dms;
    private AJB du;
    private final com.bytedance.sdk.component.dZO.dZO fg;
    private Context oIF;
    private final Runnable phC;
    private com.bytedance.sdk.openadsdk.core.model.UtC seu;
    private String ypP;

    public fH(Context context, com.bytedance.sdk.component.adexpress.NP.dms dmsVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        super(context, dmsVar, themeStatusBroadcastReceiver);
        this.Wd = Collections.synchronizedMap(new HashMap());
        this.UtC = 0;
        this.fg = new com.bytedance.sdk.component.dZO.dZO("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.seu.fH.1
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.oA.EW) fH.this).oA.get()) {
                    return;
                }
                if ((fH.this.seu instanceof com.bytedance.sdk.openadsdk.core.model.du) && ((com.bytedance.sdk.openadsdk.core.model.du) fH.this.seu).FD()) {
                    fH.this.NP(true);
                }
                fH fHVar = fH.this;
                fHVar.AJB = fHVar.YB().lc();
                fH fHVar2 = fH.this;
                fHVar2.EW(fHVar2.AJB);
                if (fH.this.UtC == 0) {
                    fH.this.PS();
                }
                com.bytedance.sdk.openadsdk.core.Wd.lc().post(fH.this.phC);
            }
        };
        this.phC = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.fH.2
            @Override // java.lang.Runnable
            public void run() {
                if (!((com.bytedance.sdk.component.adexpress.oA.EW) fH.this).oA.get() && fH.this.Mw != null) {
                    fH.this.ypP();
                    fH fHVar = fH.this;
                    fH.super.EW(fHVar.Mw);
                }
            }
        };
        if (this.lc == null) {
            return;
        }
        this.oIF = context;
        this.dZO = dmsVar.Zd();
        this.seu = utC;
        this.YB = oAVar;
        themeStatusBroadcastReceiver.EW(this);
        PS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void PS() {
        if (this.lc.getWebView() != null && MP.oA()) {
            UtC();
            return;
        }
        this.UtC = 1;
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.fH.3
            @Override // java.lang.Runnable
            public void run() {
                fH.this.UtC();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void UtC() {
        com.bytedance.sdk.component.seu.Zd zd = this.lc;
        if (zd == null || zd.getWebView() == null || this.UtC == 2) {
            return;
        }
        this.ypP = EW(this.seu);
        this.lc.setDisplayZoomControls(false);
        EW(com.bytedance.sdk.openadsdk.utils.DF.EW(this.ypP));
        dms();
        DF df = new DF(this.oIF);
        this.Jjt = df;
        df.Zd(true);
        Wd();
        this.UtC = 2;
    }

    public AJB Jjt() {
        return this.du;
    }

    public DF Mw() {
        return this.Jjt;
    }

    public void Wd() {
        com.bytedance.sdk.component.seu.Zd zd = this.lc;
        if (zd != null && zd.getWebView() != null) {
            this.lc.setBackgroundColor(0);
            this.lc.setBackgroundResource(17170445);
            EW(this.lc);
            if (EW() != null) {
                this.dms = new com.bytedance.sdk.openadsdk.Zd.YB(this.seu, EW().getWebView()).EW(false);
            }
            this.dms.EW(this.YB);
            AJB ajb = new AJB(this.oIF, this.Jjt, this.seu, this.dms, YB());
            this.du = ajb;
            this.lc.setWebViewClient(ajb);
            this.lc.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.Jjt, this.dms));
            com.bytedance.sdk.component.adexpress.oA.oA.EW().EW(this.lc, this.Jjt);
        }
    }

    public void dms() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.seu;
        if (utC != null && utC.Uo() != null) {
            this.PS = this.seu.Uo();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.EW
    public void onThemeChanged(int i) {
        if (this.Jjt == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (JSONException unused) {
        }
        this.Jjt.EW("themeChange", jSONObject);
    }

    public void ypP() {
        DF df;
        com.bytedance.sdk.component.seu.Zd zd = this.lc;
        if (zd != null && zd.getWebView() != null && (df = this.Jjt) != null) {
            df.NP(this.lc).EW(this.seu).lc(this.seu.QK()).Zd(this.seu.yh()).NP(WDI.EW(this.dZO)).oA(this.seu.NG()).EW(this).EW(this.AJB).EW(this.lc).EW(this.YB);
        }
    }

    public static boolean NP(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public void AJB() {
        super.AJB();
        com.bytedance.sdk.openadsdk.utils.EW ew = this.bTk;
        if (ew != null) {
            ew.NP(this);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public void Zd() {
        if (this.oA.get()) {
            return;
        }
        super.Zd();
        DF df = this.Jjt;
        if (df != null) {
            df.NP();
            this.Jjt.YB();
            this.Jjt = null;
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.dms;
        if (yb != null) {
            yb.lc(false);
        }
        com.bytedance.sdk.openadsdk.core.Wd.lc().removeCallbacks(this.phC);
        this.Wd.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public void bTk() {
        if (EW() == null) {
            return;
        }
        try {
            EW().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public void dZO() {
        super.dZO();
        if (this.Jjt == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.Jjt.EW("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW, com.bytedance.sdk.component.adexpress.NP.Zd
    public int lc() {
        return this.seu.rkJ();
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public void oIF() {
        DF df = this.Jjt;
        if (df == null) {
            return;
        }
        df.EW("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public void seu() {
        super.seu();
        com.bytedance.sdk.openadsdk.utils.EW oA = com.bytedance.sdk.openadsdk.core.Jjt.EW().oA();
        this.bTk = oA;
        oA.EW(this);
    }

    private void lc(boolean z) {
        if (this.Jjt != null && this.lc != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adVisible", z);
                this.Jjt.EW("expressAdShow", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    public static String EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        return com.bytedance.sdk.component.adexpress.EW.NP.NP.Zd((utC == null || !utC.vWG()) ? null : "v3");
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW, com.bytedance.sdk.component.adexpress.NP.Zd
    public void EW(com.bytedance.sdk.component.adexpress.NP.oIF oif) {
        this.Mw = oif;
        MP.NP(this.fg);
    }

    private void EW(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.EW.lc.EW(this.oIF).EW(false).EW(zd.getWebView());
            zd.setVerticalScrollBarEnabled(false);
            zd.setHorizontalScrollBarEnabled(false);
            zd.EW(com.bytedance.sdk.openadsdk.fg.EW.EW("clear_web_cache", true));
            zd.AJB();
            zd.setUserAgentString(com.bytedance.sdk.openadsdk.utils.Mw.EW(zd.getWebView(), (int) BuildConfig.VERSION_CODE));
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
            zd.setCacheMode(-1);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.WebViewRender", e.toString());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public com.bytedance.sdk.component.seu.Zd EW() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW
    public void EW(int i) {
        if (i == this.Zd) {
            return;
        }
        this.Zd = i;
        lc(i == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.EW, com.bytedance.sdk.component.adexpress.NP.YB
    public void EW(com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        super.EW(wd);
        if (this.NP) {
            com.bytedance.sdk.component.utils.oIF.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.fH.4
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.oA.EW) fH.this).lc.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        }
    }
}
