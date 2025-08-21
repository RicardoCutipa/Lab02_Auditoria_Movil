package com.bytedance.sdk.openadsdk.component.reward.NP;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.Zd.NP;
import com.bytedance.sdk.openadsdk.activity.NP;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.EW.PS;
import com.bytedance.sdk.openadsdk.component.reward.EW.Wd;
import com.bytedance.sdk.openadsdk.component.reward.view.AJB;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.YB;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.List;
import java.util.Objects;
import o.e05;
/* loaded from: classes.dex */
public abstract class NP extends com.bytedance.sdk.openadsdk.component.reward.NP.EW {
    private com.bytedance.sdk.openadsdk.ypP.oA Jjt;
    public LinearLayout Wd;
    protected String YB;
    public com.bytedance.sdk.openadsdk.core.widget.NP dms;
    protected com.bytedance.sdk.openadsdk.core.NP.oA ypP;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(boolean z);
    }

    public NP(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew);
    }

    public View AJB() {
        com.bytedance.sdk.openadsdk.core.oA.oIF oif;
        if (this.NP.KW() != 5) {
            oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(this.EW.uZU);
            oif.setId(dms.PKB);
        } else {
            oif = null;
        }
        Objects.toString(oif);
        return oif;
    }

    public abstract void EW(FrameLayout frameLayout);

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.EW
    public void EW(com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np, rkJ rkj) {
        super.EW(np, rkj);
        if (this.EW.NP.EW()) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (ew.XN) {
                ew.MP.EW(false);
            }
        }
        if (rHn.UtC(this.EW.NP)) {
            this.EW.rkJ.ypP();
        }
    }

    public void Jjt() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        if (ew.oIF) {
            return;
        }
        ew.WDI.bTk();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        if (!ew2.yh || !(ew2.chG instanceof com.bytedance.sdk.openadsdk.activity.EW)) {
            ew2.Uo.oA(0);
        }
    }

    public boolean MsH() {
        return true;
    }

    public void Mw() {
        this.AJB.removeMessages(300);
    }

    public void PS() {
        if (!rHn.AJB(this.NP) || this.EW.MP.vWG()) {
            UtC();
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        if (ew == null) {
            return;
        }
        YB yb = ew.XS;
        if (yb != null) {
            yb.EW();
        }
        this.EW.EW();
    }

    public final void PVN() {
        String str;
        if (this.EW.uZU.isFinishing()) {
            return;
        }
        this.EW.MP.Jjt();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        if (ew.Zd) {
            str = "reward_endcard";
        } else {
            str = "fullscreen_endcard";
        }
        ew.MP.EW(this.Jjt, str, ew.qcH);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        ew2.rkJ.EW(this.Jjt, ew2.oKp);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
        ew3.MP.EW(str, ew3.qcH);
        this.EW.MP.oA();
    }

    public void Ps() {
        com.bytedance.sdk.openadsdk.component.reward.view.dZO dzo = this.EW.XiW;
        if (dzo != null) {
            dzo.bTk();
        }
        AJB ajb = this.EW.Uo;
        if (ajb != null) {
            ajb.Wd();
        }
        this.EW.rHn.rkJ();
        if (!oA()) {
            this.EW.AJB.get();
        }
        this.EW.MP.Mw();
        this.EW.rkJ.oIF(com.bytedance.sdk.openadsdk.component.reward.EW.dZO.EW);
        this.EW.Uo.ypP();
        this.EW.jio.lc();
        this.EW.PVN.NP();
        YB yb = this.EW.XS;
        if (yb != null) {
            yb.lc();
        }
    }

    public void UtC() {
        int i;
        if (this.EW.AJB.get()) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (!ew.oIF && ew.phC.getAndSet(false) && ((i = this.EW.dZO) >= 0 || i == -1)) {
                Message obtain = Message.obtain();
                obtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
                obtain.arg1 = ew2.dZO;
                ew2.pi.sendMessage(obtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
        if (ew3.seu > 0 && ew3.Ps.getAndSet(false)) {
            Message obtain2 = Message.obtain();
            obtain2.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = this.EW;
            obtain2.arg1 = ew4.seu;
            ew4.pi.sendMessage(obtain2);
        }
    }

    public void Wd() {
        com.bytedance.sdk.openadsdk.core.widget.NP np = this.dms;
        if (np != null && np.isShowing()) {
            this.dms.dismiss();
        }
    }

    public void XiW() {
        UtC utC;
        if (!bTk() && ((this instanceof oIF) || (this instanceof dZO))) {
            this.EW.MsH.NP();
            return;
        }
        if (!this.seu.EW(this.oA.seu(), false)) {
            this.AJB.removeMessages(300);
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (ew.yh) {
                com.bytedance.sdk.openadsdk.activity.bTk btk = ew.chG;
                if (btk instanceof com.bytedance.sdk.openadsdk.activity.EW) {
                    ((com.bytedance.sdk.openadsdk.activity.EW) btk).phC();
                }
            }
            EW(NP.C0138NP.EW);
            PS ps = this.oA;
            ps.EW(!ps.PVN(), 4);
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        if (ew2 != null && (utC = ew2.NP) != null && ew2.XS != null && utC.PKB()) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
            ew3.XS.EW(ew3.rHn.fg());
        }
    }

    public void YB() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        ew.PVN.EW(ew.Zd);
        this.EW.Uo.NP();
        this.EW.jio.EW();
        if (!this.EW.NP.ZdT()) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
            if (ew2.oIF && TextUtils.isEmpty(UtC.EW(ew2.kso, this.NP))) {
                ypP();
            }
            this.EW.MP.EW();
            this.EW.xW.EW();
        }
        this.EW.rkJ.Jjt();
        this.EW.WDI.EW();
        if (rHn.oIF(this.EW.NP)) {
            com.bytedance.sdk.component.seu.Zd AJB = this.EW.MP.AJB();
            if (AJB != null) {
                AJB.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
            this.EW.MP.YB().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.EW.WDI.lc(true);
            if (rHn.UtC(this.EW.NP)) {
                this.EW.Uo.Zd();
                jio.EW((View) AJB, 4);
                jio.EW((View) this.EW.MP.YB(), 0);
            }
        }
        if (rHn.bTk(this.EW.NP)) {
            this.EW.Uo.Zd();
            jio.EW((View) this.EW.MP.AJB(), 4);
        }
        if (!Mw.lc(this.EW.NP) && !Mw.NP(this.EW.NP) && !Mw.Zd(this.EW.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
            AJB ajb = ew3.Uo;
            int lc = jio.lc(ew3.kso, ew3.Jd);
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = this.EW;
            ajb.EW(lc, jio.lc(ew4.kso, ew4.ltG));
            this.EW.fH.EW();
            if (rHn.UtC(this.EW.NP)) {
                this.EW.MP.EW(true);
                this.EW.MP.oA();
                EW(false, false, false, NP.C0138NP.lc);
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew5 = this.EW;
            if (ew5.QK) {
                ew5.Uo.EW(0);
            }
        }
    }

    public EW Zd() {
        return null;
    }

    public abstract boolean bTk();

    public RFEndCardBackUpLayout dZO() {
        return new RFEndCardBackUpLayout(this.EW.kso);
    }

    public void dms() {
    }

    public void du() {
    }

    public void fH() {
        this.EW.WDI.lc();
        this.EW.WDI.oA(true);
    }

    public void fg() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        if (ew == null) {
            return;
        }
        ew.XDO = false;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        boolean z = ew2.XDO;
        boolean z2 = ew2.oKp;
        if (!ew2.YB.get()) {
            this.EW.rHn.AJB();
        }
        Mw();
        this.EW.MP.phC();
        this.EW.rkJ.Mw();
        this.EW.Ps.set(true);
        if (this.EW.AJB.get()) {
            this.EW.phC.set(true);
        }
        YB yb = this.EW.XS;
        if (yb != null) {
            yb.NP();
        }
        this.EW.NP();
    }

    public abstract boolean oA();

    public abstract void oIF();

    public void phC() {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        if (ew == null) {
            return;
        }
        AJB ajb = ew.Uo;
        if (ajb != null) {
            ajb.Mw();
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        boolean z = ew2.oKp;
        ew2.DF.EW();
        DeviceUtils.oIF();
        this.EW.MP.fg();
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
        if (ew3.oKp) {
            ew3.uZU.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.NP.NP.2
                @Override // java.lang.Runnable
                public void run() {
                    if (NP.this.EW.DF.EW() > 0) {
                        NP.this.EW.DF.EW(false);
                    }
                }
            });
        }
    }

    public void rHn() {
        int du;
        com.bytedance.sdk.openadsdk.component.reward.EW.dZO dzo;
        Wd wd;
        if (com.bytedance.sdk.openadsdk.core.PS.Zd().phC(String.valueOf(this.EW.bTk)) == 1) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (ew.Zd) {
                if (rHn.lc(ew.NP)) {
                    du = com.bytedance.sdk.openadsdk.core.PS.Zd().EW(String.valueOf(this.EW.bTk), true);
                } else {
                    du = com.bytedance.sdk.openadsdk.core.PS.Zd().AJB(String.valueOf(this.EW.bTk));
                }
            } else if (rHn.lc(ew.NP)) {
                du = com.bytedance.sdk.openadsdk.core.PS.Zd().EW(String.valueOf(this.EW.bTk), false);
            } else {
                du = com.bytedance.sdk.openadsdk.core.PS.Zd().du(String.valueOf(this.EW.bTk));
            }
            AJB ajb = this.EW.Uo;
            if (ajb != null && ajb.seu()) {
                AJB ajb2 = this.EW.Uo;
                if (ajb2 != null) {
                    ajb2.AJB().performClick();
                }
            } else if ((!this.EW.AJB.get() || rHn.lc(this.EW.NP)) && du != -1) {
                PS ps = this.EW.rHn;
                if (((ps != null && ps.dZO() >= du * 1000) || ((dzo = this.EW.rkJ) != null && dzo.Zd(du))) && (wd = this.EW.WDI) != null) {
                    wd.Zd();
                }
            }
        }
    }

    public void rkJ() {
        this.ypP = this.EW.MsH.lc();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x00fb, code lost:
        if (r2.EW == 1) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View seu() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.NP.NP.seu():android.view.View");
    }

    public void ypP() {
        LinearLayout linearLayout = (LinearLayout) this.EW.vWG.findViewById(dms.dms);
        this.Wd = linearLayout;
        jio.EW((View) linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        ew.sq = new com.bytedance.sdk.openadsdk.common.dms(ew.uZU, ew.NP, "landingpage_endcard");
        this.EW.sq.lc().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.NP.NP.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NP.this.EW.Uo.AJB().performClick();
            }
        });
        this.Wd.addView(this.EW.sq.oA(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
        ew2.MP.EW(ew2.sq);
    }

    public void EW(com.bytedance.sdk.openadsdk.component.reward.view.oIF oif) {
        EW(oif, this.EW);
    }

    public void EW(boolean z, boolean z2, boolean z3, int i) {
        this.EW.jio.EW(z, z2, z3, this, i);
    }

    public void EW(int i) {
        this.oA.dms();
        EW(false, true, false, i);
        if (this.EW.Zd) {
            this.seu.EW(10000);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.ypP.oA oAVar) {
        this.Jjt = oAVar;
        lc();
        if (!this.EW.NP.ZdT() && MsH()) {
            PVN();
        }
        if (MsH()) {
            this.EW.jio.NP();
        }
        if (Mw.lc(this.EW.NP) || Mw.Zd(this.EW.NP)) {
            this.AJB.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        ew.Uo.EW(ew.FEW == 100.0f);
        rkJ();
        oIF();
    }

    public void EW(Message message) {
        PS ps;
        int i = message.what;
        if (i == 1) {
            fH();
        } else if (i == 300) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (ew.yh) {
                com.bytedance.sdk.openadsdk.activity.bTk btk = ew.chG;
                if (btk instanceof com.bytedance.sdk.openadsdk.activity.EW) {
                    ((com.bytedance.sdk.openadsdk.activity.EW) btk).phC();
                    if (this.EW.NP.Pfm() != null || this.EW.NP.Pfm().EW() == null) {
                    }
                    this.EW.NP.Pfm().EW().EW(com.bytedance.sdk.openadsdk.core.dms.EW.EW.GENERAL_LINEAR_AD_ERROR);
                    return;
                }
            }
            EW(NP.C0138NP.NP);
            this.EW.rHn.EW(!ps.PVN(), 1 ^ this.EW.rHn.PVN());
            if (this.EW.NP.Pfm() != null) {
            }
        } else if (i == 400) {
            this.EW.rHn.dms();
            EW(false, true, false, 3);
        } else if (i == 500) {
            if (!rHn.oIF(this.EW.NP)) {
                this.EW.WDI.lc(false);
            }
            com.bytedance.sdk.component.seu.Zd AJB = this.EW.MP.AJB();
            if (AJB != null && AJB.getWebView() != null) {
                AJB.seu();
                AJB.getWebView().resumeTimers();
            }
            if (this.EW.MP.AJB() != null) {
                this.EW.MP.EW(1.0f);
                this.EW.Uo.EW(1.0f);
            }
            if (!this.EW.NP.oO() && this.EW.rHn.NP() && this.EW.UtC.get()) {
                this.EW.rHn.dms();
            }
        } else if (i == 600) {
            Jjt();
        } else if (i == 700) {
            int i2 = message.arg1;
            if (this.EW.phC.get()) {
                return;
            }
            if (i2 > 0) {
                this.EW.WDI.NP();
                this.EW.WDI.EW((i2 / 1000) + "s");
                this.EW.WDI.oA(false);
                Message obtain = Message.obtain();
                obtain.what = 700;
                obtain.arg1 = i2 - 1000;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
                ew2.dZO -= 1000;
                this.AJB.sendMessageDelayed(obtain, 1000L);
                return;
            }
            this.AJB.removeMessages(700);
            if (rHn.seu(this.NP)) {
                if (!this.EW.rkJ.oIF() && this.EW.MP.UtC()) {
                    fH();
                    return;
                } else {
                    Jjt();
                    return;
                }
            }
            Jjt();
        } else if (i != 800) {
            if (i == 900 && !this.EW.Ps.get()) {
                int i3 = message.arg1;
                double MsH = this.EW.rHn.MsH();
                EW(i3, (long) (1000.0d * MsH));
                if (i3 > 0) {
                    this.EW.WDI.NP();
                    this.EW.WDI.EW((i3 / 1000) + "s");
                    this.EW.WDI.oA(false);
                    Message obtain2 = Message.obtain();
                    obtain2.what = 900;
                    int i4 = i3 - 1000;
                    obtain2.arg1 = i4;
                    this.EW.seu = i4;
                    this.AJB.sendMessageDelayed(obtain2, 1000L);
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
                    if (ew3.yh) {
                        com.bytedance.sdk.openadsdk.activity.bTk btk2 = ew3.chG;
                        if (!(btk2 instanceof com.bytedance.sdk.openadsdk.activity.EW) || MsH <= 0.0d) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.activity.EW) btk2).EW((float) (1.0d - ((i3 / 1000.0f) / MsH)));
                        return;
                    }
                    return;
                }
                this.AJB.removeMessages(900);
                Jjt();
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew4 = this.EW;
                com.bytedance.sdk.openadsdk.activity.bTk btk3 = ew4.chG;
                if (ew4.yh && (btk3 instanceof com.bytedance.sdk.openadsdk.activity.EW)) {
                    btk3.fH().EW(btk3, new NP.oA(5, this.EW));
                }
            }
        } else {
            if (!rHn.oIF(this.EW.NP)) {
                this.EW.WDI.lc(false);
            }
            this.EW.Uo.EW(1.0f);
            if (!this.EW.NP.oO() && this.EW.rHn.NP() && this.EW.UtC.get()) {
                this.EW.rHn.dms();
            }
        }
    }

    private void EW(long j, long j2) {
        long j3 = j2 - j;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        Activity activity = ew.uZU;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).EW(j3, j2);
            return;
        }
        com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np = ew.qcH;
        if (np instanceof com.bytedance.sdk.openadsdk.activity.oA) {
            ((com.bytedance.sdk.openadsdk.activity.oA) np).EW(j3, j2);
        }
    }

    public static void EW(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        final com.bytedance.sdk.openadsdk.core.oA.Zd zd;
        Context context = frameLayout.getContext();
        if (ew.XN) {
            com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
            lcVar.setId(dms.AJB);
            frameLayout.addView(lcVar, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout EW2 = EW(context);
            String str = "";
            if (UtC.oA(ew.NP)) {
                e05 kso = ew.NP.kso();
                if (kso != null) {
                    str = kso.a();
                }
            } else {
                List<Jjt> FEW = ew.NP.FEW();
                if (FEW != null && !FEW.isEmpty()) {
                    str = FEW.get(0).EW();
                }
            }
            if (TextUtils.isEmpty(str)) {
                zd = null;
            } else {
                zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
                int i = dms.Lac;
                zd.setId(i);
                zd.setTag(i, str);
                zd.setScaleType(ImageView.ScaleType.CENTER_CROP);
                EW2.addView(zd);
            }
            lcVar.addView(EW2);
            View lcVar2 = new com.bytedance.sdk.openadsdk.component.reward.view.lc(context);
            lcVar2.setId(dms.ypP);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(lcVar2, layoutParams);
            lcVar2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.NP.NP.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View findViewById = com.bytedance.sdk.openadsdk.component.reward.EW.EW.this.vWG.findViewById(520093757);
                    if (findViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View findViewById2 = com.bytedance.sdk.openadsdk.component.reward.EW.EW.this.vWG.findViewById(dms.bv);
                    if (findViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = findViewById2.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    View findViewById3 = com.bytedance.sdk.openadsdk.component.reward.EW.EW.this.vWG.findViewById(dms.cl);
                    if (findViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams4 = findViewById3.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = zd;
                    if (zd2 != null) {
                        ViewGroup.LayoutParams layoutParams5 = zd2.getLayoutParams();
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                            zd.setLayoutParams(layoutParams5);
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
            oAVar.setId(dms.dms);
            oAVar.setOrientation(1);
            oAVar.setVisibility(8);
            frameLayout.addView(oAVar, new FrameLayout.LayoutParams(-1, -1));
        }
        if (ew.ktR) {
            View zd2 = new com.bytedance.sdk.component.seu.Zd(context, true);
            zd2.setId(dms.Wd);
            zd2.setLayerType(2, null);
            zd2.setVisibility(4);
            frameLayout.addView(zd2, new FrameLayout.LayoutParams(-1, -1));
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(dms.Jjt);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (rHn.NP(ew.NP)) {
                View lcVar3 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
                lcVar3.setId(dms.irZ);
                lcVar3.setVisibility(4);
                frameLayout.addView(lcVar3, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        View zd3 = new com.bytedance.sdk.component.seu.Zd(context, true);
        zd3.setId(dms.Mw);
        zd3.setVisibility(8);
        frameLayout.addView(zd3, new FrameLayout.LayoutParams(-1, -1));
    }

    public static FrameLayout EW(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar.setId(dms.YB);
        lcVar.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        lcVar.setLayoutParams(layoutParams);
        return lcVar;
    }
}
