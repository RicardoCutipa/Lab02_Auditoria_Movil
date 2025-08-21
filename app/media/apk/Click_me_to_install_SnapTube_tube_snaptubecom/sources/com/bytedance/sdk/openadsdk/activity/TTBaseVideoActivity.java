package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.Zd.NP;
import com.bytedance.sdk.openadsdk.component.reward.EW.YB;
import com.bytedance.sdk.openadsdk.component.reward.EW.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.fg;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements rkJ.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP {
    protected com.bytedance.sdk.openadsdk.ypP.oA AJB;
    public final String EW;
    com.bytedance.sdk.openadsdk.component.reward.EW.EW NP;
    private boolean YB;
    final rkJ Zd;
    int bTk;
    boolean dZO;
    private final AtomicBoolean dms;
    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.NP.NP lc;
    protected IListenerManager oA;
    int seu;
    private int ypP;

    public TTBaseVideoActivity() {
        String str;
        if (PS()) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        this.EW = str;
        this.Zd = new rkJ(Looper.getMainLooper(), this);
        this.YB = false;
        this.ypP = 0;
        this.seu = 1;
        this.dms = new AtomicBoolean(false);
        this.AJB = new com.bytedance.sdk.openadsdk.ypP.oA() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.ypP.oA
            public void EW() {
                TTBaseVideoActivity.this.Wd();
            }
        };
    }

    private void du() {
        setContentView(this.NP.vWG);
        this.NP.vWG.EW(this.lc);
        this.lc.EW(this, this.Zd);
        this.lc.YB();
    }

    private void fg() {
        this.lc.EW(this.AJB);
        this.bTk = (int) this.NP.rHn.MsH();
        Mw();
        lc();
        if (this.NP.NP.Pfm() != null && this.NP.NP.Pfm().EW() != null) {
            this.NP.NP.Pfm().EW().EW(0L);
        }
    }

    private boolean phC() {
        if (this.NP.AJB.get() && this.NP.oIF) {
            return false;
        }
        if (!(this instanceof TTFullScreenExpressVideoActivity) && !(this instanceof TTRewardExpressVideoActivity)) {
            return true;
        }
        return this.NP.AJB.get();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public View AJB() {
        return this.NP.rHn.nY();
    }

    public abstract void EW();

    public void EW(@NonNull Intent intent) {
    }

    public void Jjt() {
        this.Zd.removeMessages(400);
    }

    public abstract void Mw();

    public IListenerManager NP(int i) {
        if (this.oA == null) {
            this.oA = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().EW(i));
        }
        return this.oA;
    }

    public abstract boolean PS();

    public boolean UtC() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void YB() {
        if (this.NP.Wd.getAndSet(true) && !rHn.lc(this.NP.NP)) {
            return;
        }
        this.NP.MsH.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void bTk() {
        if (!this.dms.compareAndSet(false, true)) {
            return;
        }
        fg.EW("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
        oA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void dZO() {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.lc;
        if (np == null) {
            return;
        }
        np.dms();
    }

    public void dms() {
        Message message = new Message();
        message.what = 400;
        if (PS()) {
            EW(10000);
        }
        this.Zd.sendMessageDelayed(message, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.NP == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.rkJ.oA()) {
            jio.NP((Activity) this);
        }
        if (rHn.oIF(this.NP.NP) && !this.NP.AJB.get()) {
            ApmHelper.reportCustomError("invalid finish", Format.Fields.PLAYABLE, new RuntimeException());
        } else if (rHn.oA(this.NP.NP) && !this.NP.rkJ.dZO(dZO.NP)) {
            ApmHelper.reportCustomError("invalid finish", Format.Fields.PLAYABLE, new RuntimeException());
        }
    }

    public void lc() {
        if (rHn.lc(this.NP.NP)) {
            EW(false, NP.C0138NP.lc);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.lc;
        if (np != null) {
            np.EW(this.NP.Uo.bTk());
            this.lc.XiW();
        }
    }

    public abstract void oA();

    public void oIF() {
        if (!UtC() || this.YB) {
            return;
        }
        this.YB = true;
        getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = tTBaseVideoActivity.NP;
                com.bytedance.sdk.openadsdk.component.reward.EW.bTk btk = ew.KW;
                float[] EW = ew.PVN.EW(tTBaseVideoActivity.seu);
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                btk.EW(EW, tTBaseVideoActivity2, tTBaseVideoActivity2.lc);
            }
        });
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew == null) {
            return;
        }
        ew.PVN.EW();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np;
        if (this.NP != null && (np = this.lc) != null) {
            np.rHn();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew;
        super.onCreate(bundle);
        fg.EW("BVA", "onCreate ".concat(String.valueOf(this)));
        PS.NP(getApplicationContext());
        if (!Wd.oA()) {
            finish();
            return;
        }
        UtC EW = com.bytedance.sdk.openadsdk.component.reward.EW.NP.EW(getIntent(), bundle, this);
        if (EW == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.NP.EW(EW);
        this.seu = EW.Prr();
        EW(EW, bundle);
        if (bundle != null) {
            if (EW.uqo()) {
                this.dms.set(true);
            }
            if (EW.Sp() && (ew = this.NP) != null) {
                ew.dms.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
            if (ew2 != null) {
                ew2.MsH.oIF();
            }
        }
        try {
            du();
            fg();
        } catch (Throwable th) {
            ypP.EW("TTAD.BVA", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.Wd.lc.NP();
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fg.EW("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew != null && this.lc != null) {
            if (ew.AVU > 0 && ew.dms.get()) {
                String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.NP.AVU);
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
                com.bytedance.sdk.openadsdk.Zd.lc.EW(valueOf, ew2.NP, this.EW, ew2.rHn.EW());
                this.NP.AVU = 0L;
            }
            this.NP.nY.NP();
            this.Zd.removeCallbacksAndMessages(null);
            this.lc.Ps();
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this.NP.NP);
            final AdSlot DF = this.NP.NP.DF();
            if (!this.NP.rHn.fH() && DF != null && TextUtils.isEmpty(DF.getBidAdm())) {
                Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TTBaseVideoActivity.this.PS()) {
                            com.bytedance.sdk.openadsdk.component.reward.ypP.EW(PS.EW()).EW(DF);
                        } else {
                            com.bytedance.sdk.openadsdk.component.reward.oA.EW(PS.EW()).EW(DF);
                        }
                    }
                });
            }
            com.bytedance.sdk.openadsdk.utils.ypP.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        fg.EW("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.lc;
        if (np == null) {
            return;
        }
        np.fg();
    }

    @Override // android.app.Activity
    public void onRestart() {
        UtC utC;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew != null && (utC = ew.NP) != null) {
            if (this.oIF && !utC.TTc() && !TextUtils.isEmpty(UtC.EW(this, utC))) {
                finish();
            }
            if (utC.TTc()) {
                utC.oA(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np;
        boolean z;
        super.onResume();
        fg.EW("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.NP != null && (np = this.lc) != null) {
            np.PS();
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
            ew.XDO = true;
            ew.PVN.NP(this.Zd);
            if (phC()) {
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
                ew2.WDI.EW(ew2.NP.YG());
            }
            this.NP.Uo.Jjt();
            this.NP.MP.Ps();
            this.NP.rkJ.dms();
            if (this.lc.NP()) {
                this.NP.rHn.EW(this.lc);
                com.bytedance.sdk.openadsdk.component.reward.EW.PS ps = this.NP.rHn;
                if (this.ypP != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ps.EW(false, this, z);
            }
            this.ypP++;
            oIF();
            com.bytedance.sdk.openadsdk.component.reward.view.dZO dzo = this.NP.XiW;
            if (dzo != null) {
                dzo.oIF();
            }
            this.NP.PVN.EW(this.Zd);
            this.lc.du();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (ew.dms.get()) {
            this.NP.NP.dZO(true);
        }
        if (this.dms.get()) {
            this.NP.NP.irZ();
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.NP.EW(this.NP, bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        fg.EW("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew == null) {
            return;
        }
        ew.MP.MP();
        com.bytedance.sdk.openadsdk.utils.lc.EW(this, this.NP.NP);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        fg.EW("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.lc;
        if (np == null) {
            return;
        }
        np.phC();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        YB yb;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        if (ew != null && (yb = ew.MsH) != null) {
            yb.NP(z);
            this.NP.MsH.lc(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
        if (ew2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.NP.NP np = ew2.gJT;
            if (np instanceof com.bytedance.sdk.openadsdk.component.reward.NP.oA) {
                ((com.bytedance.sdk.openadsdk.component.reward.NP.oA) np).NP(z);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void seu() {
        this.NP.rHn.KW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void ypP() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(Bundle bundle) {
    }

    private void EW(UtC utC, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = new com.bytedance.sdk.openadsdk.component.reward.EW.EW(this, this.Zd, utC, this, 0);
        this.NP = ew;
        com.bytedance.sdk.openadsdk.component.reward.EW.NP.EW(ew, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            EW(intent);
            utC.EW(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.NP.eUA) {
            EW();
        }
        com.bytedance.sdk.openadsdk.component.reward.NP.NP EW = com.bytedance.sdk.openadsdk.component.reward.NP.bTk.EW(this.NP);
        this.lc = EW;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.NP;
        ew2.gJT = EW;
        com.bytedance.sdk.openadsdk.utils.ypP.EW(ew2);
        Objects.toString(this.lc);
    }

    public void EW(boolean z, int i) {
        EW(z, false, i);
    }

    public void EW(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.lc;
        if (np == null) {
            return;
        }
        np.EW(z, z2, false, i);
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.lc;
        if (np == null) {
            return;
        }
        np.EW(message);
    }
}
