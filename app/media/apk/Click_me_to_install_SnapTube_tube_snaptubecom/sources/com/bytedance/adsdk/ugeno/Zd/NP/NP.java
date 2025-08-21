package com.bytedance.adsdk.ugeno.Zd.NP;

import com.bytedance.adsdk.ugeno.Zd.NP;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class NP extends EW {
    private List<com.bytedance.adsdk.ugeno.Zd.EW.Zd> dZO;

    public NP(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, NP.EW ew) {
        super(lcVar, str, ew);
        this.dZO = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.NP.EW
    public void EW() {
        com.bytedance.adsdk.ugeno.Zd.EW.lc EW;
        Map<String, String> map = this.bTk;
        if (map != null && map.size() > 0) {
            String str = this.bTk.get("name");
            com.bytedance.adsdk.ugeno.Zd.EW.EW Uo = this.lc.Uo();
            if (Uo != null && (EW = Uo.EW(str)) != null) {
                EW.EW(str);
            }
        }
    }
}
