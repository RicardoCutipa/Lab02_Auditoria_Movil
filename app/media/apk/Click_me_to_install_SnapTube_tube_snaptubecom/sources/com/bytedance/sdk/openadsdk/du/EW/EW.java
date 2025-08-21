package com.bytedance.sdk.openadsdk.du.EW;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.component.EW.bTk;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.widget.AJB;
import com.bytedance.sdk.openadsdk.core.widget.YB;
import com.bytedance.sdk.openadsdk.du.dZO;
import com.bytedance.sdk.openadsdk.du.oIF;
import com.bytedance.sdk.openadsdk.utils.Mw;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.ypP.oA;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private dZO AJB;
    protected com.bytedance.sdk.component.seu.Zd EW;
    private AtomicBoolean Jjt;
    private AJB Mw;
    private final Context NP;
    private com.bytedance.sdk.openadsdk.core.NP.EW PS;
    private InterfaceC0171EW UtC;
    private volatile boolean Wd;
    @Nullable
    private oA YB;
    private final int Zd;
    @Nullable
    private YB bTk;
    private String dZO;
    private volatile boolean dms;
    private final UtC lc;
    private final FrameLayout oA;
    private DF oIF;
    private final String seu;
    private boolean ypP;

    /* renamed from: com.bytedance.sdk.openadsdk.du.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0171EW {
        void EW();
    }

    public EW(Context context, UtC utC, int i, boolean z, FrameLayout frameLayout) {
        this(context, utC, i, z, frameLayout, false);
    }

    public EW(Context context, UtC utC, int i, boolean z, FrameLayout frameLayout, boolean z2) {
        this.ypP = true;
        this.Jjt = new AtomicBoolean(false);
        this.NP = context;
        this.lc = utC;
        this.Zd = i;
        String lc = WDI.lc(utC.DF().getDurationSlotType());
        this.dZO = lc;
        int EW = WDI.EW(lc);
        if (z2) {
            this.dZO = WDI.NP(EW);
        }
        this.seu = rHn.dms(utC);
        this.oA = frameLayout;
        EW(frameLayout);
        EW(EW);
        lc(z);
        oIF();
    }

    private void lc(boolean z) {
        PS EW;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.lc.QK());
            jSONObject.put("log_extra", this.lc.yh());
        } catch (Throwable unused) {
        }
        if (seu.NP().PS()) {
            oIF.EW(new oIF.EW() { // from class: com.bytedance.sdk.openadsdk.du.EW.EW.1
                @Override // com.bytedance.sdk.openadsdk.du.oIF.EW
                public void EW(String str, String str2, Throwable th) {
                    ypP.EW(str, str2, th);
                }
            });
        }
        dZO EW2 = dZO.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), this.EW.getWebView(), new com.bytedance.sdk.openadsdk.du.lc() { // from class: com.bytedance.sdk.openadsdk.du.EW.EW.2
            @Override // com.bytedance.sdk.openadsdk.du.lc
            public void EW(String str, JSONObject jSONObject2) {
                if (EW.this.oIF != null) {
                    EW.this.oIF.EW(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.du.EW() { // from class: com.bytedance.sdk.openadsdk.du.EW.EW.3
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
            public void NP() {
                EW.this.oIF.lc(true);
                if (EW.this.YB != null) {
                    EW.this.YB.EW();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.du.EW
            public void EW(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_new_playable", 1);
                    if (EW.this.lc.Kg()) {
                        jSONObject3.put("is_pre_render", 1);
                    }
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                } catch (JSONException e) {
                    ypP.EW("PlayableManager", e.getMessage());
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(EW.this.lc, EW.this.dZO, "playable_track", jSONObject2);
            }

            @Override // com.bytedance.sdk.openadsdk.du.EW
            public void EW(int i, String str) {
                EW.this.ypP = false;
                if (i == 2 || i == 3 || i == 4) {
                    EW.this.EW(2, i);
                } else if (i == 5) {
                    EW.this.EW(3, i);
                } else {
                    EW.this.EW(1, 0);
                }
            }
        });
        this.AJB = EW2;
        EW2.oIF(this.seu).oA(com.bytedance.sdk.openadsdk.common.NP.EW(com.bytedance.sdk.openadsdk.core.PS.EW())).NP(com.bytedance.sdk.openadsdk.common.NP.oA()).EW(com.bytedance.sdk.openadsdk.common.NP.EW()).Zd(com.bytedance.sdk.openadsdk.common.NP.Zd()).lc(jSONObject).lc(rHn.YB(this.lc)).Zd(true).EW(z).lc(false).EW(rHn.fg(this.lc)).NP(rHn.fg(this.lc)).EW("sdkEdition", com.bytedance.sdk.openadsdk.common.NP.lc()).oA(rHn.bTk(this.lc)).bTk(this.dZO);
        this.AJB.EW(com.bytedance.sdk.openadsdk.du.oA.NP(this.NP));
        Set<String> YB = this.AJB.YB();
        final WeakReference weakReference = new WeakReference(this.AJB);
        for (String str : YB) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (EW = this.oIF.EW()) != null) {
                EW.EW(str, new com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.du.EW.EW.4
                    @Override // com.bytedance.sdk.component.EW.oA
                    public JSONObject EW(@NonNull JSONObject jSONObject2, @NonNull bTk btk) {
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

    private void oIF() {
        this.EW.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.EW.oA(com.bytedance.sdk.openadsdk.core.PS.EW(), this.oIF, this.lc.QK(), null, true) { // from class: com.bytedance.sdk.openadsdk.du.EW.EW.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (EW.this.AJB != null) {
                    EW.this.AJB.seu(str);
                }
                if (EW.this.ypP) {
                    EW.this.EW(0, 0);
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), EW.this.lc, EW.this.dZO, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                EW.this.ypP = false;
                if (EW.this.AJB != null) {
                    EW.this.AJB.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(EW.this.lc));
                    EW.this.AJB.EW(i, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    EW.this.ypP = false;
                    if (EW.this.AJB != null) {
                        EW.this.AJB.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(EW.this.lc));
                        EW.this.AJB.EW(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (EW.this.lc.kso() != null && !TextUtils.isEmpty(EW.this.lc.kso().z())) {
                        if (EW.this.AJB != null) {
                            EW.this.AJB.AJB(str);
                        }
                        String dms = rHn.dms(EW.this.lc);
                        WebResourceResponse EW = com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(EW.this.lc.kso().z(), dms, str);
                        if (EW != null) {
                            if (EW.this.AJB != null) {
                                EW.this.AJB.YB(str);
                            }
                            return EW;
                        }
                        return super.shouldInterceptRequest(webView, str);
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
            @RequiresApi(api = 23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                int errorCode;
                CharSequence description;
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (Build.VERSION.SDK_INT >= 23 && webResourceRequest.isForMainFrame()) {
                    EW.this.ypP = false;
                    if (EW.this.AJB == null || webResourceError == null) {
                        return;
                    }
                    EW.this.AJB.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(EW.this.lc));
                    dZO dzo = EW.this.AJB;
                    errorCode = webResourceError.getErrorCode();
                    description = webResourceError.getDescription();
                    dzo.EW(errorCode, String.valueOf(description), String.valueOf(webResourceRequest.getUrl()));
                }
            }
        });
        this.EW.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.oIF) { // from class: com.bytedance.sdk.openadsdk.du.EW.EW.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (EW.this.bTk != null && EW.this.bTk.getVisibility() == 0) {
                    EW.this.bTk.setProgress(i);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.EW.lc.EW(this.NP).EW(false).NP(false).EW(this.EW.getWebView());
        com.bytedance.sdk.component.seu.Zd zd = this.EW;
        zd.setUserAgentString(Mw.EW(zd.getWebView(), (int) BuildConfig.VERSION_CODE));
        this.EW.setMixedContentMode(0);
    }

    public void NP() {
        dZO dzo;
        if (!this.Jjt.get() || (dzo = this.AJB) == null) {
            return;
        }
        dzo.lc(true);
    }

    public void Zd() {
        dZO dzo = this.AJB;
        if (dzo != null) {
            dzo.WDI();
        }
        com.bytedance.sdk.component.seu.Zd zd = this.EW;
        if (zd != null) {
            zd.ypP();
        }
        DF df = this.oIF;
        if (df != null) {
            df.YB();
        }
        this.EW = null;
    }

    public boolean bTk() {
        DF df = this.oIF;
        if (df != null) {
            return df.oA();
        }
        return false;
    }

    public boolean oA() {
        return this.dms;
    }

    public static void EW(UtC utC, JSONObject jSONObject) {
        if (jSONObject == null || utC == null || !rHn.NP(utC) || !utC.DQ()) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_new_playable", 1);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public void NP(boolean z) {
        dZO dzo = this.AJB;
        if (dzo != null) {
            dzo.oA(z);
        }
    }

    private void EW(FrameLayout frameLayout) {
        com.bytedance.sdk.component.seu.Zd zd = new com.bytedance.sdk.component.seu.Zd(this.NP);
        this.EW = zd;
        zd.f_();
        this.EW.setLayerType(2, null);
        this.EW.setVisibility(4);
        this.EW.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.EW.setEnabled(true);
        this.EW.setTag(this.dZO);
        this.EW.setMaterialMeta(this.lc.yf());
        this.EW.setLandingPage(true);
        frameLayout.addView(this.EW, new FrameLayout.LayoutParams(-1, -1));
        AJB ajb = new AJB(this.NP);
        this.Mw = ajb;
        ajb.EW(this.lc, this.dZO, this.PS);
        frameLayout.addView(this.Mw, new FrameLayout.LayoutParams(-1, -1));
        if (this.lc.Bp()) {
            YB yb = new YB(this.NP);
            this.bTk = yb;
            yb.NP();
            frameLayout.addView(this.bTk, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private void EW(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 3);
        this.oIF = new DF(this.NP);
        this.oIF.NP(this.EW).EW(this.lc).lc(this.lc.QK()).Zd(this.lc.yh()).NP(i).oA(this.lc.NG()).EW(this.EW).NP(this.dZO).EW(hashMap).EW(new com.bytedance.sdk.openadsdk.Zd.PS(3, this.dZO, this.lc));
    }

    public void lc() {
        dZO dzo;
        if (!this.Jjt.get() || (dzo = this.AJB) == null) {
            return;
        }
        dzo.lc(false);
    }

    public void EW(boolean z, oA oAVar) {
        this.YB = oAVar;
        this.AJB.NP(z);
        com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().NP(this.lc);
        this.EW.a_(this.seu);
        dZO dzo = this.AJB;
        if (dzo != null) {
            dzo.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(this.lc));
            this.AJB.dZO(this.seu);
        }
    }

    public void EW() {
        boolean z;
        YB yb;
        if (this.Jjt.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.oA;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (!this.Wd && (yb = this.bTk) != null) {
            yb.NP(this.lc, this.Zd);
            dZO dzo = this.AJB;
            if (dzo != null) {
                dzo.KW();
            }
            z = true;
        } else {
            this.AJB.lc(true);
            z = false;
        }
        if (this.AJB != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("webview_state", this.AJB.vWG());
                jSONObject2.put("has_loading", z);
                jSONObject2.put("is_new_playable", 1);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                jSONObject.put("playable_event", "start_show_plb");
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.Zd.lc.NP(this.lc, this.dZO, "playable_track", jSONObject);
            this.AJB.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(this.lc));
        }
        this.EW.setVisibility(0);
    }

    public void EW(final int i, final int i2) {
        dZO dzo;
        InterfaceC0171EW interfaceC0171EW;
        if (this.Wd) {
            return;
        }
        this.Wd = true;
        if (i == 2) {
            this.dms = true;
            this.AJB.EW(3);
        } else if (i == 1) {
            this.dms = true;
            this.AJB.EW(2);
        } else if (i == 3) {
            this.dms = true;
            this.AJB.EW(4);
        } else if (i == 0) {
            this.AJB.EW(1);
        }
        if (this.dms && (interfaceC0171EW = this.UtC) != null) {
            interfaceC0171EW.EW();
        }
        if (this.Jjt.get() && (dzo = this.AJB) != null) {
            dzo.lc(true);
        }
        YB yb = this.bTk;
        if (yb != null) {
            yb.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.EW.EW.7
                @Override // java.lang.Runnable
                public void run() {
                    if (EW.this.dms) {
                        EW.this.Mw.setVisibility(0);
                        EW.this.EW(true);
                    }
                    EW.this.bTk.lc();
                    if (EW.this.Jjt.get()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("remove_loading_page_type", i);
                            jSONObject2.put("remove_loading_page_reason", i2);
                            jSONObject2.put("playable_url", EW.this.seu);
                            jSONObject2.put(IntentUtil.DURATION, EW.this.bTk.getDisplayDuration());
                            jSONObject2.put("is_new_playable", 1);
                            jSONObject.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("playable_event", "remove_loading_page");
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.Zd.lc.NP(EW.this.lc, EW.this.dZO, "playable_track", jSONObject);
                    }
                }
            });
        }
    }

    public void EW(boolean z) {
        dZO dzo = this.AJB;
        if (dzo != null) {
            dzo.EW(z);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.EW ew) {
        this.PS = ew;
        YB yb = this.bTk;
        if (yb != null && yb.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.oA.dZO downloadButton = this.bTk.getDownloadButton();
            downloadButton.setOnClickListener(ew);
            downloadButton.setOnTouchListener(ew);
        }
        AJB ajb = this.Mw;
        if (ajb != null) {
            ajb.setClickListener(ew);
        }
    }

    public void EW(InterfaceC0171EW interfaceC0171EW) {
        this.UtC = interfaceC0171EW;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np) {
        DF df = this.oIF;
        if (df != null) {
            df.EW(np);
        }
    }
}
