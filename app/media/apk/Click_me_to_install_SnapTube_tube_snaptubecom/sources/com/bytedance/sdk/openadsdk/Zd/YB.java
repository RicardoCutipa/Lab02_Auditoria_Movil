package com.bytedance.sdk.openadsdk.Zd;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.widget.EW.bTk;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB {
    private static final int[] NP = {10, 30, 50, 75, 100};
    private int AJB;
    private boolean DF;
    public bTk.EW EW;
    private com.bytedance.sdk.openadsdk.core.widget.EW.bTk Jjt;
    private final AtomicInteger KW;
    private com.bytedance.sdk.openadsdk.Zd.Zd.oA MP;
    private final boolean MsH;
    private boolean Mw;
    private com.bytedance.sdk.openadsdk.du.dZO PS;
    private boolean PVN;
    private long Ps;
    private final AtomicInteger Uo;
    private dZO UtC;
    private AJB WDI;
    private final Context Wd;
    private String XDO;
    private long XiW;
    private boolean YB;
    private volatile long Yx;
    private long Zd;
    private final AtomicBoolean Zw;
    private final AtomicBoolean bTk;
    private final AtomicBoolean dZO;
    private String dms;
    private int du;
    private String eZ;
    private long fH;
    private final UtC fg;
    private volatile long jio;
    private int kso;
    private volatile long ktR;
    private int lc;
    private WeakReference<WebView> nY;
    private int oA;
    private final AtomicBoolean oIF;
    private final AtomicBoolean oKp;
    private String phC;
    private volatile long pi;
    private volatile int qcH;
    private long rHn;
    private long rkJ;
    private final AtomicBoolean seu;
    private final AtomicBoolean uZU;
    private final AtomicInteger vWG;
    private long vx;
    private boolean xW;
    private String ypP;

    /* loaded from: classes.dex */
    public class EW {
        private EW() {
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i = 0;
            try {
                int intValue = Float.valueOf(str).intValue();
                if (intValue > 100) {
                    i = 100;
                } else if (intValue >= 0) {
                    i = intValue;
                }
            } catch (Throwable unused) {
            }
            YB.this.KW.set(i);
        }
    }

    public YB(UtC utC, WebView webView, AJB ajb, int i) {
        this(utC, webView);
        this.WDI = ajb;
        this.kso = i;
    }

    private int AJB() {
        WebView webView;
        WeakReference<WebView> weakReference = this.nY;
        if (weakReference != null) {
            webView = weakReference.get();
        } else {
            webView = null;
        }
        if (webView != null) {
            try {
                WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                if (copyBackForwardList != null) {
                    if (copyBackForwardList.getCurrentIndex() == 0) {
                        return 1;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private boolean seu() {
        UtC utC;
        if (this.xW && (utC = this.fg) != null && utC.uKl()) {
            return true;
        }
        return false;
    }

    public void Zd() {
        if (seu()) {
            this.pi = SystemClock.elapsedRealtime();
            lc.EW(this.fg, this.XDO);
        }
    }

    public void bTk() {
        if (seu() && this.ktR > 0 && this.Yx > 0 && !this.oKp.getAndSet(true)) {
            lc.NP(this.Yx - this.ktR, this.fg, this.XDO, (String) null);
        }
    }

    public void dZO() {
        if (("landingpage".equals(this.phC) || "landingpage_endcard".equals(this.phC) || "landingpage_split_screen".equals(this.phC) || "landingpage_direct".equals(this.phC) || "aggregate_page".equals(this.phC)) && this.oA == 2) {
            if (this.rHn > 0 || !lc()) {
                long currentTimeMillis = System.currentTimeMillis() - Math.max(this.Ps, this.rHn);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.oA);
                    jSONObject.put("max_scroll_percent", this.KW.get());
                    jSONObject.put("jump_times", this.Uo.getAndSet(0));
                    jSONObject.put("click_times", this.vWG.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                this.seu.set(true);
                EW("stay_page", jSONObject, Math.min(currentTimeMillis, (long) TTAdConstant.AD_MAX_EVENT_TIME));
                com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("landingPause", this.fg, this.eZ);
            }
        }
    }

    public void oA() {
        if (seu()) {
            this.ktR = SystemClock.elapsedRealtime();
            bTk();
        }
    }

    public void oIF() {
        if (this.XiW == 0) {
            this.XiW = System.currentTimeMillis();
        }
        this.Ps = System.currentTimeMillis();
        if ("landingpage".equals(this.phC) || "landingpage_endcard".equals(this.phC) || "landingpage_split_screen".equals(this.phC) || "landingpage_direct".equals(this.phC) || "aggregate_page".equals(this.phC)) {
            if (this.Zw.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("landingStart", this.fg, this.eZ);
            } else {
                com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("landingContinue", this.fg, this.eZ);
            }
        }
    }

    public com.bytedance.sdk.openadsdk.Zd.Zd.oA NP() {
        return this.MP;
    }

    public boolean lc() {
        return this.xW;
    }

    private String lc(String str) {
        return "javascript:".concat(String.valueOf(str));
    }

    public void NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.XDO = str;
    }

    public YB(UtC utC, WebView webView) {
        this.lc = 0;
        this.Zd = -1L;
        this.oA = 1;
        this.bTk = new AtomicBoolean(false);
        this.oIF = new AtomicBoolean(false);
        this.dZO = new AtomicBoolean(false);
        this.seu = new AtomicBoolean(false);
        this.AJB = -1;
        this.phC = "landingpage";
        this.Ps = 0L;
        this.rHn = 0L;
        this.fH = 0L;
        this.rkJ = 0L;
        this.XiW = 0L;
        this.PVN = false;
        this.MsH = false;
        this.KW = new AtomicInteger(0);
        this.DF = false;
        this.xW = false;
        this.jio = 0L;
        this.Uo = new AtomicInteger(0);
        this.vWG = new AtomicInteger(0);
        this.uZU = new AtomicBoolean(false);
        this.qcH = 0;
        this.kso = -1;
        this.oKp = new AtomicBoolean(false);
        this.Zw = new AtomicBoolean(false);
        Context EW2 = com.bytedance.sdk.openadsdk.core.PS.EW();
        this.Wd = EW2;
        this.fg = utC;
        if (webView == null) {
            return;
        }
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.nY = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (utC != null && utC.Yx()) {
            com.bytedance.sdk.openadsdk.core.widget.EW.bTk btk = new com.bytedance.sdk.openadsdk.core.widget.EW.bTk(webView2, utC, EW2);
            this.Jjt = btk;
            this.EW = btk.lc();
        }
        if (utC != null && utC.oKp() && com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Xlf()) {
            this.UtC = new dZO(utC, webView);
        }
        if (webView instanceof com.bytedance.sdk.component.seu.lc) {
            this.vx = ((com.bytedance.sdk.component.seu.lc) webView2).EW;
        } else {
            this.vx = System.currentTimeMillis();
        }
        try {
            webView2.addJavascriptInterface(new EW(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("LandingPageLog", "addJavascriptInterface exception", e);
        }
        if (utC != null && utC.BNu() != null) {
            this.Zd = utC.BNu().optLong("page_id", -1L);
        }
        this.eZ = String.valueOf(SystemClock.elapsedRealtime());
    }

    public UtC EW() {
        return this.fg;
    }

    public void lc(boolean z) {
        WeakReference<WebView> weakReference = this.nY;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("LandingPageLog", "removeJavascriptInterface exception", e);
            }
        }
        if (this.oIF.compareAndSet(false, true)) {
            EW(z, "1");
            if (this.DF) {
                lc.EW(this.fg, this.phC, System.currentTimeMillis() - this.XiW, this.kso, AJB());
            }
        } else if (this.oA == 2 && !this.seu.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.oA);
                jSONObject.put("max_scroll_percent", this.KW.get());
                jSONObject.put("jump_times", this.Uo.getAndSet(0));
                jSONObject.put("click_times", this.vWG.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            EW("stay_page", jSONObject, 0L);
        }
        if ("landingpage".equals(this.phC) || "landingpage_endcard".equals(this.phC) || "landingpage_split_screen".equals(this.phC) || "landingpage_direct".equals(this.phC) || "aggregate_page".equals(this.phC)) {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("landingFinish", this.fg, this.eZ);
        }
    }

    public void EW(long j) {
        this.rHn = j;
    }

    public void NP(boolean z) {
        this.xW = z;
    }

    public void EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.EW.bTk btk = this.Jjt;
        if (btk != null) {
            btk.EW(str);
        }
        dZO dzo = this.UtC;
        if (dzo != null) {
            dzo.lc(str);
        }
        this.phC = str;
    }

    public void NP(WebView webView, String str, boolean z) {
        dZO dzo = this.UtC;
        if (dzo == null || !z) {
            return;
        }
        dzo.EW(webView, str);
    }

    public void NP(int i) {
        com.bytedance.sdk.openadsdk.core.widget.EW.bTk btk = this.Jjt;
        if (btk == null || !this.Mw) {
            return;
        }
        btk.EW(i);
    }

    public void EW(int i) {
        this.kso = i;
    }

    public void EW(com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar) {
        this.MP = oAVar;
    }

    public YB EW(boolean z) {
        this.DF = z;
        return this;
    }

    public void EW(com.bytedance.sdk.openadsdk.du.dZO dzo) {
        this.PS = dzo;
    }

    public void EW(WebView webView, int i) {
        if (webView == null) {
            return;
        }
        if (this.jio == 0) {
            this.jio = SystemClock.elapsedRealtime();
        }
        if (this.fH == 0 && i > 0) {
            this.fH = System.currentTimeMillis();
        } else if (this.rkJ == 0 && i == 100) {
            this.rkJ = System.currentTimeMillis();
        }
        if (this.lc != NP.length && ("landingpage".equals(this.phC) || "landingpage_endcard".equals(this.phC) || "landingpage_split_screen".equals(this.phC) || "landingpage_direct".equals(this.phC) || "aggregate_page".equals(this.phC))) {
            int i2 = this.lc;
            while (true) {
                int[] iArr = NP;
                if (i2 >= iArr.length || i < iArr[this.lc]) {
                    break;
                }
                int i3 = i2 + 1;
                this.lc = i3;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j = this.Zd;
                    if (j != -1) {
                        jSONObject.put("page_id", j);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i2]);
                } catch (Exception unused) {
                }
                EW("progress_load_finish", jSONObject);
                i2 = i3;
            }
        }
        if (i == 100) {
            EW(webView.getUrl(), NotificationCompat.CATEGORY_PROGRESS, Math.min(this.rkJ - this.fH, (long) TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    private void EW(String str, String str2, long j) {
        if (this.dZO.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int indexOf = str.indexOf(38, 200);
                    int i = 300;
                    if (indexOf == -1 || indexOf > 300) {
                        indexOf = str.indexOf(63);
                    }
                    if (indexOf != -1 && indexOf <= 300) {
                        i = indexOf;
                    }
                    str = str.substring(0, i);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            EW("load_finish_progress", jSONObject, j);
        }
    }

    public void EW(WebView webView, String str, Bitmap bitmap, boolean z, int i) {
        this.Mw = z;
        this.du++;
        com.bytedance.sdk.openadsdk.core.widget.EW.bTk btk = this.Jjt;
        if (btk != null && z) {
            btk.NP(str);
            this.Jjt.NP();
        }
        dZO dzo = this.UtC;
        if (dzo != null && z) {
            dzo.EW(str, i);
        }
        WeakReference<WebView> weakReference = this.nY;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList copyBackForwardList = webView2.copyBackForwardList();
                if (copyBackForwardList != null && copyBackForwardList.getCurrentIndex() > this.qcH) {
                    this.Uo.incrementAndGet();
                }
                this.qcH = copyBackForwardList.getCurrentIndex();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("LandingPageLog", "copyBackForwardList exception", e);
            }
        }
        if (this.jio == 0) {
            this.jio = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.MP;
        if (oAVar != null) {
            oAVar.oA();
        }
        if (this.bTk.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i2 = this.kso;
                if (i2 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
            EW("load_start", jSONObject);
        }
    }

    public void EW(WebView webView, String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.widget.EW.bTk btk = this.Jjt;
        if (btk != null && z) {
            btk.EW();
        }
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.MP;
        if (oAVar != null) {
            oAVar.bTk();
        }
        dZO dzo = this.UtC;
        if (dzo != null && z) {
            dzo.EW(str);
        }
        if (webView != null && !this.PVN && this.DF) {
            this.PVN = true;
            com.bytedance.sdk.component.utils.YB.EW(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.oIF.compareAndSet(false, true)) {
            if (this.oA != 3) {
                this.oA = 2;
            }
            this.Ps = System.currentTimeMillis();
            boolean z2 = this.oA == 2;
            int AJB = AJB();
            if (z2) {
                long j = this.rkJ - this.fH;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", this.AJB);
                    jSONObject.put("error_msg", this.ypP);
                    jSONObject.put("error_url", this.dms);
                    int i = this.kso;
                    if (i >= 0) {
                        jSONObject.put("preload_status", i);
                    }
                    jSONObject.put("first_page", AJB);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.fg.eZ());
                    jSONObject.put("preload_h5_type", this.fg.MOF());
                } catch (Exception unused) {
                }
                EW(z, MBridgeConstans.ENDCARD_URL_TYPE_PL);
                long min = Math.min(j, (long) TTAdConstant.AD_MAX_EVENT_TIME);
                EW("load_finish", jSONObject, min);
                if (seu()) {
                    this.Yx = SystemClock.elapsedRealtime();
                    bTk();
                    lc.EW(this.fg, this.XDO, this.Yx - this.pi);
                }
                EW(str, "load_finish", min);
                AJB ajb = this.WDI;
                if (ajb != null) {
                    ajb.EW(AJB);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error_code", this.AJB);
                jSONObject2.put("error_msg", this.ypP);
                jSONObject2.put("error_url", this.dms);
                jSONObject2.put("first_page", AJB);
                int i2 = this.kso;
                if (i2 >= 0) {
                    jSONObject2.put("preload_status", i2);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.fg.eZ());
                jSONObject2.put("preload_h5_type", this.fg.MOF());
            } catch (Exception unused2) {
            }
            EW(z, MBridgeConstans.API_REUQEST_CATEGORY_APP);
            EW("load_fail", jSONObject2);
            if (seu()) {
                lc.EW(this.fg, this.XDO, SystemClock.elapsedRealtime() - this.pi, this.AJB, this.ypP, this.dms);
            }
            if (this.YB) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                EW("load_fail_main", jSONObject2);
            }
        }
    }

    public void EW(WebView webView, int i, String str, String str2, String str3, boolean z) {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = this.MP;
        if (oAVar != null) {
            oAVar.EW((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith(AppearanceType.IMAGE)) && this.oA != 2) {
            this.oA = 3;
        }
        this.AJB = i;
        this.ypP = str;
        this.dms = str2;
        this.YB = z;
    }

    public void EW(com.bytedance.sdk.component.seu.Zd zd) {
        int eUA;
        Bitmap EW2;
        UtC utC;
        if ((!"landingpage".equals(this.phC) && !"landingpage_endcard".equals(this.phC) && !"landingpage_split_screen".equals(this.phC) && !"landingpage_direct".equals(this.phC) && !"aggregate_page".equals(this.phC)) || (eUA = com.bytedance.sdk.openadsdk.core.PS.Zd().eUA()) == 0 || new Random().nextInt(100) + 1 > eUA || zd == null || zd.getWebView() == null || zd.getVisibility() != 0 || (EW2 = jio.EW(zd)) == null || (utC = this.fg) == null) {
            return;
        }
        jio.EW(utC, this.phC, "landing_page_blank", EW2, zd.getUrl(), this.Zd);
    }

    private void EW(String str, JSONObject jSONObject) {
        EW(str, jSONObject, -1L);
    }

    private void EW(final String str, final JSONObject jSONObject, final long j) {
        if (!this.DF || this.fg == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.du.dZO dzo = this.PS;
        final int jio = dzo != null ? dzo.jio() : -1;
        lc.EW(System.currentTimeMillis(), this.fg, this.phC, str, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.YB.1
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    boolean NP2 = rHn.NP(YB.this.fg);
                    int i = 0;
                    jSONObject.put("is_playable", NP2 ? 1 : 0);
                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(YB.this.fg) ? 1 : 0);
                    if (NP2 && ("load_finish".equals(str) || "load_fail".equals(str))) {
                        jSONObject.put("playable_has_show", jio);
                    }
                    if ("stay_page".equals(str)) {
                        JSONObject jSONObject2 = jSONObject;
                        if (YB.this.du <= 1) {
                            i = 1;
                        }
                        jSONObject2.put("first_page", i);
                    }
                } catch (JSONException unused) {
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("ad_extra_data", jSONObject.toString());
                        long j2 = j;
                        if (j2 > 0) {
                            jSONObject3.put(IntentUtil.DURATION, j2);
                        }
                    } catch (JSONException unused2) {
                    }
                    return jSONObject3;
                } catch (JSONException unused3) {
                    return null;
                }
            }
        });
    }

    public void EW(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.widget.EW.bTk btk = this.Jjt;
        if (btk != null && this.Mw) {
            btk.EW(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.jio != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.vWG.incrementAndGet();
                if (this.uZU.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.fg.eZ());
                } catch (JSONException unused) {
                }
                EW("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.jio, 0L));
            }
        }
    }

    public void EW(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.widget.EW.bTk btk = this.Jjt;
        if (btk != null && z) {
            btk.lc(str);
        }
        dZO dzo = this.UtC;
        if (dzo == null || !z) {
            return;
        }
        dzo.NP(str);
    }

    private void EW(boolean z, final String str) {
        if (z) {
            final int AJB = AJB();
            lc.EW(new com.bytedance.sdk.component.dZO.dZO("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.Zd.YB.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.oIF fH = com.bytedance.sdk.openadsdk.core.PS.Zd().fH();
                        boolean EW2 = YB.this.EW(fH, str);
                        if (!EW2) {
                            return;
                        }
                        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.oIF.NP)) {
                            YB.this.EW(AJB, str);
                        } else if (!TextUtils.isEmpty(fH.lc) && EW2) {
                            String str2 = fH.lc;
                            com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
                            lc.NP(str2);
                            HashMap hashMap = new HashMap();
                            hashMap.put("content-type", "application/json; charset=utf-8");
                            lc.Zd(hashMap);
                            lc.EW(9);
                            lc.EW("sendPrefLog");
                            lc.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.Zd.YB.2.1
                                @Override // com.bytedance.sdk.component.oIF.EW.EW
                                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                                }

                                @Override // com.bytedance.sdk.component.oIF.EW.EW
                                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.oIF.NP = np.Zd();
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        YB.this.EW(AJB, str);
                                    } catch (Exception e) {
                                        com.bytedance.sdk.component.utils.ypP.EW("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.oIF.NP)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.oIF.NP);
            jSONObject.putOpt(BidResponsedEx.KEY_CID, EW().QK());
            jSONObject.putOpt("ad_id", EW().QK());
            jSONObject.put("log_extra", EW().yh());
            WDI.EW(sb, "\"/** adInfo **/\"", jSONObject.toString());
            WDI.EW(sb, "\"/** first_page **/\"", String.valueOf(i));
            long j = this.Zd;
            String str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            WDI.EW(sb, "\"/** ix_to_externalurl **/\"", j != -1 ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
            if (this.kso == 2) {
                str2 = MBridgeConstans.API_REUQEST_CATEGORY_APP;
            }
            WDI.EW(sb, "\"/** preload_status **/\"", str2);
            WDI.EW(sb, "\"/** scene_state **/\"", str);
            WDI.EW(sb, "\"/** web_init_time **/\"", String.valueOf(this.vx));
            WDI.EW(sb, "\"/** channel_name **/\"", "\"" + EW().Dz() + "\"");
            WDI.EW(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            WDI.EW(sb, "\"/** web_url **/\"", "\"" + EW().eZ() + "\"");
            String sb2 = sb.toString();
            if (TextUtils.isEmpty(sb2)) {
                return;
            }
            final String lc = lc(sb2);
            WeakReference<WebView> weakReference = this.nY;
            final WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(lc) || webView == null) {
                return;
            }
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.YB.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.YB.EW(webView, lc);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(com.bytedance.sdk.openadsdk.core.settings.oIF oif, String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 48:
                if (str.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                    c = 0;
                    break;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    c = 1;
                    break;
                }
                break;
            case 50:
                if (str.equals(MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return oif.Zd;
            case 1:
                return oif.oA;
            case 2:
                return oif.bTk;
            default:
                return false;
        }
    }
}
