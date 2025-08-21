package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.Zd.AJB;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Zd.lc;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.PVN;
import com.bytedance.sdk.openadsdk.core.WDI;
import com.bytedance.sdk.openadsdk.core.XiW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.widget.AJB;
import com.bytedance.sdk.openadsdk.core.widget.Jjt;
import com.bytedance.sdk.openadsdk.core.widget.Wd;
import com.bytedance.sdk.openadsdk.core.widget.YB;
import com.bytedance.sdk.openadsdk.du.dZO;
import com.bytedance.sdk.openadsdk.du.oIF;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Mw;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.bytedance.sdk.openadsdk.ypP.oIF;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTPlayableLandingPageActivity extends TTBaseActivity implements rkJ.EW, com.bytedance.sdk.openadsdk.core.NP.Zd, oIF {
    private static final oIF.EW Yx = new oIF.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
        @Override // com.bytedance.sdk.openadsdk.du.oIF.EW
        public void EW(String str, String str2, Throwable th) {
            ypP.EW(str, str2, th);
        }
    };
    private RelativeLayout AJB;
    PVN EW;
    private com.bytedance.sdk.openadsdk.core.oA.bTk Jjt;
    private boolean KW;
    private String MP;
    private boolean MsH;
    private YB Mw;
    TTAdDislikeToast NP;
    private AJB PS;
    private int Ps;
    private int Uo;
    private String UtC;
    private int Wd;
    private boolean XDO;
    private UtC XiW;
    private Jjt YB;
    private Context dms;
    private String du;
    private String fH;
    private DF fg;
    private com.bytedance.sdk.openadsdk.Zd.YB ktR;
    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk nY;
    private com.bytedance.sdk.component.seu.Zd oA;
    private DF phC;
    private com.bytedance.sdk.openadsdk.Zd.Zd.oA pi;
    private ILoader qcH;
    private String rHn;
    private dZO uZU;
    private int vWG;
    private com.bytedance.sdk.openadsdk.du.EW.EW vx;
    private Wd ypP;
    private boolean bTk = true;
    private boolean dZO = false;
    private boolean seu = true;
    final AtomicBoolean lc = new AtomicBoolean(false);
    private final String rkJ = "embeded_ad";
    private final rkJ PVN = new rkJ(Looper.getMainLooper(), this);
    private final AtomicBoolean DF = new AtomicBoolean(false);
    private final AtomicInteger xW = new AtomicInteger(0);
    private final AtomicInteger WDI = new AtomicInteger(0);
    private final AtomicInteger jio = new AtomicInteger(0);
    private boolean kso = false;
    protected com.bytedance.sdk.openadsdk.ypP.Zd Zd = new com.bytedance.sdk.openadsdk.ypP.Zd() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.ypP.Zd
        public void EW() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && rHn.Wd(TTPlayableLandingPageActivity.this.XiW) && rHn.Mw(TTPlayableLandingPageActivity.this.XiW)) {
                TTPlayableLandingPageActivity.this.PVN.removeMessages(2);
                TTPlayableLandingPageActivity.this.PVN.sendMessage(TTPlayableLandingPageActivity.this.EW(1, 0));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ypP.Zd
        public void NP() {
            if (rHn.Wd(TTPlayableLandingPageActivity.this.XiW) && rHn.Jjt(TTPlayableLandingPageActivity.this.XiW)) {
                TTPlayableLandingPageActivity.this.PVN.sendMessageDelayed(TTPlayableLandingPageActivity.this.EW(0, 0), 1000L);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.ypP.Zd
        public void EW(int i) {
            if (!rHn.Wd(TTPlayableLandingPageActivity.this.XiW) || TTPlayableLandingPageActivity.this.Mw == null) {
                return;
            }
            TTPlayableLandingPageActivity.this.Mw.setProgress(i);
        }
    };
    private int oKp = 1;

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.pi;
        if (oAVar != null) {
            oAVar.dZO();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.du.EW.EW ew;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.Wd.oA()) {
            finish();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            PS.NP(this);
        } catch (Throwable unused) {
        }
        EW(bundle);
        UtC utC = this.XiW;
        if (utC == null) {
            return;
        }
        this.XDO = utC.DQ();
        int PS = rHn.PS(this.XiW);
        int i = 0;
        if (PS != 0) {
            if (PS != 1) {
                if (PS == 2) {
                    setRequestedOrientation(0);
                    this.oKp = 2;
                }
            } else {
                setRequestedOrientation(1);
            }
        } else {
            setRequestedOrientation(14);
        }
        this.dms = this;
        try {
            setContentView(Zd());
            seu();
            bTk();
            if (this.XDO) {
                Wd();
                this.vx.EW(false, (com.bytedance.sdk.openadsdk.ypP.oA) null);
            } else {
                EW();
                YB();
                if (!TextUtils.isEmpty(this.MP)) {
                    this.qcH = com.bytedance.sdk.openadsdk.oIF.NP.EW().NP();
                    int EW = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.qcH, this.MP);
                    this.Uo = EW;
                    if (EW > 0) {
                        i = 2;
                    }
                    this.vWG = i;
                }
                dZO();
                com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.pi;
                if (oAVar != null) {
                    oAVar.oIF();
                }
            }
            oIF();
            lc.EW.EW(SystemClock.elapsedRealtime() - elapsedRealtime, this.XiW, "embeded_ad", this.qcH, this.MP);
            if (this.XDO && (ew = this.vx) != null) {
                ew.EW();
            }
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.du.EW.EW ew = this.vx;
        if (ew != null) {
            ew.Zd();
        }
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.pi;
        if (oAVar != null) {
            oAVar.EW(true);
            this.pi.ypP();
        }
        this.PVN.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.MP)) {
            lc.EW.EW(this.WDI.get(), this.xW.get(), this.XiW);
        }
        com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.qcH);
        com.bytedance.sdk.component.seu.Zd zd = this.oA;
        if (zd != null) {
            WDI.EW(zd.getWebView());
            this.oA.ypP();
        }
        this.oA = null;
        DF df = this.fg;
        if (df != null) {
            df.YB();
        }
        DF df2 = this.phC;
        if (df2 != null) {
            df2.YB();
        }
        dZO dzo = this.uZU;
        if (dzo != null) {
            dzo.WDI();
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.ktR;
        if (yb != null) {
            yb.lc(true);
        }
        PVN pvn = this.EW;
        if (pvn != null) {
            pvn.NP();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        DF df = this.fg;
        if (df != null) {
            df.NP(false);
        }
        dZO dzo = this.uZU;
        if (dzo != null) {
            dzo.EW(true);
            this.uZU.lc(false);
        }
        DeviceUtils.AudioInfoReceiver.NP((com.bytedance.sdk.openadsdk.ypP.oIF) this);
        com.bytedance.sdk.openadsdk.du.EW.EW ew = this.vx;
        if (ew != null) {
            ew.lc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        boolean z;
        super.onResume();
        DF df = this.fg;
        if (df != null) {
            df.AJB();
            com.bytedance.sdk.component.seu.Zd zd = this.oA;
            if (zd != null) {
                DF df2 = this.fg;
                if (zd.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                df2.NP(z);
            }
        }
        DF df3 = this.phC;
        if (df3 != null) {
            df3.AJB();
        }
        dZO dzo = this.uZU;
        if (dzo != null) {
            dzo.lc(true);
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.ktR;
        if (yb != null) {
            yb.oIF();
        }
        DeviceUtils.AudioInfoReceiver.EW((com.bytedance.sdk.openadsdk.ypP.oIF) this);
        if (DeviceUtils.oIF() == 0) {
            this.kso = true;
        }
        lc(this.kso);
        com.bytedance.sdk.openadsdk.du.EW.EW ew = this.vx;
        if (ew != null) {
            ew.NP();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            UtC utC = this.XiW;
            if (utC != null) {
                str = utC.Xlf().toString();
            } else {
                str = null;
            }
            bundle.putString("material_meta", str);
            bundle.putInt("sdk_version", this.Wd);
            bundle.putString("adid", this.UtC);
            bundle.putString("log_extra", this.du);
            bundle.putInt("source", this.Ps);
            bundle.putBoolean("ad_pending_download", this.MsH);
            bundle.putString("url", this.rHn);
            bundle.putString("web_title", this.fH);
            bundle.putString("event_tag", "embeded_ad");
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.pi;
        if (oAVar != null) {
            oAVar.AJB();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.pi;
        if (oAVar != null) {
            oAVar.seu();
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.ktR;
        if (yb != null) {
            yb.dZO();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AJB() {
        if (this.DF.getAndSet(true)) {
            return;
        }
        if (rHn.rHn(this.XiW) && (!this.dZO || !this.bTk)) {
            if (this.PS == null || this.Mw == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.NP.EW ew = new com.bytedance.sdk.openadsdk.core.NP.EW(this, this.XiW, "embeded_ad", this.Ps);
            ew.EW(this.nY);
            this.PS.EW(this.XiW, "embeded_ad", ew);
            jio.EW((View) this.PS, 0);
            jio.EW((View) this.Mw, 8);
            jio.EW((View) this.ypP, 8);
            return;
        }
        com.bytedance.sdk.component.seu.Zd zd = this.oA;
        if (zd == null || this.Mw == null) {
            return;
        }
        jio.EW((View) zd, 0);
        jio.EW((View) this.Mw, 8);
    }

    private void Wd() {
        com.bytedance.sdk.openadsdk.core.NP.EW ew = new com.bytedance.sdk.openadsdk.core.NP.EW(this, this.XiW, "embeded_ad", this.Ps) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.NP.EW, com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                UtC utC = ((com.bytedance.sdk.openadsdk.core.NP.NP) this).bTk;
                if (utC != null && utC.du() == 1 && !z) {
                    return;
                }
                super.EW(view, f, f2, f3, f4, sparseArray, z);
                TTPlayableLandingPageActivity.this.MsH = true;
                TTPlayableLandingPageActivity.this.KW = true;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.rHn);
                } catch (JSONException e) {
                    ypP.EW("TTPWPActivity", "onClick JSON ERROR", e);
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(TTPlayableLandingPageActivity.this.XiW, ((com.bytedance.sdk.openadsdk.core.NP.NP) this).oIF, "click_playable_download_button_loading", jSONObject);
            }
        };
        ew.EW(this.nY);
        com.bytedance.sdk.openadsdk.du.EW.EW ew2 = this.vx;
        if (ew2 != null) {
            ew2.EW(ew);
        }
    }

    private void YB() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.XiW);
        this.pi = new com.bytedance.sdk.openadsdk.Zd.PS(3, "embeded_ad", this.XiW);
        this.fg = new DF(this);
        this.fg.NP(this.oA).EW(this.XiW).EW(arrayList).lc(this.UtC).Zd(this.du).NP("embeded_ad").NP(this.Ps).EW(this).EW(this.pi).EW(this.Zd).EW(this.oA).oA(this.XiW.NG());
        oA();
    }

    private void bTk() {
        if (this.XiW.ktR() == 4) {
            this.nY = com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(this.dms, this.XiW, "interaction");
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void dZO() {
        com.bytedance.sdk.component.seu.Zd zd = this.oA;
        if (zd == null) {
            return;
        }
        zd.setLandingPage(true);
        this.oA.setTag("landingpage");
        this.oA.setMaterialMeta(this.XiW.yf());
        com.bytedance.sdk.openadsdk.Zd.YB EW = new com.bytedance.sdk.openadsdk.Zd.YB(this.XiW, this.oA.getWebView(), new com.bytedance.sdk.openadsdk.Zd.AJB() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.12
            @Override // com.bytedance.sdk.openadsdk.Zd.AJB
            public void EW(int i) {
                lc.EW.EW(TTPlayableLandingPageActivity.this.Uo, TTPlayableLandingPageActivity.this.jio.get(), TTPlayableLandingPageActivity.this.WDI.get(), TTPlayableLandingPageActivity.this.xW.get() - TTPlayableLandingPageActivity.this.WDI.get(), TTPlayableLandingPageActivity.this.XiW, "embeded_ad", i);
            }
        }, this.vWG).EW(true);
        this.ktR = EW;
        EW.EW("embeded_ad");
        this.ktR.EW(this.pi);
        this.ktR.EW(this.uZU);
        this.oA.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.EW.oA(this.dms, this.fg, this.UtC, this.ktR, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.13
            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                TTPlayableLandingPageActivity.this.dZO = true;
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                if (TTPlayableLandingPageActivity.this.uZU != null) {
                    TTPlayableLandingPageActivity.this.uZU.seu(str);
                }
                try {
                    TTPlayableLandingPageActivity.this.Zd.NP();
                } catch (Throwable unused) {
                }
                try {
                    if (TTPlayableLandingPageActivity.this.Jjt != null) {
                        TTPlayableLandingPageActivity.this.Jjt.setVisibility(8);
                    }
                    if (TTPlayableLandingPageActivity.this.bTk) {
                        TTPlayableLandingPageActivity.this.AJB();
                        TTPlayableLandingPageActivity.this.EW("py_loading_success");
                        DF df = this.lc;
                        if (df != null) {
                            df.NP(true);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                int errorCode;
                CharSequence description;
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (Build.VERSION.SDK_INT < 23) {
                    return;
                }
                TTPlayableLandingPageActivity.this.bTk = false;
                if (TTPlayableLandingPageActivity.this.uZU == null || webResourceError == null || webResourceRequest == null) {
                    return;
                }
                dZO dzo = TTPlayableLandingPageActivity.this.uZU;
                errorCode = webResourceError.getErrorCode();
                description = webResourceError.getDescription();
                dzo.EW(errorCode, String.valueOf(description), String.valueOf(webResourceRequest.getUrl()));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            @RequiresApi(api = 21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (TTPlayableLandingPageActivity.this.rHn != null && webResourceRequest != null && webResourceRequest.getUrl() != null && TTPlayableLandingPageActivity.this.rHn.equals(webResourceRequest.getUrl().toString())) {
                    TTPlayableLandingPageActivity.this.bTk = false;
                }
                if (TTPlayableLandingPageActivity.this.uZU != null && webResourceRequest != null) {
                    try {
                        TTPlayableLandingPageActivity.this.uZU.EW(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    } catch (Throwable unused) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                int i;
                try {
                    if (TTPlayableLandingPageActivity.this.uZU != null) {
                        TTPlayableLandingPageActivity.this.uZU.AJB(str);
                    }
                    if (!TextUtils.isEmpty(TTPlayableLandingPageActivity.this.MP)) {
                        TTPlayableLandingPageActivity.this.xW.incrementAndGet();
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    WebResourceResponseModel EW2 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(TTPlayableLandingPageActivity.this.qcH, TTPlayableLandingPageActivity.this.MP, str);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (TTPlayableLandingPageActivity.this.pi != null) {
                        AJB.EW EW3 = com.bytedance.sdk.component.adexpress.Zd.AJB.EW(str);
                        if (EW2 != null && EW2.getWebResourceResponse() != null) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        if (EW3 == AJB.EW.HTML) {
                            TTPlayableLandingPageActivity.this.pi.EW(str, currentTimeMillis, currentTimeMillis2, i);
                        } else if (EW3 == AJB.EW.JS) {
                            TTPlayableLandingPageActivity.this.pi.NP(str, currentTimeMillis, currentTimeMillis2, i);
                        }
                    }
                    if (EW2 != null && EW2.getWebResourceResponse() != null) {
                        TTPlayableLandingPageActivity.this.WDI.incrementAndGet();
                        if (TTPlayableLandingPageActivity.this.uZU != null) {
                            TTPlayableLandingPageActivity.this.uZU.YB(str);
                        }
                        return EW2.getWebResourceResponse();
                    }
                    if (EW2 != null && EW2.getMsg() == 2) {
                        TTPlayableLandingPageActivity.this.jio.incrementAndGet();
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Exception unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                if (Build.VERSION.SDK_INT >= 23) {
                    return;
                }
                TTPlayableLandingPageActivity.this.bTk = false;
                if (TTPlayableLandingPageActivity.this.uZU != null) {
                    TTPlayableLandingPageActivity.this.uZU.EW(i, str, str2);
                }
            }
        });
        EW(this.oA);
        com.bytedance.sdk.openadsdk.utils.UtC.EW(this.oA, this.rHn);
        dZO dzo = this.uZU;
        if (dzo != null) {
            dzo.dZO(this.rHn);
        }
        this.oA.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.fg, this.ktR) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.14
            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                try {
                    TTPlayableLandingPageActivity.this.Zd.EW(i);
                } catch (Throwable unused) {
                }
                if (TTPlayableLandingPageActivity.this.Jjt != null) {
                    if (i == 100) {
                        TTPlayableLandingPageActivity.this.dZO = true;
                        TTPlayableLandingPageActivity.this.Jjt.setVisibility(8);
                        TTPlayableLandingPageActivity.this.AJB();
                        return;
                    }
                    TTPlayableLandingPageActivity.this.Jjt.setProgress(i);
                }
            }
        });
        this.oA.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.15
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTPlayableLandingPageActivity.this.ktR != null) {
                    TTPlayableLandingPageActivity.this.ktR.EW(motionEvent);
                    return false;
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dms() {
        TTAdDislikeToast tTAdDislikeToast = this.NP;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private void oIF() {
        int i = PS.Zd().PVN(String.valueOf(this.XiW.KO())).PS;
        if (i >= 0) {
            this.PVN.sendEmptyMessageDelayed(1, i * 1000);
        } else {
            jio.EW((View) this.AJB, 0);
        }
    }

    private void seu() {
        RelativeLayout relativeLayout = this.AJB;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.pi != null) {
                        TTPlayableLandingPageActivity.this.pi.dZO();
                    }
                    TTPlayableLandingPageActivity.this.PVN.sendMessage(TTPlayableLandingPageActivity.this.EW(4, 0));
                    TTPlayableLandingPageActivity.this.EW("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        Jjt jjt = this.YB;
        if (jjt != null) {
            jjt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.NP();
                }
            });
        }
        Wd wd = this.ypP;
        if (wd != null) {
            wd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.kso = !tTPlayableLandingPageActivity.kso;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity2 = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity2.lc(tTPlayableLandingPageActivity2.kso);
                    if (TTPlayableLandingPageActivity.this.uZU != null) {
                        TTPlayableLandingPageActivity.this.uZU.EW(TTPlayableLandingPageActivity.this.kso);
                    }
                }
            });
        }
        if (this.XDO) {
            return;
        }
        this.oA.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        jio.EW((View) this.oA, 4);
        this.Mw.NP(this.XiW, this.oKp);
    }

    private void ypP() {
        TTAdDislikeToast tTAdDislikeToast = this.NP;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    private View Zd() {
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(this);
        lcVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (this.XDO) {
            this.vx = new com.bytedance.sdk.openadsdk.du.EW.EW(this.dms, this.XiW, this.oKp, this.kso, lcVar, true);
        } else {
            this.oA = new com.bytedance.sdk.component.seu.Zd(this);
            this.oA.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.oA.setVisibility(4);
            this.Jjt = new com.bytedance.sdk.openadsdk.core.oA.bTk(this, null, 16973855);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, jio.lc(this, 3.0f));
            layoutParams.gravity = 49;
            this.Jjt.setLayoutParams(layoutParams);
            this.Jjt.setProgress(1);
            this.Jjt.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.dZO.EW(this, "tt_browser_progress_style"));
            this.Mw = new YB(this);
            this.Mw.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.Mw.setClickable(true);
            this.Mw.setFocusable(true);
            this.PS = new com.bytedance.sdk.openadsdk.core.widget.AJB(this);
            this.PS.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        this.ypP = new Wd(this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(jio.lc(this, 28.0f), jio.lc(this, 28.0f));
        layoutParams2.leftMargin = jio.lc(this, 12.0f);
        layoutParams2.topMargin = jio.lc(this, 20.0f);
        this.ypP.setLayoutParams(layoutParams2);
        this.ypP.setScaleType(ImageView.ScaleType.CENTER);
        this.ypP.setImageDrawable(com.bytedance.sdk.openadsdk.utils.dZO.EW(this, "tt_unmute_wrapper"));
        this.YB = new Jjt(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, jio.lc(this, 28.0f));
        layoutParams3.gravity = 8388661;
        layoutParams3.leftMargin = jio.lc(this, 16.0f);
        layoutParams3.rightMargin = jio.lc(this, 80.0f);
        layoutParams3.topMargin = jio.lc(this, 20.0f);
        this.YB.setLayoutParams(layoutParams3);
        this.YB.setGravity(17);
        this.YB.setText(du.EW(this, "tt_reward_feedback"));
        this.YB.setTextColor(-1);
        this.YB.setTextSize(14.0f);
        this.AJB = new com.bytedance.sdk.openadsdk.core.oA.oIF(this);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(jio.lc(this, 28.0f), jio.lc(this, 28.0f));
        layoutParams4.gravity = 8388661;
        layoutParams4.topMargin = jio.lc(this, 20.0f);
        layoutParams4.rightMargin = jio.lc(this, 24.0f);
        this.AJB.setLayoutParams(layoutParams4);
        this.AJB.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(this, "tt_mute_btn_bg"));
        this.AJB.setGravity(17);
        this.AJB.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(this);
        zd.setLayoutParams(new RelativeLayout.LayoutParams(jio.lc(this, 12.0f), jio.lc(this, 12.0f)));
        zd.setImageDrawable(du.lc(this, "tt_video_close_drawable"));
        zd.setVisibility(0);
        this.AJB.addView(zd);
        if (!this.XDO) {
            lcVar.addView(this.oA);
            lcVar.addView(this.Jjt);
            lcVar.addView(this.PS);
            lcVar.addView(this.Mw);
        }
        lcVar.addView(this.ypP);
        lcVar.addView(this.YB);
        lcVar.addView(this.AJB);
        return lcVar;
    }

    private void oA() {
        if (this.uZU != null) {
            return;
        }
        if (seu.NP().PS()) {
            com.bytedance.sdk.openadsdk.du.oIF.EW(Yx);
        }
        com.bytedance.sdk.openadsdk.du.EW ew = new com.bytedance.sdk.openadsdk.du.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.du.EW
            public void EW(int i, String str) {
                super.EW(i, str);
                if (rHn.rHn(TTPlayableLandingPageActivity.this.XiW)) {
                    TTPlayableLandingPageActivity.this.PVN.sendMessage(TTPlayableLandingPageActivity.this.EW(3, rHn.EW(i)));
                    TTPlayableLandingPageActivity.this.AJB();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.du.EW
            public com.bytedance.sdk.openadsdk.du.Zd EW() {
                String bTk = com.bytedance.sdk.openadsdk.common.NP.bTk();
                bTk.hashCode();
                char c = 65535;
                switch (bTk.hashCode()) {
                    case 1653:
                        if (bTk.equals("2g")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1684:
                        if (bTk.equals("3g")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1715:
                        if (bTk.equals("4g")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1746:
                        if (bTk.equals("5g")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 3649301:
                        if (bTk.equals("wifi")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return com.bytedance.sdk.openadsdk.du.Zd.TYPE_2G;
                    case 1:
                        return com.bytedance.sdk.openadsdk.du.Zd.TYPE_3G;
                    case 2:
                        return com.bytedance.sdk.openadsdk.du.Zd.TYPE_4G;
                    case 3:
                        return com.bytedance.sdk.openadsdk.du.Zd.TYPE_5G;
                    case 4:
                        return com.bytedance.sdk.openadsdk.du.Zd.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.du.Zd.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.du.EW
            public void EW(JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.Zd.lc.NP(TTPlayableLandingPageActivity.this.XiW, "embeded_ad", "playable_track", jSONObject);
            }
        };
        com.bytedance.sdk.openadsdk.du.lc lcVar = new com.bytedance.sdk.openadsdk.du.lc() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.10
            @Override // com.bytedance.sdk.openadsdk.du.lc
            public void EW(String str, JSONObject jSONObject) {
                TTPlayableLandingPageActivity.this.fg.EW(str, jSONObject);
            }
        };
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.UtC);
            jSONObject.put("log_extra", this.du);
            this.uZU = dZO.EW(getApplicationContext(), this.oA.getWebView(), lcVar, ew).oIF(this.rHn).oA(com.bytedance.sdk.openadsdk.common.NP.EW(PS.EW())).EW(com.bytedance.sdk.openadsdk.common.NP.EW()).lc(jSONObject).NP(com.bytedance.sdk.openadsdk.common.NP.oA()).EW("sdkEdition", com.bytedance.sdk.openadsdk.common.NP.lc()).Zd(com.bytedance.sdk.openadsdk.common.NP.Zd()).Zd(false).EW(this.kso).EW(rHn.fg(this.XiW)).NP(rHn.fg(this.XiW)).oA(true);
        } catch (Throwable unused) {
        }
        if (this.uZU == null) {
            ypP.EW("Pangle", "new PlayablePlugin Object failed, mPlayablePlugin is null");
            return;
        }
        if (!TextUtils.isEmpty(rHn.YB(this.XiW))) {
            this.uZU.lc(rHn.YB(this.XiW));
        }
        Set<String> YB = this.uZU.YB();
        final WeakReference weakReference = new WeakReference(this.uZU);
        for (String str : YB) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str)) {
                this.fg.EW().EW(str, new com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.11
                    @Override // com.bytedance.sdk.component.EW.oA
                    public JSONObject EW(@NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.EW.bTk btk) {
                        try {
                            dZO dzo = (dZO) weakReference.get();
                            if (dzo == null) {
                                return null;
                            }
                            return dzo.Zd(EW(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    public void NP() {
        if (this.XiW == null || isFinishing()) {
            return;
        }
        if (this.lc.get()) {
            ypP();
            return;
        }
        if (this.EW == null) {
            lc();
        }
        this.EW.EW(new PVN.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.PVN.EW
            public void EW() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.PVN.EW
            public void EW(int i, String str) {
                if (TTPlayableLandingPageActivity.this.lc.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.lc.set(true);
                TTPlayableLandingPageActivity.this.dms();
            }
        });
        PVN pvn = this.EW;
        if (pvn != null) {
            pvn.EW();
        }
    }

    public void lc() {
        UtC utC = this.XiW;
        if (utC != null) {
            this.EW = new com.bytedance.sdk.openadsdk.lc.lc(this, utC.yh(), this.XiW.chG(), this.XiW.Xlf().toString(), Format.Fields.PLAYABLE);
        }
        if (this.NP == null) {
            this.NP = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(16908290)).addView(this.NP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message EW(int i, int i2) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.arg1 = i;
        if (i == 3) {
            obtain.arg2 = i2;
        }
        return obtain;
    }

    private void EW(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            this.Wd = intent.getIntExtra("sdk_version", 1);
            this.UtC = intent.getStringExtra("adid");
            this.du = intent.getStringExtra("log_extra");
            this.Ps = intent.getIntExtra("source", -1);
            this.MsH = intent.getBooleanExtra("ad_pending_download", false);
            this.rHn = intent.getStringExtra("url");
            this.MP = intent.getStringExtra("gecko_id");
            this.fH = intent.getStringExtra("web_title");
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.XiW = com.bytedance.sdk.openadsdk.core.NP.EW(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        ypP.EW("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
            } else {
                this.XiW = XiW.EW().NP();
                XiW.EW().bTk();
            }
        }
        if (bundle != null) {
            try {
                this.Wd = bundle.getInt("sdk_version", 1);
                this.UtC = bundle.getString("adid");
                this.du = bundle.getString("log_extra");
                this.Ps = bundle.getInt("source", -1);
                this.MsH = bundle.getBoolean("ad_pending_download", false);
                this.rHn = bundle.getString("url");
                this.fH = bundle.getString("web_title");
                String string = bundle.getString("material_meta", null);
                if (!TextUtils.isEmpty(string)) {
                    this.XiW = com.bytedance.sdk.openadsdk.core.NP.EW(new JSONObject(string));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.XiW == null) {
            ypP.EW("TTPWPActivity", "material is null, no data to display");
            finish();
            return;
        }
        try {
            this.kso = PS.Zd().PS(this.XiW.DF().getCodeId());
        } catch (Throwable th) {
            ypP.EW("TTPWPActivity", th.getMessage());
        }
    }

    public void lc(boolean z) {
        Drawable EW;
        try {
            this.kso = z;
            if (z) {
                EW = com.bytedance.sdk.openadsdk.utils.dZO.EW(this.dms, "tt_mute_wrapper");
            } else {
                EW = com.bytedance.sdk.openadsdk.utils.dZO.EW(this.dms, "tt_unmute_wrapper");
            }
            this.ypP.setImageDrawable(EW);
            dZO dzo = this.uZU;
            if (dzo != null) {
                dzo.EW(z);
            }
            com.bytedance.sdk.openadsdk.du.EW.EW ew = this.vx;
            if (ew != null) {
                ew.EW(z);
            }
        } catch (Exception e) {
            ypP.EW("TTPWPActivity", e.getMessage());
        }
    }

    public void EW() {
        if (this.Mw == null) {
            return;
        }
        UtC utC = this.XiW;
        if (utC != null && !rHn.Wd(utC)) {
            this.Mw.lc();
            return;
        }
        this.Mw.NP(this.XiW, this.oKp);
        if (this.Mw.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.NP.EW ew = new com.bytedance.sdk.openadsdk.core.NP.EW(this, this.XiW, "embeded_ad", this.Ps) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.NP.EW, com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
                public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                    UtC utC2 = ((com.bytedance.sdk.openadsdk.core.NP.NP) this).bTk;
                    if (utC2 != null && utC2.du() == 1 && !z) {
                        return;
                    }
                    super.EW(view, f, f2, f3, f4, sparseArray, z);
                    TTPlayableLandingPageActivity.this.MsH = true;
                    TTPlayableLandingPageActivity.this.KW = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.rHn);
                    } catch (JSONException e) {
                        ypP.EW("TTPWPActivity", "onClick JSON ERROR", e);
                    }
                    com.bytedance.sdk.openadsdk.Zd.lc.NP(TTPlayableLandingPageActivity.this.XiW, ((com.bytedance.sdk.openadsdk.core.NP.NP) this).oIF, "click_playable_download_button_loading", jSONObject);
                }
            };
            ew.EW(this.nY);
            this.Mw.getDownloadButton().setOnClickListener(ew);
        }
        if (rHn.Mw(this.XiW)) {
            this.PVN.sendMessageDelayed(EW(2, rHn.EW(2)), rHn.phC(this.XiW));
        }
    }

    private void EW(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.EW.lc.EW(this.dms).EW(false).NP(false).EW(zd.getWebView());
        zd.setUserAgentString(Mw.EW(zd.getWebView(), this.Wd));
        zd.setMixedContentMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str) {
        com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), this.XiW, "embeded_ad", str);
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        int i = message.what;
        if (i == 1) {
            jio.EW((View) this.AJB, 0);
        } else if (i != 2) {
        } else {
            YB yb = this.Mw;
            if (yb == null || !yb.Zd()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("remove_loading_page_type", message.arg1);
                    int i2 = message.arg2;
                    if (i2 != 0) {
                        jSONObject.put("remove_loading_page_reason", i2);
                    }
                    jSONObject.put("playable_url", this.rHn);
                    YB yb2 = this.Mw;
                    jSONObject.put(IntentUtil.DURATION, yb2 != null ? yb2.getDisplayDuration() : 0L);
                } catch (JSONException e) {
                    ypP.EW("TTPWPActivity", "handleMsg json error", e);
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(this.XiW, "embeded_ad", "remove_loading_page", jSONObject);
                this.PVN.removeMessages(2);
                YB yb3 = this.Mw;
                if (yb3 != null) {
                    yb3.lc();
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.Zd
    public void EW(boolean z) {
        com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk;
        this.MsH = true;
        this.KW = z;
        if (!z) {
            try {
                Toast.makeText(this.dms, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.KW || (btk = this.nY) == null) {
            return;
        }
        btk.Zd();
    }

    @Override // com.bytedance.sdk.openadsdk.ypP.oIF
    public void EW(int i) {
        lc(i <= 0);
    }
}
