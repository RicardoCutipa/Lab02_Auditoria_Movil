package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.Zd.AJB;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Zd.lc;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.NP.NP;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.widget.EW.bTk;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import o.e05;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class UtC implements com.bytedance.sdk.openadsdk.ypP.oIF {
    private boolean AVU;
    DF EW;
    private int Jjt;
    private long MsH;
    private int Mw;
    DF NP;
    private com.bytedance.sdk.openadsdk.common.Zd OfG;
    private com.bytedance.sdk.component.seu.Zd PS;
    private float PVN;
    private boolean Ps;
    private boolean QK;
    private com.bytedance.sdk.component.seu.Zd UtC;
    private boolean WDI;
    private final boolean Wd;
    private int XDO;
    private float XiW;
    @NonNull
    private final com.bytedance.sdk.openadsdk.core.model.UtC YB;
    private long Yx;
    protected String Zd;
    private String Zw;
    protected com.bytedance.sdk.openadsdk.Zd.Zd.oA dZO;
    private int dms;
    private bTk.EW eUA;
    private ILoader eZ;
    private View fH;
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW jio;
    private boolean kso;
    com.bytedance.sdk.openadsdk.Zd.YB oA;
    private boolean ob;
    private boolean phC;
    private boolean pi;
    private boolean qcH;
    private boolean rHn;
    private View rkJ;
    private String sq;
    private boolean uZU;
    private com.bytedance.sdk.openadsdk.core.widget.EW.oA vWG;
    private com.bytedance.sdk.openadsdk.common.dms xW;
    private final String ypP;
    protected boolean lc = true;
    private boolean du = false;
    private final AtomicBoolean fg = new AtomicBoolean(true);
    int bTk = 0;
    String oIF = "";
    boolean seu = false;
    private SparseArray<lc.EW> KW = new SparseArray<>();
    private boolean nY = true;
    private float DF = -1.0f;
    private float MP = -1.0f;
    private boolean Uo = false;
    private long ktR = -1;
    private volatile int oKp = 0;
    private int vx = -1;
    private volatile int FEW = 0;
    private volatile int Jd = 0;
    private long ltG = 0;
    public boolean AJB = false;
    private int gJT = -1;

    /* loaded from: classes.dex */
    public static class NP implements com.bytedance.sdk.openadsdk.ypP.EW {
        private final View EW;

        public NP(View view) {
            this.EW = view;
        }

        @Override // com.bytedance.sdk.openadsdk.ypP.EW
        public int EW() {
            int i;
            View view = this.EW;
            if (view != null) {
                i = view.getMeasuredHeight();
            } else {
                i = -1;
            }
            if (i <= 0) {
                return jio.Zd(com.bytedance.sdk.openadsdk.core.PS.EW());
            }
            return i;
        }

        @Override // com.bytedance.sdk.openadsdk.ypP.EW
        public int NP() {
            int i;
            View view = this.EW;
            if (view != null) {
                i = view.getMeasuredWidth();
            } else {
                i = -1;
            }
            if (i <= 0) {
                return jio.lc(com.bytedance.sdk.openadsdk.core.PS.EW());
            }
            return i;
        }
    }

    /* loaded from: classes.dex */
    public interface Zd {
        void EW(WebView webView, int i);

        void EW(WebView webView, String str);

        void EW(WebView webView, String str, Bitmap bitmap);
    }

    /* loaded from: classes.dex */
    public static class lc implements com.bytedance.sdk.openadsdk.ypP.seu {
        private final com.bytedance.sdk.component.seu.Zd EW;

        @Override // com.bytedance.sdk.openadsdk.ypP.seu
        public void EW() {
            com.bytedance.sdk.component.seu.Zd zd = this.EW;
            if (zd == null) {
                return;
            }
            zd.YB();
        }

        @Override // com.bytedance.sdk.openadsdk.ypP.seu
        public void NP() {
            com.bytedance.sdk.component.seu.Zd zd = this.EW;
            if (zd == null) {
                return;
            }
            zd.Wd();
        }

        private lc(com.bytedance.sdk.component.seu.Zd zd) {
            this.EW = zd;
        }
    }

    public UtC(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.jio = ew;
        this.YB = ew.NP;
        this.ypP = ew.oA;
        this.Wd = ew.Zd;
    }

    public static /* synthetic */ int Mw(UtC utC) {
        int i = utC.Jd;
        utC.Jd = i + 1;
        return i;
    }

    public static /* synthetic */ int PS(UtC utC) {
        int i = utC.oKp;
        utC.oKp = i + 1;
        return i;
    }

    public static /* synthetic */ int Wd(UtC utC) {
        int i = utC.FEW;
        utC.FEW = i + 1;
        return i;
    }

    private void Yx() {
        this.NP.EW("showPlayableEndCardOverlay", (JSONObject) null);
        this.jio.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, 1000L);
        this.jio.pi.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.5
            @Override // java.lang.Runnable
            public void run() {
                UtC.this.ktR();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.YB yb = this.jio.XS;
        if (yb != null) {
            yb.EW(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ktR() {
        this.uZU = true;
        this.QK = false;
        this.jio.pi.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
        this.jio.pi.removeMessages(700);
        this.jio.pi.removeMessages(900);
        this.jio.WDI.Zd(false);
        this.jio.du.set(true);
        this.jio.gJT.Jjt();
        this.YB.bG();
        if (!this.YB.bG() && WDI.dZO(rHn.EW(this.YB))) {
            View AJB = this.jio.Uo.AJB();
            View.OnClickListener onClickListener = (View.OnClickListener) AJB.getTag(AJB.getId());
            if (onClickListener != null) {
                EW ew = new EW(this.jio, AJB, onClickListener);
                AJB.setOnClickListener(ew);
                AJB.setOnTouchListener(ew);
            }
        }
    }

    private com.bytedance.sdk.openadsdk.Zd.Zd.oA oKp() {
        int i;
        String str;
        if (rHn.oIF(this.YB)) {
            i = 3;
        } else {
            i = 2;
        }
        if (this.Wd) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        return new com.bytedance.sdk.openadsdk.Zd.PS(i, str, this.YB);
    }

    public boolean Uo() {
        if (this.phC && this.fg.get()) {
            return true;
        }
        return false;
    }

    public void WDI() {
        jio.EW((View) this.PS, 0);
        jio.EW((View) this.UtC, 8);
    }

    public void jio() {
        jio.EW((View) this.UtC, 8);
    }

    public boolean kso() {
        return this.uZU;
    }

    public boolean pi() {
        return this.AJB;
    }

    public void qcH() {
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.oA;
        if (yb != null) {
            yb.oA();
        }
    }

    public boolean uZU() {
        com.bytedance.sdk.component.seu.Zd zd = this.PS;
        if (zd != null && zd.getWebView() != null) {
            return false;
        }
        return true;
    }

    public boolean vWG() {
        return this.QK;
    }

    public boolean xW() {
        DF df = this.EW;
        if (df == null) {
            return false;
        }
        return df.dZO();
    }

    public com.bytedance.sdk.component.seu.Zd AJB() {
        return this.PS;
    }

    public void DF() {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.dZO;
        if (oAVar != null) {
            oAVar.lc();
            this.dZO.Zd();
        }
    }

    public void Jjt() {
        e05 kso;
        if (rHn.oA(this.YB)) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.YB;
            if (utC != null && (kso = utC.kso()) != null) {
                this.Zd = kso.N();
            }
        } else {
            this.Zd = rHn.dms(this.YB);
        }
        String EW2 = EW(this.Zd, this.YB, this.dms, this.Mw, this.Jjt);
        this.Zd = EW2;
        if (TextUtils.isEmpty(EW2)) {
            return;
        }
        this.qcH = this.Zd.contains("use_second_endcard=1");
    }

    public void KW() {
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.oA;
        if (yb != null) {
            yb.EW(System.currentTimeMillis());
        }
    }

    public void MP() {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.dZO;
        if (oAVar != null) {
            oAVar.AJB();
        }
    }

    public void MsH() {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.dZO;
        if (oAVar != null) {
            oAVar.oIF();
        }
    }

    public void Mw() {
        com.bytedance.sdk.component.seu.Zd zd = this.PS;
        if (zd != null) {
            com.bytedance.sdk.openadsdk.core.WDI.EW(zd.getWebView());
        }
        com.bytedance.sdk.component.seu.Zd zd2 = this.UtC;
        if (zd2 != null) {
            com.bytedance.sdk.openadsdk.core.WDI.EW(zd2.getWebView());
        }
        long j = this.Yx;
        boolean z = false;
        if (j > 0) {
            if (this.ktR > 0) {
                this.Yx = j + (SystemClock.elapsedRealtime() - this.ktR);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.YB) ? 7 : 0);
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(this.jio.NP, this.ypP, "second_endcard_duration", jSONObject, this.Yx);
        }
        this.PS = null;
        if (this.dZO != null && !com.bytedance.sdk.openadsdk.core.model.Mw.lc(this.YB) && !com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.YB) && !com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.YB)) {
            this.dZO.EW(true);
            this.dZO.ypP();
        }
        DF df = this.EW;
        if (df != null) {
            df.YB();
        }
        DF df2 = this.NP;
        if (df2 != null) {
            df2.YB();
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.oA;
        if (yb != null) {
            yb.lc((this.YB.WDI() || rHn.oIF(this.YB)) ? true : true);
        }
        DeviceUtils.AudioInfoReceiver.NP(this);
    }

    public boolean PS() {
        String str = this.Zd;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public void PVN() {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.dZO;
        if (oAVar != null) {
            oAVar.dZO();
        }
    }

    public void Ps() {
        com.bytedance.sdk.component.seu.Zd zd = this.PS;
        if (zd != null) {
            zd.seu();
        }
        com.bytedance.sdk.component.seu.Zd zd2 = this.UtC;
        if (zd2 != null) {
            zd2.seu();
        }
        if (this.ktR == 0) {
            this.ktR = SystemClock.elapsedRealtime();
        }
        DF df = this.EW;
        if (df != null) {
            df.AJB();
            com.bytedance.sdk.component.seu.Zd zd3 = this.PS;
            if (zd3 != null) {
                if (zd3.getVisibility() == 0) {
                    this.EW.NP(true);
                    NP(this.EW, true);
                    EW(this.EW, false, true);
                    if (rHn.AJB(this.YB) && !this.uZU && this.jio.NP.bG()) {
                        seu();
                    }
                } else {
                    this.EW.NP(false);
                    NP(this.EW, false);
                    EW(this.EW, true, false);
                }
            }
        }
        if (this.NP != null && rHn.dZO(this.YB)) {
            this.NP.AJB();
            com.bytedance.sdk.component.seu.Zd zd4 = this.UtC;
            if (zd4 != null) {
                if (zd4.getVisibility() == 0) {
                    this.NP.NP(true);
                    NP(this.NP, true);
                    EW(this.NP, false, true);
                    if (!this.uZU && this.jio.NP.bG()) {
                        Yx();
                    }
                } else {
                    this.NP.NP(false);
                    NP(this.NP, false);
                    EW(this.NP, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.oA;
        if (yb != null) {
            yb.oIF();
        }
    }

    public boolean UtC() {
        return this.fg.get();
    }

    public com.bytedance.sdk.openadsdk.Zd.YB Wd() {
        return this.oA;
    }

    public boolean XiW() {
        return com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.YB) ? this.qcH && !this.kso && this.jio.xW.ypP() : this.qcH && !this.kso && this.fg.get() && this.phC;
    }

    public com.bytedance.sdk.component.seu.Zd YB() {
        return this.UtC;
    }

    public DF dms() {
        return this.NP;
    }

    public boolean du() {
        return this.phC;
    }

    public String fH() {
        return this.oIF;
    }

    public void fg() {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.dZO;
        if (oAVar != null) {
            oAVar.seu();
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.oA;
        if (yb != null) {
            yb.dZO();
        }
    }

    public boolean nY() {
        return this.seu;
    }

    public void phC() {
        com.bytedance.sdk.component.seu.Zd zd = this.PS;
        if (zd != null) {
            zd.YB();
        }
        com.bytedance.sdk.component.seu.Zd zd2 = this.UtC;
        if (zd2 != null) {
            zd2.YB();
        }
        if (this.ktR > 0) {
            this.Yx += SystemClock.elapsedRealtime() - this.ktR;
            this.ktR = 0L;
        }
        DF df = this.EW;
        if (df != null) {
            df.NP(false);
            NP(this.EW, false);
            EW(this.EW, true, false);
        }
        if (this.NP == null || !rHn.dZO(this.YB)) {
            return;
        }
        this.NP.NP(false);
        NP(this.NP, false);
        EW(this.NP, true, false);
    }

    public int rHn() {
        return this.bTk;
    }

    public String rkJ() {
        return this.Zd;
    }

    public void seu() {
        this.EW.EW("showPlayableEndCardOverlay", (JSONObject) null);
        this.jio.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, 1000L);
        this.jio.pi.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.6
            @Override // java.lang.Runnable
            public void run() {
                UtC.this.ktR();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.YB yb = this.jio.XS;
        if (yb != null) {
            yb.EW(0L);
        }
    }

    public DF ypP() {
        return this.EW;
    }

    public void bTk() {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.UtC.EW(this.jio.kso, this.YB))) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.YB;
            if (utC != null && !utC.uKl() && this.eZ == null && PS()) {
                this.Zw = this.YB.Dz();
                this.eZ = com.bytedance.sdk.openadsdk.oIF.NP.EW().NP();
                int EW2 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.eZ, this.Zw);
                this.XDO = EW2;
                this.vx = EW2 > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.Zw)) {
                    com.bytedance.sdk.openadsdk.Zd.YB yb = this.oA;
                    if (yb != null) {
                        yb.EW(this.vx);
                    }
                    lc.EW.EW(this.ltG, this.YB, "landingpage_endcard", this.eZ, this.Zw);
                }
            }
            if ((TextUtils.isEmpty(this.Zd) || !this.Zd.contains("play.google.com/store")) && !com.bytedance.sdk.openadsdk.core.model.Mw.oA(this.YB) && !com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.YB)) {
                if (this.lc) {
                    if (this.PS != null && !TextUtils.isEmpty(this.Zd) && com.bytedance.sdk.openadsdk.core.model.UtC.NP(this.YB)) {
                        if (this.AVU) {
                            return;
                        }
                        String str = this.Zd + "&is_pre_render=1";
                        com.bytedance.sdk.openadsdk.Zd.YB yb2 = this.oA;
                        if (yb2 != null) {
                            yb2.Zd();
                        }
                        if (rHn.oIF(this.YB)) {
                            com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().NP(this.YB);
                        }
                        com.bytedance.sdk.openadsdk.utils.UtC.EW(this.PS, str);
                        this.jio.rkJ.EW(str);
                        this.AVU = true;
                        return;
                    } else if (com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.YB)) {
                        this.jio.xW.lc();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            this.seu = true;
        }
    }

    public void dZO() {
        if (this.PS == null) {
            return;
        }
        this.fg.set(this.Ps);
        if (this.UtC.getVisibility() == 0 && this.Ps) {
            Yx();
            return;
        }
        this.jio.WDI.lc(false);
        this.jio.rkJ.oIF(dZO.lc);
        EW(this.EW, true, false);
        NP(this.EW, false);
        EW(this.EW, false);
        this.PS.ypP();
        if (this.Ps) {
            this.UtC.setVisibility(0);
            EW(this.NP, this.jio.oKp, true);
            NP(this.NP, true);
            EW(this.NP, true);
            this.jio.pi.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.jio;
            if (!ew.jio.lc(ew.gJT)) {
                this.jio.gJT.fH();
            }
        } else {
            if (this.jio.rkJ.EW()) {
                this.jio.rkJ.EW(5);
            }
            this.jio.jio.Zd();
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.jio;
            ew2.XS.EW(ew2.dZO);
        }
        this.QK = true;
    }

    public void oA() {
        if (rHn.oA(this.YB)) {
            return;
        }
        bTk();
    }

    public void oIF() {
        e05 kso = this.YB.kso();
        if (kso == null) {
            return;
        }
        String N = kso.N();
        this.sq = N;
        if (TextUtils.isEmpty(N)) {
            return;
        }
        this.sq = EW(this.sq, this.YB, this.dms, this.Mw, this.Jjt);
        this.UtC.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.EW.oA(com.bytedance.sdk.openadsdk.core.PS.EW(), this.NP, this.YB.QK(), this.oA, this.YB.WDI() || rHn.oIF(this.YB)) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = UtC.this.dZO;
                if (oAVar != null) {
                    oAVar.bTk();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = UtC.this.dZO;
                if (oAVar != null) {
                    oAVar.oA();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                if (UtC.this.EW(str2)) {
                    return;
                }
                UtC.this.Ps = false;
                UtC utC = UtC.this;
                utC.bTk = i;
                utC.oIF = str;
                if (utC.dZO != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", i);
                            jSONObject.put("msg", str);
                        }
                        UtC.this.dZO.EW(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    UtC.this.Ps = false;
                    if (webResourceResponse != null) {
                        UtC.this.bTk = webResourceResponse.getStatusCode();
                        UtC.this.oIF = "onReceivedHttpError";
                    }
                }
                if (UtC.this.dZO != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceResponse != null) {
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        }
                        UtC.this.dZO.EW(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (webResourceRequest != null) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                int errorCode;
                CharSequence description;
                int errorCode2;
                CharSequence description2;
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !UtC.this.EW(webResourceRequest.getUrl().toString())) {
                    UtC.this.Ps = false;
                    if (UtC.this.dZO != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (Build.VERSION.SDK_INT >= 23 && webResourceError != null) {
                                errorCode = webResourceError.getErrorCode();
                                jSONObject.put("code", errorCode);
                                description = webResourceError.getDescription();
                                jSONObject.put("msg", description);
                            }
                            UtC.this.dZO.EW(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceError != null) {
                        UtC utC = UtC.this;
                        errorCode2 = webResourceError.getErrorCode();
                        utC.bTk = errorCode2;
                        UtC utC2 = UtC.this;
                        description2 = webResourceError.getDescription();
                        utC2.oIF = String.valueOf(description2);
                    }
                    if (webResourceRequest == null) {
                        return;
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }
        });
        this.UtC.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.NP, this.oA) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (UtC.this.jio.oIF && UtC.this.jio.sq != null) {
                    UtC.this.jio.sq.EW(webView, i, UtC.this.eUA);
                }
            }
        });
        com.bytedance.sdk.openadsdk.utils.UtC.EW(this.UtC, this.sq);
        this.Ps = true;
    }

    public void NP() {
        com.bytedance.sdk.openadsdk.common.dms dmsVar;
        this.fH = this.jio.uZU.findViewById(16908290);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.jio;
        boolean z = ew.oIF;
        this.WDI = z;
        if (z && (dmsVar = this.xW) != null) {
            this.PS = dmsVar.Zd();
        } else {
            com.bytedance.sdk.component.seu.Zd zd = (com.bytedance.sdk.component.seu.Zd) ew.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Wd);
            this.PS = zd;
            if (zd != null && com.bytedance.sdk.openadsdk.core.model.UtC.NP(this.YB)) {
                this.PS.f_();
            } else {
                jio.EW((View) this.PS, 8);
            }
        }
        com.bytedance.sdk.component.seu.Zd zd2 = (com.bytedance.sdk.component.seu.Zd) this.jio.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Mw);
        this.UtC = zd2;
        if (zd2 != null && rHn.oIF(this.YB) && rHn.dZO(this.YB)) {
            this.UtC.f_();
            this.UtC.setDisplayZoomControls(false);
        } else {
            jio.EW((View) this.UtC, 8);
        }
        com.bytedance.sdk.component.seu.Zd zd3 = this.PS;
        if (zd3 != null) {
            zd3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (UtC.this.PS != null && UtC.this.PS.getViewTreeObserver() != null) {
                        UtC.this.PS.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        int measuredWidth = UtC.this.PS.getMeasuredWidth();
                        int measuredHeight = UtC.this.PS.getMeasuredHeight();
                        if (UtC.this.PS.getVisibility() == 0) {
                            UtC.this.EW(measuredWidth, measuredHeight);
                        }
                    }
                }
            });
        }
        com.bytedance.sdk.component.seu.Zd zd4 = this.UtC;
        if (zd4 != null) {
            zd4.setLandingPage(true);
            this.UtC.setTag(rHn.oIF(this.YB) ? this.ypP : "landingpage_endcard");
            this.UtC.setWebViewClient(new Zd.EW());
            this.UtC.setMaterialMeta(this.YB.yf());
        }
    }

    public boolean Zd() {
        return this.kso;
    }

    public boolean lc() {
        return this.pi;
    }

    public void Zd(boolean z) {
        if (this.EW == null || this.jio.uZU.isFinishing()) {
            return;
        }
        this.jio.rkJ.oA(z);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.EW.EW("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void lc(boolean z) {
        NP(this.EW, z);
    }

    public void oA(boolean z) {
        this.kso = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("endcard_overlay_render_type", com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.YB) ? 7 : 0);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.YB, this.ypP, "use_second_endcard", jSONObject);
        this.ktR = SystemClock.elapsedRealtime();
        try {
            if (!com.bytedance.sdk.openadsdk.core.model.UtC.lc(this.YB)) {
                this.EW.EW("click_endcard_close", (JSONObject) null);
            } else if (z) {
                this.jio.xW.dZO();
                com.bytedance.sdk.openadsdk.Zd.lc.NP(this.YB, this.ypP, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.jio;
        ew.XS.EW(ew.dZO);
    }

    /* loaded from: classes.dex */
    public static class EW extends com.bytedance.sdk.openadsdk.core.NP.EW implements NP.EW {
        private final com.bytedance.sdk.openadsdk.component.reward.EW.EW EW;
        private final View NP;
        private final View.OnClickListener lc;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public EW(com.bytedance.sdk.openadsdk.component.reward.EW.EW r5, android.view.View r6, android.view.View.OnClickListener r7) {
            /*
                r4 = this;
                android.app.Activity r0 = r5.uZU
                com.bytedance.sdk.openadsdk.core.model.UtC r1 = r5.NP
                java.lang.String r2 = r5.oA
                boolean r3 = r5.Zd
                if (r3 == 0) goto Lc
                r3 = 7
                goto Ld
            Lc:
                r3 = 5
            Ld:
                r4.<init>(r0, r1, r2, r3)
                r4.EW = r5
                r4.NP = r6
                r4.lc = r7
                java.util.HashMap r6 = new java.util.HashMap
                r6.<init>()
                java.lang.Boolean r7 = java.lang.Boolean.TRUE
                java.lang.String r0 = "close_auto_click"
                r6.put(r0, r7)
                r7 = 2
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                java.lang.String r0 = "click_scence"
                r6.put(r0, r7)
                r4.EW(r6)
                com.bytedance.sdk.openadsdk.component.reward.EW.Zd r5 = r5.fH
                com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk r5 = r5.lc()
                r4.EW(r5)
                r4.EW(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.EW.<init>(com.bytedance.sdk.openadsdk.component.reward.EW.EW, android.view.View, android.view.View$OnClickListener):void");
        }

        @Override // com.bytedance.sdk.openadsdk.core.NP.EW, com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
        public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
            if (((com.bytedance.sdk.openadsdk.core.NP.NP) this).bTk.bG()) {
                this.lc.onClick(view);
                this.NP.setOnTouchListener(null);
                this.NP.setOnClickListener(this.lc);
                return;
            }
            super.EW(view, f, f2, f3, f4, sparseArray, z);
            this.EW.qcH.c_();
        }

        @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
        public void EW(View view, int i) {
            this.NP.setOnTouchListener(null);
            this.NP.setOnClickListener(this.lc);
        }
    }

    public void EW() {
        if (this.rHn) {
            return;
        }
        this.rHn = true;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.jio;
        this.dms = ew.eZ;
        this.Jjt = ew.Jd;
        this.Mw = ew.ltG;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        NP();
        this.ltG = SystemClock.elapsedRealtime() - elapsedRealtime;
    }

    public void EW(String str, final com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np) {
        EW(str, new Zd() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.12
            @Override // com.bytedance.sdk.openadsdk.component.reward.EW.UtC.Zd
            public void EW(WebView webView, String str2) {
                if (UtC.this.jio.uZU.isFinishing()) {
                    return;
                }
                UtC.this.jio.rkJ.NP(UtC.this.UtC());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.EW.UtC.Zd
            public void EW(WebView webView, String str2, Bitmap bitmap) {
                if (UtC.this.Uo || !rHn.UtC(UtC.this.jio.NP)) {
                    return;
                }
                UtC.this.Uo = true;
                UtC.this.jio.rkJ.EW(UtC.this.jio.bTk, UtC.this.jio.NP, UtC.this.jio.NP.oO());
                if (!rHn.dZO(UtC.this.YB)) {
                    UtC.this.jio.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, UtC.this.jio.rkJ.seu() * 1000);
                }
                UtC.this.jio.rkJ.AJB();
                UtC.this.jio.qcH.YB();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.EW.UtC.Zd
            public void EW(WebView webView, int i) {
                try {
                    if (!rHn.UtC(UtC.this.jio.NP) || !UtC.this.jio.NP.Bp() || UtC.this.jio.uZU.isFinishing()) {
                        if (!UtC.this.jio.oIF || UtC.this.jio.sq == null) {
                            return;
                        }
                        UtC.this.jio.sq.EW(webView, i, UtC.this.eUA);
                        return;
                    }
                    UtC.this.jio.rkJ.lc(i);
                } catch (Exception unused) {
                }
            }
        });
        if (rHn.UtC(this.jio.NP)) {
            EW(this.UtC);
            this.jio.rkJ.EW(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.13
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                    UtC.this.jio.fH.NP();
                    com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np2 = np;
                    if (np2 != null) {
                        np2.Zd();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.jio;
        ew.rkJ.lc(ew.OfG);
        EW(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.14
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                UtC.this.jio.fH.NP();
                com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np2 = np;
                if (np2 != null) {
                    np2.Zd();
                }
            }
        });
    }

    public void EW(com.bytedance.sdk.openadsdk.ypP.oA oAVar, String str, final com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np) {
        if (this.PS == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (rHn.oIF(this.YB)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 2);
        }
        this.dZO = oKp();
        DF df = new DF(this.jio.uZU);
        this.EW = df;
        df.EW(this.jio.qcH);
        String NG = this.YB.NG();
        this.EW.NP(this.PS).EW(this.YB).lc(this.YB.QK()).Zd(this.YB.yh()).NP(this.YB.oO() ? 7 : 5).EW(new NP(this.PS)).oA(NG).EW(this.PS).NP(PS() ? "landingpage_endcard" : str).EW(hashMap).EW(this.dZO).EW(new com.bytedance.sdk.openadsdk.core.widget.bTk() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.16
            @Override // com.bytedance.sdk.openadsdk.core.widget.bTk
            public void EW() {
                if (UtC.this.vWG != null) {
                    UtC.this.vWG.NP();
                }
                com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np2 = np;
                if (np2 != null) {
                    np2.Zd();
                }
            }
        }).EW(new DF.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.15
            @Override // com.bytedance.sdk.openadsdk.core.DF.EW
            public void EW() {
                UtC.this.ktR();
            }
        });
        HashMap hashMap2 = new HashMap();
        if (rHn.dZO(this.YB)) {
            hashMap2.put("click_scence", 2);
        }
        DF df2 = new DF(this.jio.uZU);
        this.NP = df2;
        df2.EW(this.jio.qcH);
        DF oA = this.NP.NP(this.UtC).EW(this.YB).lc(this.YB.QK()).Zd(this.YB.yh()).NP(this.YB.oO() ? 7 : 5).EW(new NP(this.UtC)).EW(this.UtC).oA(NG);
        if (PS()) {
            str = "landingpage_endcard";
        }
        oA.NP(str).EW(hashMap2).EW(this.dZO).EW(new com.bytedance.sdk.openadsdk.core.widget.bTk() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.18
            @Override // com.bytedance.sdk.openadsdk.core.widget.bTk
            public void EW() {
                if (UtC.this.vWG != null) {
                    UtC.this.vWG.NP();
                }
            }
        }).EW(new DF.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.17
            @Override // com.bytedance.sdk.openadsdk.core.DF.EW
            public void EW() {
                UtC.this.ktR();
            }
        });
        this.EW.EW(new lc(this.PS));
        this.NP.EW(new lc(this.UtC));
        this.EW.EW(this.jio.Uo.AJB()).EW(this.jio.OfG).EW(oAVar).EW(this.jio.rkJ.YB()).EW(new com.bytedance.sdk.openadsdk.ypP.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.19
            @Override // com.bytedance.sdk.openadsdk.ypP.NP
            public void EW(boolean z, int i, String str2) {
                if (z) {
                    UtC utC = UtC.this;
                    utC.AJB = true;
                    if (utC.ob) {
                        UtC.this.ob = false;
                        UtC utC2 = UtC.this;
                        utC2.EW(utC2.jio.oKp, true);
                    }
                }
                if (!com.bytedance.sdk.openadsdk.core.model.UtC.Zd(UtC.this.jio.NP) || rHn.oIF(UtC.this.jio.NP)) {
                    return;
                }
                UtC.this.EW(z, i, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.ypP.NP
            public void EW() {
                UtC.this.pi = true;
                UtC.this.jio.Uo.AJB().performClick();
            }
        });
        this.EW.oA(this.qcH);
        this.NP.EW(this.jio.Uo.AJB()).EW(new com.bytedance.sdk.openadsdk.ypP.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.2
            @Override // com.bytedance.sdk.openadsdk.ypP.NP
            public void EW(boolean z, int i, String str2) {
            }

            @Override // com.bytedance.sdk.openadsdk.ypP.NP
            public void EW() {
                UtC.this.pi = true;
                UtC.this.jio.Uo.AJB().performClick();
            }
        });
    }

    public void NP(int i) {
        jio.EW((View) this.PS, i);
        com.bytedance.sdk.component.seu.Zd zd = this.PS;
        if (zd != null) {
            jio.EW((View) zd.getWebView(), i);
        }
        if (this.PS != null && (this.YB.WDI() || rHn.oIF(this.YB))) {
            this.PS.setLandingPage(true);
            this.PS.setTag(rHn.oIF(this.YB) ? this.ypP : "landingpage_endcard");
            this.PS.setMaterialMeta(this.YB.yf());
        }
        if (i == 0 && rHn.dZO(this.YB)) {
            oIF();
        }
    }

    public void bTk(boolean z) {
        this.QK = z;
    }

    public void NP(boolean z) {
        EW(this.EW, z);
    }

    public void NP(DF df, boolean z) {
        try {
            this.jio.rkJ.Zd(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            df.EW("viewableChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void EW(int i, int i2) {
        if (this.EW == null || this.jio.uZU.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.EW.EW("resize", jSONObject);
        } catch (Exception e) {
            Log.e("TTAD.RFWVM", "", e);
        }
    }

    public void EW(boolean z) {
        this.lc = z;
    }

    private static String EW(String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, int i2, int i3) {
        String str2;
        String str3;
        float sZ = utC.sZ();
        if (!TextUtils.isEmpty(str)) {
            if (i == 1) {
                if (str.contains("?")) {
                    str3 = str + "&";
                } else {
                    str3 = str + "?";
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains("?")) {
                str2 = str + "&";
            } else {
                str2 = str + "?";
            }
            str = str2 + "height=" + i2 + "&width=" + i3 + "&aspect_ratio=" + sZ;
        }
        return !rHn.oIF(utC) ? com.bytedance.sdk.openadsdk.utils.Zd.EW(str) : str;
    }

    public void EW(com.bytedance.sdk.openadsdk.common.dms dmsVar) {
        this.xW = dmsVar;
    }

    public void EW(float f) {
        jio.EW(this.PS, f);
    }

    public void EW(DF df, boolean z) {
        if (this.EW == null || this.jio.uZU.isFinishing()) {
            return;
        }
        df.NP(z);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void EW(String str, final Zd zd) {
        com.bytedance.sdk.component.seu.Zd zd2;
        com.bytedance.sdk.component.seu.Zd zd3 = this.PS;
        if (zd3 != null && zd3.getWebView() != null) {
            com.bytedance.sdk.openadsdk.Zd.YB EW2 = new com.bytedance.sdk.openadsdk.Zd.YB(this.YB, this.PS.getWebView(), new com.bytedance.sdk.openadsdk.Zd.AJB() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.7
                @Override // com.bytedance.sdk.openadsdk.Zd.AJB
                public void EW(int i) {
                    if (!TextUtils.isEmpty(UtC.this.Zw)) {
                        lc.EW.EW(UtC.this.XDO, UtC.this.oKp, UtC.this.Jd, UtC.this.FEW - UtC.this.Jd, UtC.this.YB, "landingpage_endcard", i);
                    }
                }
            }, this.vx).EW(true);
            this.oA = EW2;
            this.eUA = EW2.EW;
            EW2.EW(PS() ? "landingpage_endcard" : str);
            this.oA.NP(this.ypP);
            this.oA.NP(true);
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                this.PS.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.8
                    @Override // android.view.View.OnScrollChangeListener
                    public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                        com.bytedance.sdk.openadsdk.Zd.YB yb = UtC.this.oA;
                        if (yb != null) {
                            yb.NP(i3);
                        }
                    }
                });
            }
            dZO dzo = this.jio.rkJ;
            if (dzo != null) {
                this.oA.EW(dzo.Zd());
            }
            com.bytedance.sdk.openadsdk.common.Zd EW3 = WDI.EW(this.YB, this.PS, this.jio.uZU, this.ypP);
            this.OfG = EW3;
            if (EW3 != null) {
                if (PS()) {
                    str = "landingpage_endcard";
                }
                EW3.EW(str);
            }
            if (PS()) {
                WDI.EW(this.YB, this.PS);
            }
            com.bytedance.sdk.openadsdk.core.widget.EW.oA oAVar = new com.bytedance.sdk.openadsdk.core.widget.EW.oA(com.bytedance.sdk.openadsdk.core.PS.EW(), this.EW, this.YB.QK(), this.OfG, this.oA, this.YB.WDI() || rHn.oIF(this.YB)) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.9
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    super.onPageFinished(webView, str2);
                    UtC.this.AVU = false;
                    UtC.this.phC = true;
                    if (UtC.this.jio.MP.XiW()) {
                        View AJB = UtC.this.jio.Uo.AJB();
                        if (AJB instanceof com.bytedance.sdk.openadsdk.core.oA.Zd) {
                            ((com.bytedance.sdk.openadsdk.core.oA.Zd) AJB).setImageResource(com.bytedance.sdk.component.utils.du.Zd(UtC.this.jio.kso, "tt_skip_btn"));
                        }
                    }
                    DeviceUtils.AudioInfoReceiver.EW(UtC.this);
                    UtC.this.gJT = DeviceUtils.oIF();
                    com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar2 = UtC.this.dZO;
                    if (oAVar2 != null) {
                        oAVar2.bTk();
                    }
                    UtC.this.jio.rkJ.NP(str2);
                    Zd zd4 = zd;
                    if (zd4 != null) {
                        zd4.EW(webView, str2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    super.onPageStarted(webView, str2, bitmap);
                    com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar2 = UtC.this.dZO;
                    if (oAVar2 != null) {
                        oAVar2.oA();
                    }
                    Zd zd4 = zd;
                    if (zd4 != null) {
                        zd4.EW(webView, str2, bitmap);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                    super.onReceivedError(webView, i2, str2, str3);
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 < 23 && !UtC.this.EW(str3)) {
                        UtC.this.fg.set(false);
                        UtC utC = UtC.this;
                        utC.bTk = i2;
                        utC.oIF = str2;
                        utC.AVU = false;
                        UtC.this.jio.rkJ.EW(i2, str2, str3);
                        if (UtC.this.dZO != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (i3 >= 23) {
                                    jSONObject.put("code", i2);
                                    jSONObject.put("msg", str2);
                                }
                                UtC.this.dZO.EW(jSONObject);
                            } catch (JSONException unused) {
                            }
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                @TargetApi(21)
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    UtC.this.jio.rkJ.EW(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    if (webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest.isForMainFrame()) {
                        UtC.this.fg.set(false);
                        UtC.this.AVU = false;
                        UtC.this.bTk = webResourceResponse.getStatusCode();
                        UtC.this.oIF = "onReceivedHttpError";
                    }
                    if (UtC.this.dZO != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                            UtC.this.dZO.EW(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                    if (!rHn.oIF(UtC.this.YB)) {
                        try {
                            if (TextUtils.isEmpty(UtC.this.Zw)) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            UtC.Wd(UtC.this);
                            WebResourceResponseModel EW4 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(UtC.this.eZ, UtC.this.Zw, str2);
                            if (EW4 != null && EW4.getWebResourceResponse() != null) {
                                UtC.Mw(UtC.this);
                                return EW4.getWebResourceResponse();
                            }
                            if (EW4 != null && EW4.getMsg() == 2) {
                                UtC.PS(UtC.this);
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    WebResourceResponse EW5 = com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(UtC.this.YB.kso().z(), rHn.dms(UtC.this.YB), str2);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (UtC.this.dZO != null) {
                        AJB.EW EW6 = com.bytedance.sdk.component.adexpress.Zd.AJB.EW(str2);
                        int i2 = EW5 != null ? 1 : 2;
                        if (EW6 == AJB.EW.HTML) {
                            UtC.this.dZO.EW(str2, currentTimeMillis, currentTimeMillis2, i2);
                        } else if (EW6 == AJB.EW.JS) {
                            UtC.this.dZO.NP(str2, currentTimeMillis, currentTimeMillis2, i2);
                        }
                    }
                    return EW5 != null ? EW5 : super.shouldInterceptRequest(webView, str2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                @TargetApi(23)
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    int errorCode;
                    CharSequence description;
                    int errorCode2;
                    CharSequence description2;
                    int errorCode3;
                    CharSequence description3;
                    CharSequence description4;
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 < 23) {
                        return;
                    }
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        StringBuilder sb = new StringBuilder("onReceivedError WebResourceError : description=");
                        description4 = webResourceError.getDescription();
                        sb.append((Object) description4);
                        sb.append("  url =");
                        sb.append(webResourceRequest.getUrl().toString());
                        Log.i("TTAD.RFWVM", sb.toString());
                    }
                    if (webResourceRequest == null || webResourceRequest.getUrl() == null || !UtC.this.EW(webResourceRequest.getUrl().toString())) {
                        if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                            dZO dzo2 = UtC.this.jio.rkJ;
                            errorCode3 = webResourceError.getErrorCode();
                            description3 = webResourceError.getDescription();
                            dzo2.EW(errorCode3, String.valueOf(description3), String.valueOf(webResourceRequest.getUrl()));
                        }
                        if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                            UtC.this.fg.set(false);
                            UtC.this.AVU = false;
                        }
                        if (UtC.this.dZO != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (i2 >= 23 && webResourceError != null) {
                                    errorCode = webResourceError.getErrorCode();
                                    jSONObject.put("code", errorCode);
                                    description = webResourceError.getDescription();
                                    jSONObject.put("msg", description);
                                }
                                UtC.this.dZO.EW(jSONObject);
                            } catch (JSONException unused) {
                            }
                        }
                        if (webResourceError != null) {
                            UtC utC = UtC.this;
                            errorCode2 = webResourceError.getErrorCode();
                            utC.bTk = errorCode2;
                            UtC utC2 = UtC.this;
                            description2 = webResourceError.getDescription();
                            utC2.oIF = String.valueOf(description2);
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                @TargetApi(21)
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }
            };
            this.vWG = oAVar;
            this.PS.setWebViewClient(oAVar);
            this.vWG.EW(this.YB);
            this.vWG.EW(this.Wd ? "rewarded_video" : "fullscreen_interstitial_ad");
            if (this.YB.WDI() && (zd2 = this.PS) != null && zd2.getWebView() != null) {
                this.PS.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.10
                    private final int NP = com.bytedance.sdk.openadsdk.core.PS.NP();

                    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:9:0x001f, B:50:0x0160, B:52:0x0189, B:54:0x018f, B:56:0x019d, B:58:0x01a5, B:60:0x01b1, B:62:0x01b9, B:63:0x01f9, B:68:0x020b, B:70:0x0217, B:72:0x0226, B:74:0x024a, B:76:0x0252, B:77:0x0288, B:79:0x0290, B:80:0x02c8, B:84:0x02f9, B:88:0x030d, B:90:0x031d, B:91:0x0326, B:93:0x032e, B:96:0x033c, B:99:0x0346, B:101:0x035d, B:100:0x0352, B:73:0x0238, B:17:0x003a, B:19:0x0054, B:25:0x0070, B:27:0x00b5, B:29:0x00bf, B:33:0x00cc, B:35:0x00d4, B:37:0x00e0, B:38:0x00e9, B:40:0x00f6, B:24:0x006b, B:43:0x0103, B:44:0x012d, B:46:0x013b, B:48:0x0145, B:49:0x0153), top: B:110:0x001f }] */
                    @Override // android.view.View.OnTouchListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public boolean onTouch(android.view.View r20, android.view.MotionEvent r21) {
                        /*
                            Method dump skipped, instructions count: 879
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.AnonymousClass10.onTouch(android.view.View, android.view.MotionEvent):boolean");
                    }
                });
            }
            com.bytedance.sdk.component.seu.Zd zd4 = this.PS;
            if (zd4 != null) {
                zd4.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.EW, this.oA, this.OfG) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.UtC.11
                    @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i2) {
                        super.onProgressChanged(webView, i2);
                        Zd zd5 = zd;
                        if (zd5 != null) {
                            zd5.EW(webView, i2);
                        }
                    }
                });
            }
            EW(this.PS);
            if (i >= 24) {
                this.PS.setLayerType(1, null);
            }
            this.PS.setBackgroundColor(-1);
            this.PS.setDisplayZoomControls(false);
        }
        oA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.YB.WDI() && str.endsWith(".mp4");
    }

    public void EW(DownloadListener downloadListener) {
        com.bytedance.sdk.component.seu.Zd zd = this.PS;
        if (zd == null || downloadListener == null) {
            return;
        }
        zd.setDownloadListener(downloadListener);
    }

    public void EW(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.EW.lc.EW(this.jio.uZU).EW(false).NP(false).EW(zd.getWebView());
        zd.setUserAgentString(com.bytedance.sdk.openadsdk.utils.Mw.EW(zd.getWebView(), (int) BuildConfig.VERSION_CODE));
        zd.setMixedContentMode(0);
    }

    public void EW(boolean z, boolean z2) {
        EW(this.EW, z, z2);
    }

    public void EW(DF df, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, z2);
            com.bytedance.sdk.openadsdk.activity.bTk btk = this.jio.chG;
            if (btk != null) {
                jSONObject.put("multi_ads_show", btk.fH().oIF());
            }
            df.EW("endcard_control_event", jSONObject);
            if (z2) {
                if (this.phC) {
                    return;
                }
                this.ob = true;
                return;
            }
            this.ob = false;
        } catch (Exception unused) {
        }
    }

    public void EW(boolean z, int i, String str) {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.dZO;
        if (oAVar == null) {
            return;
        }
        if (z) {
            oAVar.NP();
        } else {
            oAVar.EW(i, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ypP.oIF
    public void EW(int i) {
        int i2 = this.gJT;
        if (i2 <= 0 && i > 0) {
            Zd(false);
        } else if (i2 > 0 && i == 0) {
            Zd(true);
        }
        this.gJT = i;
    }
}
