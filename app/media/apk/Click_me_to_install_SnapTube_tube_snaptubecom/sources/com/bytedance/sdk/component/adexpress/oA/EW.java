package com.bytedance.sdk.component.adexpress.oA;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.adexpress.NP.Wd;
import com.bytedance.sdk.component.adexpress.NP.YB;
import com.bytedance.sdk.component.adexpress.NP.dZO;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.component.adexpress.NP.oIF;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class EW implements com.bytedance.sdk.component.adexpress.EW, YB, com.bytedance.sdk.component.adexpress.NP.Zd<com.bytedance.sdk.component.seu.Zd>, com.bytedance.sdk.component.adexpress.theme.EW {
    private boolean AJB;
    protected JSONObject EW;
    protected boolean NP;
    private int Wd;
    private dZO YB;
    private Context bTk;
    private String dZO;
    private boolean dms;
    protected com.bytedance.sdk.component.seu.Zd lc;
    private String oIF;
    private volatile oIF seu;
    private dms ypP;
    protected int Zd = 8;
    protected AtomicBoolean oA = new AtomicBoolean(false);
    private boolean Jjt = false;

    public EW(Context context, dms dmsVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.AJB = false;
        this.bTk = context;
        this.ypP = dmsVar;
        this.oIF = dmsVar.Zd();
        themeStatusBroadcastReceiver.EW(this);
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            ypP();
            return;
        }
        com.bytedance.sdk.component.seu.Zd dms = dms();
        this.lc = dms;
        if (dms == null) {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (com.bytedance.sdk.component.adexpress.Zd.EW() != null) {
                this.lc = new com.bytedance.sdk.component.seu.Zd(com.bytedance.sdk.component.adexpress.Zd.EW());
                return;
            }
            return;
        }
        this.AJB = true;
        Log.d("WebViewRender", "initWebView: reuse WebView");
    }

    private void Wd() {
        if (this.ypP.rHn()) {
            oA.EW().NP(this.lc);
        } else {
            oA.EW().lc(this.lc);
        }
    }

    private com.bytedance.sdk.component.seu.Zd dms() {
        if (this.ypP.rHn()) {
            return oA.EW().EW(this.bTk, this.oIF);
        }
        return oA.EW().NP(this.bTk, this.oIF);
    }

    private void ypP() {
        if (this.bTk == null && com.bytedance.sdk.component.adexpress.Zd.EW() != null) {
            this.bTk = com.bytedance.sdk.component.adexpress.Zd.EW();
        }
        if (this.bTk != null) {
            com.bytedance.sdk.component.seu.Zd dms = dms();
            this.lc = dms;
            if (dms == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.lc = new com.bytedance.sdk.component.seu.Zd(new MutableContextWrapper(this.bTk.getApplicationContext()));
                return;
            }
            this.AJB = true;
            Log.d("WebViewRender", "initWebView: reuse WebView");
        }
    }

    public void AJB() {
    }

    public abstract void EW(int i);

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    /* renamed from: NP */
    public com.bytedance.sdk.component.seu.Zd oA() {
        return EW();
    }

    public dms YB() {
        return this.ypP;
    }

    public void Zd() {
        if (this.oA.get()) {
            return;
        }
        this.oA.set(true);
        oIF();
        if (this.lc.getParent() != null) {
            ((ViewGroup) this.lc.getParent()).removeView(this.lc);
        }
        if (this.NP) {
            Wd();
        } else {
            oA.EW().oA(this.lc);
        }
    }

    public void bTk() {
        if (EW() == null) {
            return;
        }
        try {
            EW().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    public void dZO() {
        seu();
        Activity EW = com.bytedance.sdk.component.utils.NP.EW(this.lc);
        if (EW != null) {
            this.Wd = NP(EW);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public int lc() {
        return 0;
    }

    public abstract void oIF();

    public void seu() {
    }

    private int NP(Activity activity) {
        return activity.hashCode();
    }

    public void EW(String str) {
        this.dZO = str;
    }

    public com.bytedance.sdk.component.seu.Zd EW() {
        return this.lc;
    }

    public void NP(boolean z) {
        this.Jjt = z;
    }

    public void EW(dZO dzo) {
        this.YB = dzo;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public void EW(oIF oif) {
        this.seu = oif;
        if (EW() != null && EW().getWebView() != null) {
            if (TextUtils.isEmpty(this.dZO)) {
                this.seu.EW(102, "url is empty");
                return;
            }
            if (!this.ypP.rHn()) {
                if (!this.Jjt && !com.bytedance.sdk.component.adexpress.EW.NP.NP.EW(this.EW)) {
                    oIF oif2 = this.seu;
                    StringBuilder sb = new StringBuilder("data null is ");
                    sb.append(this.EW == null);
                    oif2.EW(103, sb.toString());
                    return;
                } else if (this.Jjt && !com.bytedance.sdk.component.adexpress.EW.NP.NP.lc(this.EW)) {
                    oIF oif3 = this.seu;
                    StringBuilder sb2 = new StringBuilder("choice ad data null is ");
                    sb2.append(this.EW == null);
                    oif3.EW(103, sb2.toString());
                    return;
                }
            } else if (lc() == 9 && !com.bytedance.sdk.component.adexpress.EW.NP.NP.NP(this.EW)) {
                oIF oif4 = this.seu;
                StringBuilder sb3 = new StringBuilder("data null is ");
                sb3.append(this.EW == null);
                oif4.EW(103, sb3.toString());
                return;
            }
            this.ypP.oA().EW(this.AJB);
            if (this.AJB) {
                try {
                    this.lc.dms();
                    this.ypP.oA();
                    com.bytedance.sdk.component.utils.YB.EW(this.lc.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                    return;
                } catch (Exception e) {
                    oA.EW().oA(this.lc);
                    oIF oif5 = this.seu;
                    oif5.EW(102, "load exception is " + e.getMessage());
                    return;
                }
            }
            com.bytedance.sdk.component.seu.Zd EW = EW();
            EW.dms();
            this.ypP.oA();
            EW.a_(this.dZO);
            return;
        }
        oIF oif6 = this.seu;
        StringBuilder sb4 = new StringBuilder("SSWebview null is ");
        sb4.append(EW() == null);
        sb4.append(" or Webview is null");
        oif6.EW(102, sb4.toString());
    }

    public void EW(boolean z) {
        this.dms = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.YB
    public void EW(final Wd wd) {
        if (wd == null) {
            if (this.seu != null) {
                this.seu.EW(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean lc = wd.lc();
        final float Zd = (float) wd.Zd();
        final float oA = (float) wd.oA();
        if (lc() == 0 && (Zd <= 0.0f || oA <= 0.0f)) {
            if (this.seu != null) {
                oIF oif = this.seu;
                oif.EW(105, "width is " + Zd + "height is " + oA);
                return;
            }
            return;
        }
        this.NP = lc;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            EW(wd, Zd, oA);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.oA.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    EW.this.EW(wd, Zd, oA);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(Wd wd, float f, float f2) {
        wd.YB();
        boolean z = this.NP;
        if (z && !this.dms) {
            EW(f, f2);
            EW(this.Zd);
            if (this.seu != null) {
                this.seu.EW(EW(), wd);
                return;
            }
            return;
        }
        if (!z) {
            oA.EW().oA(this.lc);
        }
        EW(wd.YB(), wd.AJB());
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.YB
    public void EW(View view, int i, com.bytedance.sdk.component.adexpress.lc lcVar) {
        dZO dzo = this.YB;
        if (dzo != null) {
            dzo.EW(view, i, lcVar);
        }
    }

    @UiThread
    private void EW(float f, float f2) {
        this.ypP.oA().oA();
        if (lc() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) EW().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            EW().setLayoutParams(layoutParams);
            return;
        }
        int EW = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.bTk, f);
        int EW2 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.bTk, f2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) EW().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(EW, EW2);
        }
        layoutParams2.width = EW;
        layoutParams2.height = EW2;
        EW().setLayoutParams(layoutParams2);
    }

    private void EW(int i, String str) {
        if (this.seu != null) {
            this.seu.EW(i, str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.EW
    public void EW(Activity activity) {
        if (this.Wd == 0 || activity == null || activity.hashCode() != this.Wd) {
            return;
        }
        Zd();
        AJB();
    }

    public void EW(JSONObject jSONObject) {
        this.EW = jSONObject;
    }
}
