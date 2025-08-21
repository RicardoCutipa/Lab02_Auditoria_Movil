package com.bytedance.sdk.openadsdk.component.reward.NP;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.dms;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public class oIF extends NP {
    private final int Jjt;
    private ViewGroup Mw;
    private com.bytedance.sdk.openadsdk.component.reward.view.oA PS;
    private String UtC;

    public oIF(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew);
        this.UtC = "fullscreen_interstitial_ad";
        this.Jjt = this.NP.Gx();
    }

    private void DF() {
        Jjt jjt;
        List<Jjt> FEW = this.NP.FEW();
        if (FEW != null && FEW.size() > 0 && (jjt = FEW.get(0)) != null) {
            try {
                int NP = jjt.NP();
                int lc = jjt.lc();
                if (NP != 0 && lc != 0) {
                    this.PS.setRatio(NP / lc);
                    return;
                }
                int i = this.Jjt;
                if (i == 33) {
                    this.PS.setRatio(1.0f);
                } else if (i == 3) {
                    this.PS.setRatio(1.91f);
                } else {
                    this.PS.setRatio(0.56f);
                }
            } catch (Exception e) {
                ypP.EW("TTAD.RFTI", e.getMessage());
            }
        }
    }

    private void EW(ImageView imageView) {
        List<Jjt> FEW;
        Jjt jjt;
        UtC utC = this.NP;
        if (utC == null || (FEW = utC.FEW()) == null || FEW.size() <= 0 || (jjt = FEW.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.seu.Zd.EW(FEW.get(0)).lc(2).EW(com.bytedance.sdk.openadsdk.seu.lc.EW(this.NP, jjt.EW(), imageView));
    }

    private void KW() {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout frameLayout = new FrameLayout(this.EW.uZU);
        this.Mw = frameLayout;
        frameLayout.setId(dms.cl);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.Mw.setLayoutParams(layoutParams2);
        View YB = this.EW.Uo.YB();
        if (YB != null) {
            layoutParams2.bottomMargin = YB.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.oA oAVar = new com.bytedance.sdk.openadsdk.component.reward.view.oA(this.EW.uZU);
        this.PS = oAVar;
        oAVar.setId(dms.aKF);
        if (this.EW.NP.Prr() == 1) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -1);
        }
        layoutParams.gravity = 17;
        this.PS.setLayoutParams(layoutParams);
        this.Mw.addView(this.PS);
        nY();
    }

    private boolean MP() {
        UtC utC = this.NP;
        if (utC == null || utC.Ps() != 2) {
            return false;
        }
        return true;
    }

    private void NP(UtC utC) {
        if (utC != null && this.PS != null) {
            DF();
            EW((ImageView) this.PS);
        }
    }

    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk lc(UtC utC) {
        if (utC.ktR() == 4) {
            return new com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd(PS.EW(), utC, this.UtC);
        }
        return null;
    }

    private void nY() {
        if (this.Mw == null) {
            return;
        }
        EW((View) this.PS);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean bTk() {
        return MP();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean oA() {
        if (!MP() && !rHn.oIF(this.NP)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void oIF() {
        if (Mw.NP(this.NP)) {
            this.bTk.NP(8);
        }
        this.dZO.lc(false);
        this.dZO.Zd(false);
        if (this.NP.Ps() == 2) {
            this.dZO.EW(false);
            this.bTk.oA(8);
            return;
        }
        this.dZO.EW(this.NP.YG());
        if (this.EW.XN) {
            Message obtain = Message.obtain();
            obtain.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            int MsH = (int) (ew.rHn.MsH() * 1000.0d);
            ew.seu = MsH;
            obtain.arg1 = MsH;
            this.EW.pi.sendMessage(obtain);
        }
    }

    public void EW(View view) {
        if (view == null || this.EW.uZU == null || this.NP == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.NP.NP np = this.ypP;
        if (np == null) {
            Activity activity = this.EW.uZU;
            UtC utC = this.NP;
            String str = this.UtC;
            np = new com.bytedance.sdk.openadsdk.core.NP.EW(activity, utC, str, WDI.EW(str));
            np.EW(lc(this.NP));
            HashMap hashMap = new HashMap();
            if (rHn.UtC(this.NP)) {
                hashMap.put("click_scence", 3);
            } else {
                hashMap.put("click_scence", 1);
            }
            np.EW(hashMap);
        }
        Activity activity2 = this.EW.uZU;
        if (activity2 != null) {
            np.EW(activity2);
        }
        view.setOnTouchListener(np);
        view.setOnClickListener(np);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(FrameLayout frameLayout) {
        try {
            KW();
            NP(this.NP);
            frameLayout.addView(this.Mw);
        } catch (Exception e) {
            Log.e("TTAD.RFTI", "bindAd: ", e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(com.bytedance.sdk.openadsdk.component.reward.view.oIF oif) {
        if (Mw.NP(this.NP)) {
            lc.NP(oif);
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            ew.XS.EW((long) (ew.rHn.MsH() * 1000.0d));
        } else if (!Mw.lc(this.NP) && !Mw.Zd(this.NP)) {
            super.EW(oif);
        } else {
            lc.lc(oif);
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.EW;
            ew2.XS.EW((long) (ew2.rHn.MsH() * 1000.0d));
        }
    }

    public static boolean EW(UtC utC) {
        return !UtC.oA(utC) && utC.sZ() == 100.0f;
    }
}
