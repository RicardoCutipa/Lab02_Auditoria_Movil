package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Zd.NP;
import com.bytedance.sdk.openadsdk.activity.NP;
import com.bytedance.sdk.openadsdk.component.reward.EW.PS;
import com.bytedance.sdk.openadsdk.component.reward.EW.YB;
import com.bytedance.sdk.openadsdk.component.reward.EW.oA;
import com.bytedance.sdk.openadsdk.component.reward.view.dZO;
import com.bytedance.sdk.openadsdk.core.Wd.Zd.EW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.fg;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import o.f05;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class EW extends bTk implements rkJ.EW, oA.EW, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP {
    protected final rkJ EW;
    private boolean Jjt;
    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.NP.NP NP;
    private boolean Wd;
    protected int Zd;
    private int bTk;
    private int dms;
    protected com.bytedance.sdk.openadsdk.component.reward.EW.EW lc;
    private final AtomicBoolean oA;
    private Bundle oIF;

    public EW(NP np, UtC utC, int i) {
        super(np, utC, i);
        this.EW = new rkJ(Looper.getMainLooper(), this);
        this.oA = new AtomicBoolean(false);
        this.bTk = 1;
        this.dms = 0;
        this.Wd = false;
    }

    private boolean DF() {
        if (this.lc.AJB.get() && this.lc.oIF) {
            return false;
        }
        if (this.dZO.EW()) {
            return this.lc.AJB.get();
        }
        return true;
    }

    private void MP() {
        if (!this.dZO.EW() || this.Wd) {
            return;
        }
        this.Wd = true;
        EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.EW.2
            @Override // java.lang.Runnable
            public void run() {
                EW ew = EW.this;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = ew.lc;
                com.bytedance.sdk.openadsdk.component.reward.EW.bTk btk = ew2.KW;
                float[] EW = ew2.PVN.EW(ew.bTk);
                EW ew3 = EW.this;
                btk.EW(EW, ew3, ew3.NP);
            }
        });
    }

    private void nY() {
        this.NP.EW(this.ypP);
        this.Zd = (int) this.lc.rHn.MsH();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew.yh) {
            EW(ew.MsH.oA());
            EW(this.lc.MsH.Zd());
        }
        lc();
        xW();
        if (this.lc.NP.Pfm() != null && this.lc.NP.Pfm().EW() != null) {
            this.lc.NP.Pfm().EW().EW(0L);
        }
    }

    private void rHn() {
        this.lc.vWG.EW(this.NP);
        this.NP.EW(this, this.EW);
        this.NP.YB();
    }

    private void xW() {
        if (!this.dZO.EW()) {
            if (rHn.UtC(this.lc.NP)) {
                EW(false, NP.C0138NP.lc);
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
            if (np != null) {
                np.EW(this.lc.Uo.bTk());
                this.NP.XiW();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final View AJB() {
        return this.lc.rHn.nY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public abstract void EW(Bundle bundle);

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void Jjt() {
        super.Jjt();
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.Ps();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.oA.EW
    public void Mw() {
        lc oA;
        NP fH = fH();
        if (fH != null && (oA = fH.oA()) != null) {
            oA.oA();
        }
    }

    public abstract void NP();

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void NP(Activity activity) {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np;
        super.NP(activity);
        if (this.lc == null || (np = this.NP) == null) {
            return;
        }
        np.PS();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        ew.XDO = true;
        ew.PVN.NP(this.EW);
        if (DF()) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
            ew2.WDI.EW(ew2.NP.YG());
        }
        this.lc.Uo.Jjt();
        this.lc.MP.Ps();
        this.lc.rkJ.dms();
        if (this.NP.NP()) {
            this.lc.rHn.EW(this.NP);
            this.lc.rHn.EW(false, this, this.dms != 0);
        }
        this.dms++;
        MP();
        dZO dzo = this.lc.XiW;
        if (dzo != null) {
            dzo.oIF();
        }
        this.lc.PVN.EW(this.EW);
        this.NP.du();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void PS() {
        super.PS();
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np != null) {
            np.rHn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public com.bytedance.sdk.openadsdk.component.reward.EW.EW Ps() {
        return this.lc;
    }

    public void UtC() {
        com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW = UtC.EW(CacheDirFactory.getICacheDir(this.dZO.eg()).EW(), this.dZO);
        EW.EW("material_meta", this.dZO);
        EW.EW("ad_slot", this.dZO.DF());
        com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(EW, new f05() { // from class: com.bytedance.sdk.openadsdk.activity.EW.3
            @Override // o.j02.a
            public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i) {
            }

            @Override // o.j02.a
            public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i, String str) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void Wd() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void YB() {
        if (this.lc.Wd.getAndSet(true) && !rHn.lc(this.lc.NP)) {
            return;
        }
        this.lc.MsH.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void Zd() {
        KW();
        this.lc.NP.by();
        this.lc.NP.EW(true);
        if (UtC.oA(this.lc.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
            UtC utC = ew.NP;
            com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, ew.oA, utC.pW());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void bTk() {
        if (!this.oA.compareAndSet(false, true)) {
            return;
        }
        fg.EW("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
        oIF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void dZO() {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.dms();
    }

    public final void dms() {
        this.EW.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public boolean du() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew != null && ew.rHn.fH()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public String fg() {
        return this.lc.Yx;
    }

    public abstract void lc();

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void lc(Activity activity) {
        super.lc(activity);
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.phC();
    }

    public final void oA() {
        Message message = new Message();
        message.what = 400;
        if (this.dZO.oO()) {
            EW(10000);
        }
        this.EW.sendMessageDelayed(message, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
    }

    public abstract void oIF();

    public void phC() {
        fH().EW(this, NP(NP.C0138NP.NP));
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public final void seu() {
        this.lc.rHn.KW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void ypP() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void EW(Activity activity, Bundle bundle) {
        this.oIF = bundle;
        super.EW(activity, bundle);
        EW(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void Zd(Activity activity) {
        super.Zd(activity);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew == null) {
            return;
        }
        ew.MP.MP();
        com.bytedance.sdk.openadsdk.utils.lc.EW(activity, this.lc.NP);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final void oA(Activity activity) {
        super.oA(activity);
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.fg();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public final View EW() {
        return this.lc.vWG;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void EW(Activity activity, NP.oA oAVar) {
        super.EW(activity, oAVar);
        this.bTk = this.dZO.Prr();
        EW(this.dZO, this.oIF);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew.yh && this.seu > 0) {
            ew.oKp = oAVar.Zd;
        }
        try {
            rHn();
            nY();
        } catch (Throwable th) {
            ypP.EW("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.Wd.lc.NP();
            XiW();
        }
    }

    private void EW(UtC utC, Bundle bundle) {
        Activity rkJ = rkJ();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = new com.bytedance.sdk.openadsdk.component.reward.EW.EW(rkJ, this.EW, utC, this, 1);
        this.lc = ew;
        ew.yh = fH().EW();
        this.lc.Gx = fH().dZO();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
        ew2.chG = this;
        ew2.DF = fH().UtC();
        Intent intent = rkJ.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.EW.NP.EW(this.lc, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.EW.NP.EW(intent, this.lc);
            utC.EW(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.lc.eUA) {
            NP();
        }
        com.bytedance.sdk.openadsdk.component.reward.NP.NP EW = com.bytedance.sdk.openadsdk.component.reward.NP.bTk.EW(this.lc);
        this.NP = EW;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.lc;
        ew3.gJT = EW;
        ew3.jio.EW(this);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = this.lc;
        if (ew4.yh) {
            ew4.rHn.EW(new EW.InterfaceC0150EW() { // from class: com.bytedance.sdk.openadsdk.activity.EW.1
                @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.InterfaceC0150EW
                public void EW(int i) {
                    NP fH = EW.this.fH();
                    if (fH == null) {
                        return;
                    }
                    fH.EW(i);
                }
            });
            fH().dZO().setShowSound(UtC.oA(utC));
        }
        com.bytedance.sdk.openadsdk.utils.ypP.EW(this.lc);
        Objects.toString(this.NP);
    }

    public NP.oA NP(int i) {
        NP.oA oAVar = new NP.oA(i, this.lc);
        oAVar.Zd = this.lc.oKp;
        return oAVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void NP(boolean z) {
        YB yb;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew != null && (yb = ew.MsH) != null) {
            yb.NP(z);
            this.lc.MsH.lc(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.lc;
        if (ew2 != null) {
            com.bytedance.sdk.openadsdk.component.reward.NP.NP np = ew2.gJT;
            if (np instanceof com.bytedance.sdk.openadsdk.component.reward.NP.oA) {
                ((com.bytedance.sdk.openadsdk.component.reward.NP.oA) np).NP(z);
            }
        }
    }

    private void EW(com.bytedance.sdk.openadsdk.core.NP.NP np) {
        if (np != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("ad_show_order", Integer.valueOf(this.seu + 1));
            np.EW(hashMap);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void EW(Activity activity) {
        super.EW(activity);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        if (ew == null) {
            return;
        }
        ew.PVN.EW();
    }

    public final void EW(boolean z, int i) {
        EW(z, false, i);
    }

    public final void EW(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        ew.jio.EW(z, z2, false, ew.gJT, i);
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public final void EW(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np = this.NP;
        if (np == null) {
            return;
        }
        np.EW(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public void EW(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || fH() == null) {
            return;
        }
        fH().NP(this, NP(7));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.oA.EW
    public void EW(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.NP.NP np, int i) {
        EW(z, z2, z3, i);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bTk
    public void EW(bTk btk, bTk btk2, NP.oA oAVar) {
        super.EW(btk, btk2, oAVar);
        if (btk == this && (btk2 instanceof lc)) {
            int i = oAVar.NP;
            if (i == 3) {
                PS ps = this.lc.rHn;
                ps.EW(!ps.PVN(), 2);
            } else if (i == 6) {
                PS ps2 = this.lc.rHn;
                ps2.EW(!ps2.PVN(), !this.lc.rHn.PVN());
            } else if (i == 5 && !UtC.oA(this.lc.NP) && oAVar.oA) {
                this.lc.rHn.EW(ActionType.SKIP, true);
            }
            this.lc.WDI.EW(false);
            this.lc.WDI.Zd(false);
        }
        if (btk2.seu != 0 || this.seu == 0) {
            return;
        }
        this.dZO.seu(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        Map<String, Object> Fs = this.dZO.Fs();
        if (Fs != null) {
            Fs.put(BidResponsed.KEY_PRICE, MBridgeConstans.ENDCARD_URL_TYPE_PL);
        }
    }

    public void EW(float f) {
        NP fH = fH();
        if (fH == null) {
            return;
        }
        fH.EW(f);
        if (this.Jjt || f < this.dZO.pZ() / 100.0f) {
            return;
        }
        this.Jjt = true;
        bTk seu = fH.seu();
        if (seu instanceof EW) {
            ((EW) seu).UtC();
        }
    }
}
