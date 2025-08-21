package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.webkit.DownloadListener;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO {
    public static int EW = 0;
    public static int NP = 1;
    public static int lc = 2;
    private final boolean Zd;
    @Nullable
    private seu bTk;
    @Nullable
    private AJB oA;

    public dZO(EW ew, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        AJB ajb;
        boolean DQ = utC.DQ();
        this.Zd = DQ;
        if (DQ) {
            if (rHn.bTk(utC)) {
                ajb = new oIF(ew);
            } else {
                ajb = new AJB(ew);
            }
            this.oA = ajb;
            return;
        }
        this.bTk = new seu(ew);
    }

    public void AJB() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.oA();
        }
    }

    public boolean EW() {
        seu seuVar = this.bTk;
        return seuVar != null && seuVar.PS();
    }

    public void Jjt() {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.EW();
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW();
        }
    }

    public void Mw() {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.oA();
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.ypP();
        }
    }

    public float NP() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.AJB();
        }
        return 0.0f;
    }

    public void PS() {
        AJB ajb = this.oA;
        if (ajb != null) {
            ajb.YB();
        }
    }

    public void UtC() {
        AJB ajb = this.oA;
        if (ajb != null) {
            ajb.lc();
        }
    }

    public void Wd() {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.dZO();
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.dms();
        }
    }

    public com.bytedance.sdk.openadsdk.ypP.Zd YB() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.Wd();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.du.dZO Zd() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.UtC();
        }
        return null;
    }

    public void bTk() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.oIF();
        }
    }

    public void dZO() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.NP();
        }
    }

    public void dms() {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.Zd();
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.YB();
        }
    }

    public boolean lc() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.Mw();
        }
        return true;
    }

    public void oA() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.bTk();
        }
    }

    public boolean oIF() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.Jjt();
        }
        return false;
    }

    public long seu() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.seu();
        }
        return 0L;
    }

    public void ypP() {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.Zd();
        }
    }

    public void EW(int i) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.NP(i);
        }
    }

    public int NP(int i) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.Zd(i);
        }
        return 0;
    }

    public void Zd(boolean z) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.Zd(z);
        }
    }

    public void bTk(int i) {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.NP(i);
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.bTk(i);
        }
    }

    public boolean dZO(int i) {
        if (this.Zd && i == NP) {
            AJB ajb = this.oA;
            if (ajb != null) {
                return ajb.AJB();
            }
            return false;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            return seuVar.dZO();
        }
        return false;
    }

    public void lc(int i) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.lc(i);
        }
    }

    public void oA(boolean z) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.oA(z);
        }
    }

    public void oIF(int i) {
        AJB ajb;
        if (this.Zd && i != lc && (ajb = this.oA) != null) {
            ajb.bTk();
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar == null || i == NP) {
            return;
        }
        seuVar.lc();
    }

    public void EW(boolean z) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.NP(z);
        }
    }

    public void NP(boolean z) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.bTk(z);
        }
    }

    public boolean Zd(int i) {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                return ajb.seu();
            }
        } else {
            seu seuVar = this.bTk;
            if (seuVar != null && seuVar.seu() - this.bTk.AJB() >= i) {
                return true;
            }
        }
        return false;
    }

    public void lc(boolean z) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(z);
        }
    }

    public void oA(int i) {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.EW(i);
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(i);
        }
    }

    public void EW(JSONObject jSONObject) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(jSONObject);
        }
    }

    public void NP(String str) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.NP(str);
        }
    }

    public void lc(String str) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(str);
        }
    }

    public void EW(int i, com.bytedance.sdk.openadsdk.core.model.UtC utC, boolean z) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(i, utC, z);
        }
    }

    public void bTk(boolean z) {
        AJB ajb = this.oA;
        if (ajb != null) {
            ajb.lc(z);
        }
    }

    public void EW(DownloadListener downloadListener) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(downloadListener);
        }
    }

    public void EW(String str) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.lc(str);
        }
    }

    public void EW(int i, String str, String str2) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(i, str, str2);
        }
    }

    public void EW(boolean z, String str, int i) {
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(z, str, i);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.oA oAVar) {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.EW(oAVar);
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(oAVar);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.ypP.oA oAVar, boolean z) {
        if (this.Zd) {
            AJB ajb = this.oA;
            if (ajb != null) {
                ajb.NP(z);
                return;
            }
            return;
        }
        seu seuVar = this.bTk;
        if (seuVar != null) {
            seuVar.EW(oAVar, z);
        }
    }
}
