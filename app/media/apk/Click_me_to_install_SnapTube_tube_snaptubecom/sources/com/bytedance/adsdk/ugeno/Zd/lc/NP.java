package com.bytedance.adsdk.ugeno.Zd.lc;

import android.content.Context;
import android.util.Log;
/* loaded from: classes.dex */
public class NP extends EW implements com.bytedance.adsdk.ugeno.Zd.EW.Zd {
    private com.bytedance.adsdk.ugeno.Zd.EW.lc seu;

    public NP(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.lc.EW
    public boolean EW(Object... objArr) {
        com.bytedance.adsdk.ugeno.Zd.EW.EW Uo = this.NP.Uo();
        if (Uo != null) {
            com.bytedance.adsdk.ugeno.Zd.EW.lc EW = Uo.EW(this.bTk);
            this.seu = EW;
            if (EW != null) {
                EW.EW(this);
                return false;
            }
            Uo.EW(this.bTk, new com.bytedance.adsdk.ugeno.Zd.EW.NP());
            return false;
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.EW.Zd
    public void EW(String str) {
        Log.d("UGBaseEventMonitor", "receive: ");
        this.EW.EW(this.NP, this.bTk, this.lc.NP());
    }
}
