package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd implements rkJ.EW {
    private long AJB;
    private final com.bytedance.sdk.openadsdk.core.model.UtC EW;
    private boolean Jjt;
    private long Mw;
    private final boolean NP;
    private boolean PS;
    private int Wd;
    private String YB;
    private final com.bytedance.sdk.component.seu.Zd Zd;
    private float dZO;
    private int fg;
    private WebView lc;
    private lc oA;
    private int seu;
    private String bTk = "landingpage";
    private final Handler oIF = new rkJ(com.bytedance.sdk.openadsdk.core.Wd.NP().getLooper(), this);
    private final AtomicBoolean ypP = new AtomicBoolean(false);
    private Pattern dms = null;
    private long du = -1;
    private final List<Integer> UtC = new ArrayList();

    public Zd(com.bytedance.sdk.openadsdk.core.model.UtC utC, com.bytedance.sdk.component.seu.Zd zd, String str, boolean z) {
        this.EW = utC;
        this.Zd = zd;
        this.NP = z;
        EW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void Zd() {
        if (MP.oA()) {
            oA();
        } else {
            com.bytedance.sdk.component.utils.oIF.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.Zd.2
                @Override // java.lang.Runnable
                public void run() {
                    Zd.this.oA();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bTk() {
        return oIF() > 0 && !this.ypP.get();
    }

    private void dZO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.du);
            jSONObject.put("loading_show_timestamp", this.Mw);
            WebView webView = this.lc;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(this.EW, this.bTk, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void oA() {
        this.Jjt = false;
        if (this.ypP.getAndSet(true)) {
            return;
        }
        this.AJB = SystemClock.elapsedRealtime();
        this.Mw = System.currentTimeMillis();
        dZO();
        WebView webView = this.lc;
        if (webView != null) {
            this.YB = webView.getUrl();
        }
        lc lcVar = this.oA;
        if (lcVar == null) {
            return;
        }
        lcVar.setVisibility(0);
        this.oA.EW(this.EW);
        this.oA.EW();
        this.oA.setAlpha(this.dZO);
        this.oA.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.Zd.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        lc();
        NP();
    }

    private int oIF() {
        try {
            return this.lc.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public void NP(WebView webView, String str, boolean z) {
        if (!z || this.oA == null) {
            return;
        }
        EW(1);
    }

    public void lc(WebView webView, String str, boolean z) {
        this.UtC.clear();
        this.PS = z;
        if (z) {
            this.Jjt = true;
        }
        this.fg = oIF();
    }

    public void EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.bTk = str;
    }

    private void NP() {
        Handler handler = this.oIF;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.seu);
        }
    }

    private void EW() {
        com.bytedance.sdk.component.seu.Zd zd = this.Zd;
        if (zd != null) {
            this.lc = zd.getWebView();
            View arbitrageLoadingView = this.Zd.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof lc) {
                this.oA = (lc) arbitrageLoadingView;
            }
        }
        this.seu = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Do();
        this.dZO = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().aKF();
    }

    private void lc() {
        Handler handler = this.oIF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void EW(WebView webView, String str, boolean z) {
        if (z && bTk()) {
            Zd();
        }
    }

    public void EW(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW;
        if (utC == null || !com.bytedance.sdk.component.seu.NP.EW(utC.AJB().lc(), str)) {
            return;
        }
        this.Wd++;
        com.bytedance.sdk.component.utils.oIF.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                if (Zd.this.bTk()) {
                    Zd.this.Zd();
                }
            }
        });
    }

    public void EW(WebView webView, int i) {
        lc lcVar = this.oA;
        if (lcVar != null) {
            lcVar.EW(i);
        }
        if (this.PS) {
            if (EW(i, 30)) {
                EW(30, webView);
            }
            if (EW(i, 50)) {
                EW(50, webView);
            }
            if (EW(i, 70)) {
                EW(70, webView);
            }
        }
        if (this.oA == null || i != 100) {
            return;
        }
        EW(1);
    }

    private void EW(final int i) {
        com.bytedance.sdk.component.utils.oIF.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.Zd.4
            @Override // java.lang.Runnable
            public void run() {
                if (Zd.this.oA != null) {
                    Zd.this.ypP.set(false);
                    Zd.this.oA.EW(Zd.this.EW, Zd.this.bTk, i, Zd.this.YB, Zd.this.AJB, Zd.this.Jjt, Zd.this.Wd, Zd.this.Mw);
                    Zd.this.Wd = 0;
                }
            }
        });
        lc();
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        if (message.what == 1) {
            EW(0);
        }
    }

    public void EW(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.du = SystemClock.elapsedRealtime();
        }
    }

    private boolean EW(int i, int i2) {
        if (i < i2 || this.UtC.contains(Integer.valueOf(i2)) || this.fg < 2) {
            return false;
        }
        this.UtC.add(Integer.valueOf(i2));
        return true;
    }

    private void EW(int i, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.lc(this.EW, this.bTk, jSONObject);
    }
}
