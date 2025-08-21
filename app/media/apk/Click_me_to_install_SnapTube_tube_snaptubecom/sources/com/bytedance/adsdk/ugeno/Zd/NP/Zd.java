package com.bytedance.adsdk.ugeno.Zd.NP;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Zd.NP;
import java.util.Map;
/* loaded from: classes.dex */
public class Zd extends EW {
    public Zd(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, NP.EW ew) {
        super(lcVar, str, ew);
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.NP.EW
    public void EW() {
        Map<String, String> map = this.bTk;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.bTk.get("id");
        if (TextUtils.isEmpty(str)) {
            EW(this.lc);
            return;
        }
        com.bytedance.adsdk.ugeno.NP.lc lcVar = this.lc;
        com.bytedance.adsdk.ugeno.NP.lc NP = lcVar.NP(lcVar);
        if (NP == null) {
            return;
        }
        EW(NP.lc(str));
    }

    private void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        if (lcVar == null) {
            return;
        }
        for (String str : this.bTk.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                lcVar.EW(str, this.bTk.get(str));
            }
        }
        lcVar.XiW();
        lcVar.NP();
    }
}
