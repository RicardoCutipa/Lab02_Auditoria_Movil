package com.bytedance.sdk.openadsdk.component.reward.NP;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.NP.Wd;
import com.bytedance.sdk.openadsdk.component.reward.EW.oA;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.du;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA extends NP implements com.bytedance.sdk.openadsdk.ypP.bTk {
    private final du Jjt;
    private boolean Mw;

    public oA(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew);
        this.Jjt = (du) ew.NP;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean MsH() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.EW
    public boolean NP() {
        return this.Mw;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void XiW() {
        DF jsObject;
        if (this.EW.uZU.isFinishing()) {
            return;
        }
        if (!this.EW.XiW.dZO() && !this.Mw) {
            com.bytedance.sdk.openadsdk.component.reward.view.NP EW = this.EW.XiW.EW();
            if (EW != null && (jsObject = EW.getJsObject()) != null) {
                jsObject.EW(this);
                return;
            }
            return;
        }
        super.XiW();
        if (this.EW.XiW.dZO()) {
            PVN();
            this.EW.jio.NP();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean bTk() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean oA() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void oIF() {
    }

    public static void EW(UtC utC, boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_backup", Boolean.valueOf(z));
        com.bytedance.sdk.openadsdk.Zd.lc.EW("choose_ad_start_show", utC, str, hashMap);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", utC.xU());
            jSONObject.put("is_backup", z);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.Wd.lc.EW().EW("choose_ad_start_show", jSONObject);
    }

    public void NP(boolean z) {
        if (this.Mw) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("has_focus", Boolean.valueOf(z));
        com.bytedance.sdk.openadsdk.Zd.lc.EW("choose_ad_focus_changed", this.Jjt, this.EW.oA, hashMap);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(com.bytedance.sdk.openadsdk.component.reward.view.oIF oif) {
        if (lc.EW(this.Jjt)) {
            lc.EW(this.Jjt, oif, this.EW);
        } else {
            super.EW(oif);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ypP.bTk
    public void EW(int i, long j) {
        this.Mw = true;
        int i2 = i - 1;
        this.Jjt.ktR(i2);
        com.bytedance.sdk.openadsdk.Zd.lc.EW(this.Jjt, this.EW.oA, i, j);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW(this.Jjt.Ax(), i2, this.EW.Zd);
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.NP.oA.1
            @Override // java.lang.Runnable
            public void run() {
                oA.this.XiW();
                oA oAVar = oA.this;
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = oAVar.EW;
                if (ew.ktR) {
                    oAVar.PVN();
                    oA.this.EW.jio.NP();
                    return;
                }
                oA.EW bTk = ew.jio.bTk();
                if (bTk != null) {
                    bTk.Mw();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ypP.bTk
    public void EW(Wd wd) {
        this.EW.XiW.EW().NP(wd);
    }
}
