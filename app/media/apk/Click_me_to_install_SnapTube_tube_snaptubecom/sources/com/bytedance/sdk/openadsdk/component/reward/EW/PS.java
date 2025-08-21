package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.core.Wd.Zd.EW;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import o.e05;
import o.f02;
import o.ui9;
import o.vz1;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class PS {
    private final String AJB;
    private boolean Mw;
    private final EW PS;
    private boolean UtC;
    private String Wd;
    private long YB;
    final boolean Zd;
    ui9 bTk;
    private final com.bytedance.sdk.openadsdk.core.model.UtC dZO;
    private EW.InterfaceC0150EW du;
    private com.bytedance.sdk.openadsdk.Zd.oIF fg;
    boolean lc;
    private final Activity oIF;
    private FrameLayout seu;
    private long ypP;
    protected boolean EW = false;
    boolean NP = false;
    protected boolean oA = false;
    private int dms = -1;
    private HashSet<String> Jjt = new HashSet<>();

    public PS(EW ew) {
        this.PS = ew;
        this.oIF = ew.uZU;
        this.dZO = ew.NP;
        this.Zd = ew.Zd;
        this.AJB = ew.oA;
    }

    private void xW() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null && ui9Var.ypP() != null) {
            this.YB = this.bTk.oA();
            if (this.bTk.ypP().lc() || !this.bTk.ypP().NP()) {
                this.bTk.EW();
                this.bTk.lc();
                this.EW = true;
            }
        }
    }

    public void AJB() {
        try {
            if (NP()) {
                this.bTk.EW();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.NP("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage());
        }
    }

    public void DF() {
        ui9 ui9Var = this.bTk;
        if (ui9Var instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) {
            ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) ui9Var).jio();
        }
    }

    public void Jjt() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            ui9Var.EW();
        }
    }

    public void KW() {
        ui9 ui9Var = this.bTk;
        if (ui9Var instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) {
            ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) ui9Var).MP();
        }
    }

    public void MP() {
        ui9 ui9Var = this.bTk;
        if (ui9Var instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) {
            ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) ui9Var).Uo();
        }
    }

    public double MsH() {
        long Zd;
        com.bytedance.sdk.openadsdk.core.model.PS seu = this.dZO.seu();
        if (com.bytedance.sdk.openadsdk.core.model.Mw.lc(this.dZO) && seu != null) {
            Zd = seu.NP();
        } else if (com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.dZO) && seu != null) {
            Zd = seu.Zd();
        } else {
            e05 kso = this.dZO.kso();
            if (kso != null) {
                return kso.u() * kso.n();
            }
            return 0.0d;
        }
        return Zd;
    }

    public long Mw() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            return ui9Var.dZO();
        }
        return 0L;
    }

    public int PS() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            return ui9Var.AJB();
        }
        return 0;
    }

    public boolean PVN() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null && ui9Var.ypP() != null) {
            return this.bTk.ypP().EW();
        }
        return false;
    }

    public boolean Ps() {
        if (this.bTk != null) {
            return true;
        }
        return false;
    }

    public int UtC() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            return ui9Var.oIF();
        }
        return 0;
    }

    public void Wd() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            ui9Var.NP();
        }
    }

    public void XiW() {
        try {
            if (NP()) {
                this.oA = true;
                Jjt();
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        }
    }

    public long YB() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            return ui9Var.bTk();
        }
        return 0L;
    }

    public boolean Zd() {
        ui9 ui9Var = this.bTk;
        return (ui9Var == null || ui9Var.ypP() == null || !this.bTk.ypP().oIF()) ? false : true;
    }

    public boolean bTk() {
        return this.EW;
    }

    public long dZO() {
        return this.ypP;
    }

    public void dms() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            ui9Var.Zd();
        }
    }

    public long du() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            return ui9Var.dZO() + this.bTk.bTk();
        }
        return 0L;
    }

    public boolean fH() {
        return this.lc;
    }

    public long fg() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            return ui9Var.dZO();
        }
        return 0L;
    }

    public View nY() {
        ui9 ui9Var = this.bTk;
        if (ui9Var instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) {
            return (View) ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) ui9Var).WDI();
        }
        return null;
    }

    public boolean oA() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null && ui9Var.Mw()) {
            return true;
        }
        return false;
    }

    public long oIF() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            return ui9Var.oA();
        }
        return this.YB;
    }

    public boolean phC() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            if (ui9Var.ypP() != null) {
                vz1 ypP = this.bTk.ypP();
                if (ypP.oIF() || ypP.dZO()) {
                    ui9 ui9Var2 = this.bTk;
                    if (ui9Var2 instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) ui9Var2).xW();
                    }
                    return true;
                }
            } else if (bTk()) {
                EW(false);
                ui9 ui9Var3 = this.bTk;
                if (ui9Var3 instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) ui9Var3).xW();
                }
                return true;
            }
        }
        return false;
    }

    public boolean rHn() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null && ui9Var.ypP() == null) {
            return true;
        }
        return false;
    }

    public void rkJ() {
        ypP();
    }

    public long seu() {
        return this.YB;
    }

    public void ypP() {
        ui9 ui9Var = this.bTk;
        if (ui9Var == null) {
            return;
        }
        ui9Var.lc();
        this.bTk = null;
    }

    public com.bytedance.sdk.openadsdk.Zd.oIF EW() {
        return this.fg;
    }

    public boolean NP() {
        ui9 ui9Var = this.bTk;
        return (ui9Var == null || ui9Var.ypP() == null || !this.bTk.ypP().bTk()) ? false : true;
    }

    public void Zd(boolean z) {
        this.UtC = z;
        if (this.bTk instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) {
            if (z) {
                ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) this.bTk).NP(this.dZO.kso().n());
                return;
            }
            this.dZO.kso().b(1);
            ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) this.bTk).NP(1);
        }
    }

    public f02 lc() {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            if (ui9Var instanceof com.bytedance.sdk.openadsdk.component.reward.lc) {
                return ((com.bytedance.sdk.openadsdk.component.reward.lc) ui9Var).UtC();
            }
            return ui9Var.dms();
        }
        return null;
    }

    private void NP(long j, long j2) {
        int abs = (int) Math.abs(this.dms - j);
        int i = this.dms;
        if (i < 0 || abs > 500 || i > j2 || abs >= 500 || this.Jjt.contains(this.Wd)) {
            return;
        }
        if (this.dms > j) {
            com.bytedance.sdk.openadsdk.core.Wd.lc().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.PS.1
                @Override // java.lang.Runnable
                public void run() {
                    PS.this.XiW();
                    PS.this.PS.XiW.EW(PS.this.dms, PS.this.Wd);
                }
            }, abs);
        } else {
            XiW();
            this.PS.XiW.EW(this.dms, this.Wd);
        }
        this.Jjt.add(this.Wd);
    }

    public void EW(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.Zd.oIF oif) {
        if (this.Mw) {
            return;
        }
        this.Mw = true;
        this.seu = frameLayout;
        this.fg = oif;
        if (com.bytedance.sdk.openadsdk.core.model.UtC.oA(this.dZO)) {
            this.bTk = new com.bytedance.sdk.openadsdk.core.Wd.Zd.EW(this.oIF, this.seu, this.dZO, oif);
            Zd(this.UtC);
            EW.InterfaceC0150EW interfaceC0150EW = this.du;
            if (interfaceC0150EW != null) {
                ((com.bytedance.sdk.openadsdk.core.Wd.Zd.EW) this.bTk).EW(interfaceC0150EW);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.lc lcVar = new com.bytedance.sdk.openadsdk.component.reward.lc(this.dZO, oif);
        this.bTk = lcVar;
        EW.InterfaceC0150EW interfaceC0150EW2 = this.du;
        if (interfaceC0150EW2 != null) {
            lcVar.EW(interfaceC0150EW2);
        }
    }

    public void lc(boolean z) {
        this.lc = z;
    }

    public void NP(boolean z) {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            ui9Var.NP(z);
        }
    }

    public void NP(com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np) {
        if (!phC() || np == null) {
            return;
        }
        np.EW(seu(), true);
    }

    public void EW(com.bytedance.sdk.openadsdk.Zd.oIF oif) {
        this.fg = oif;
    }

    public void EW(long j, long j2) {
        this.ypP = j;
        NP(j, j2);
    }

    public void EW(int i, String str) {
        this.dms = i;
        this.Wd = str;
    }

    public void EW(long j) {
        this.YB = j;
    }

    public void EW(boolean z) {
        this.EW = z;
    }

    public void EW(int i, int i2) {
        if (this.bTk != null) {
            Jjt.EW ew = new Jjt.EW();
            ew.NP(YB());
            ew.lc(du());
            ew.EW(oIF());
            ew.EW(i);
            ew.NP(i2);
            com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.Zd(this.bTk.dms(), ew);
        }
    }

    public void EW(ui9.a aVar) {
        ui9 ui9Var = this.bTk;
        if (ui9Var != null) {
            ui9Var.EW(aVar);
        }
    }

    public void EW(String str, boolean z) {
        if (this.bTk != null) {
            long oIF = oIF();
            if (this.dZO.ck()) {
                oIF = this.PS.lc();
            }
            long j = oIF;
            JSONObject EW = WDI.EW(this.dZO, this.bTk.bTk(), this.bTk.ypP());
            try {
                EW.put("auto_click", z);
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(this.dZO, this.AJB, str, j, PS(), EW, this.fg);
            du();
            PS();
        }
        DF();
    }

    public boolean EW(long j, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        boolean z2 = false;
        if (Ps()) {
            if (com.bytedance.sdk.openadsdk.core.model.Mw.lc(this.PS.NP) || com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.PS.NP)) {
                return true;
            }
            if (!z || !rHn()) {
                EW(np);
            }
            try {
                z2 = EW(j, this.PS.oKp);
            } catch (Exception e) {
                Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
            }
            if (z2 && !z) {
                this.PS.MsH.EW(map);
            }
            return z2;
        }
        return false;
    }

    public void EW(com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        if (this.PS.AJB.get()) {
            return;
        }
        EW ew = this.PS;
        if (!ew.XDO || rHn.lc(ew.NP)) {
            return;
        }
        if ((!com.bytedance.sdk.openadsdk.core.model.UtC.oA(this.PS.NP) && com.bytedance.sdk.openadsdk.core.PS.Zd().dms(String.valueOf(this.PS.bTk)) == 1 && this.PS.XiW.Zd()) || com.bytedance.sdk.openadsdk.core.model.Mw.lc(this.PS.NP) || com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.PS.NP) || this.oA || !np.bTk()) {
            return;
        }
        this.PS.pi.removeMessages(300);
        Message obtain = Message.obtain();
        obtain.what = 300;
        this.PS.pi.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    private boolean EW(long j, boolean z) {
        if (this.bTk == null || this.dZO.kso() == null) {
            return false;
        }
        String EW = CacheDirFactory.getICacheDir(this.dZO.eg()).EW();
        File file = new File(EW, this.dZO.kso().p());
        if (file.exists() && file.length() > 0) {
            this.NP = true;
        }
        com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW2 = com.bytedance.sdk.openadsdk.core.model.UtC.EW(EW, this.dZO);
        EW2.NP(this.dZO.QK());
        EW2.EW(this.seu.getWidth());
        EW2.NP(this.seu.getHeight());
        EW2.lc(this.dZO.yh());
        EW2.EW(j);
        EW2.EW(z);
        if (this.PS.NP.EW() && !this.PS.XiW.dZO() && com.bytedance.sdk.openadsdk.core.model.UtC.oA(this.dZO)) {
            EW2.Zd = 1;
        }
        return this.bTk.EW(EW2);
    }

    public void EW(com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np) {
        try {
            this.oA = false;
            if (bTk()) {
                xW();
                NP(np);
            } else if (Zd()) {
                Wd();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void EW(boolean z, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np, boolean z2) {
        if (!z2 || z || this.oA) {
            return;
        }
        if (Zd()) {
            Wd();
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            return;
        }
        xW();
        NP(np);
        Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
    }

    public void EW(EW.InterfaceC0150EW interfaceC0150EW) {
        this.du = interfaceC0150EW;
    }
}
