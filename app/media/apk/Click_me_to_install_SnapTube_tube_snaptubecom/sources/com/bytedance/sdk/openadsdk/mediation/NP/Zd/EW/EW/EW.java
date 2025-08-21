package com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc {
    private dZO EW;

    public EW(Context context, String str) {
        this.EW = new dZO(context, str);
    }

    public boolean AJB() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.NP();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd EW() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.bTk();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd NP() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.oIF();
        }
        return null;
    }

    @Nullable
    public View YB() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.lc();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String Zd() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.seu();
        }
        return "";
    }

    public Map<String, Object> dZO() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.oA();
        }
        return new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String lc() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.dZO();
        }
        return "undefined";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String oA() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.AJB();
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc
    public String oIF() {
        dZO dzo = this.EW;
        if (dzo != null) {
            return dzo.Zd();
        }
        return "";
    }

    public void seu() {
        dZO dzo = this.EW;
        if (dzo != null) {
            dzo.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW ew, lc lcVar) {
        super.EW(ew, lcVar);
        if (this.EW != null) {
            if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(this.EW.Zd(), 1) && lcVar != null) {
                lcVar.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40031, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40031)));
            } else if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().UtC()) {
                this.EW.EW(ew.Zd());
                this.EW.EW(bTk(), ew, lcVar);
            } else if (lcVar != null) {
                lcVar.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40032, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40032)));
            }
        }
    }

    public void EW(NP np) {
        dZO dzo = this.EW;
        if (dzo != null) {
            dzo.EW(np);
        }
    }
}
