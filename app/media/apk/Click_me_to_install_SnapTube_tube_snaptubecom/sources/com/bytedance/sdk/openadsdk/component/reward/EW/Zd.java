package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk EW;
    private final com.bytedance.sdk.openadsdk.core.model.UtC NP;
    private boolean Zd;
    private final String lc;
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW oA;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, int i, int i2, int i3);

        void EW(String str, JSONObject jSONObject);
    }

    public Zd(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.oA = ew;
        this.NP = ew.NP;
        this.lc = ew.oA;
    }

    private void Zd() {
        if (!com.bytedance.sdk.openadsdk.multipro.NP.lc() && this.NP.ktR() == 4) {
            this.EW = com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(this.oA.kso, this.NP, this.lc);
        }
        if (this.EW == null) {
            this.EW = com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(this.oA.uZU, this.NP, this.lc);
        }
    }

    public void EW() {
        if (this.Zd) {
            return;
        }
        this.Zd = true;
        Zd();
    }

    public void NP() {
        com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk = this.EW;
        if (btk != null) {
            btk.Zd();
        }
    }

    public com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk lc() {
        return this.EW;
    }

    public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, int i, int i2, int i3, EW ew) {
        if (this.EW != null) {
            int id = view.getId();
            if (id == com.bytedance.sdk.openadsdk.utils.dms.oA) {
                ew.EW("click_play_star_level", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.dms.Zd) {
                ew.EW("click_play_star_nums", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.dms.lc) {
                ew.EW("click_play_source", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.dms.NP) {
                ew.EW("click_play_logo", null);
                return;
            } else {
                return;
            }
        }
        ew.EW(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }
}
