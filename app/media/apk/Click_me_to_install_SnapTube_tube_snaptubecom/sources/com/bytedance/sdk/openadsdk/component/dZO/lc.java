package com.bytedance.sdk.openadsdk.component.dZO;

import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.core.NP.EW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import o.ui9;
/* loaded from: classes.dex */
public class lc implements EW.InterfaceC0146EW {
    private Context EW;
    private FrameLayout NP;
    private NP Zd;
    private UtC lc;
    private boolean oA = false;

    public lc(Context context) {
        this.EW = context.getApplicationContext();
    }

    public void AJB() {
        NP np = this.Zd;
        if (np != null) {
            np.NP();
        }
    }

    public void EW(FrameLayout frameLayout, UtC utC) {
        this.NP = frameLayout;
        this.lc = utC;
        this.Zd = new NP(this.EW, frameLayout, utC);
    }

    public boolean NP() {
        return this.oA;
    }

    public long Wd() {
        NP np = this.Zd;
        if (np != null) {
            return np.dZO() + this.Zd.bTk();
        }
        return 0L;
    }

    public void YB() {
        NP np = this.Zd;
        if (np == null) {
            return;
        }
        this.EW = null;
        np.lc();
        this.Zd = null;
    }

    public boolean Zd() {
        NP np = this.Zd;
        if (np != null && np.ypP() != null && this.Zd.ypP().bTk()) {
            return true;
        }
        return false;
    }

    public boolean bTk() {
        NP np = this.Zd;
        if (np != null && np.Mw()) {
            return true;
        }
        return false;
    }

    public void dZO() {
        try {
            if (oA()) {
                AJB();
            }
        } catch (Throwable th) {
            ypP.EW("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public long dms() {
        NP np = this.Zd;
        if (np != null) {
            return np.bTk();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.EW.InterfaceC0146EW
    public long getVideoProgress() {
        return ypP();
    }

    public boolean lc() {
        NP np = this.Zd;
        if (np != null && np.ypP() != null && this.Zd.ypP().NP()) {
            return true;
        }
        return false;
    }

    public boolean oA() {
        NP np = this.Zd;
        if (np != null && np.ypP() != null && this.Zd.ypP().oIF()) {
            return true;
        }
        return false;
    }

    public void oIF() {
        try {
            if (Zd()) {
                this.Zd.EW();
            }
        } catch (Throwable th) {
            ypP.EW("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage());
        }
    }

    public void seu() {
        NP np = this.Zd;
        if (np == null) {
            return;
        }
        np.lc();
        this.Zd = null;
    }

    public long ypP() {
        NP np = this.Zd;
        if (np != null) {
            return np.oA();
        }
        return 0L;
    }

    public boolean EW() {
        String str;
        if (Build.VERSION.SDK_INT >= 23) {
            str = CacheDirFactory.getICacheDir(0).NP();
        } else {
            try {
                str = com.bytedance.sdk.openadsdk.component.oIF.EW.EW();
            } catch (Throwable unused) {
                str = "";
            }
        }
        com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW = UtC.EW(str, this.lc);
        EW.NP(this.lc.QK());
        EW.EW(this.NP.getWidth());
        EW.NP(this.NP.getHeight());
        EW.lc(this.lc.yh());
        EW.EW(0L);
        EW.EW(true);
        return this.Zd.EW(EW);
    }

    public void EW(boolean z) {
        this.oA = z;
    }

    public void EW(ui9.a aVar) {
        NP np = this.Zd;
        if (np != null) {
            np.EW(aVar);
        }
    }

    public boolean EW(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.EW ew, UtC utC) {
        EW(frameLayout, utC);
        EW(ew);
        try {
            return EW();
        } catch (Throwable th) {
            ypP.EW("TTAppOpenVideoManager", "open_ad", "ttAppOpenAd playVideo error: " + th.getMessage());
            return false;
        }
    }

    public void EW(int i) {
        if (this.Zd != null) {
            Jjt.EW ew = new Jjt.EW();
            ew.EW(ypP());
            ew.lc(Wd());
            ew.NP(dms());
            ew.lc(i);
            ew.Zd(this.Zd.oIF());
            this.Zd.EW(ew);
        }
    }
}
