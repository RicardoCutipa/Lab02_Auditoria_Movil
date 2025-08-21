package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.Zd.bTk;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Zd {
    private static volatile Zd EW;
    private List<com.bytedance.adsdk.ugeno.core.NP> NP;
    private EW Zd;
    private com.bytedance.adsdk.ugeno.core.NP.lc bTk;
    private com.bytedance.adsdk.ugeno.core.lc lc;
    private com.bytedance.adsdk.ugeno.lc.EW oA;

    private Zd() {
    }

    public static Zd EW() {
        if (EW == null) {
            synchronized (Zd.class) {
                try {
                    if (EW == null) {
                        EW = new Zd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    private void oA() {
        ArrayList arrayList = new ArrayList();
        this.NP = arrayList;
        com.bytedance.adsdk.ugeno.core.lc lcVar = this.lc;
        if (lcVar != null) {
            arrayList.addAll(lcVar.EW());
        }
        com.bytedance.adsdk.ugeno.core.Zd.EW(this.NP);
    }

    public EW NP() {
        return this.Zd;
    }

    public com.bytedance.adsdk.ugeno.core.NP.lc Zd() {
        return this.bTk;
    }

    public com.bytedance.adsdk.ugeno.lc.EW lc() {
        return this.oA;
    }

    public void EW(Context context, com.bytedance.adsdk.ugeno.core.lc lcVar, EW ew) {
        this.lc = lcVar;
        this.Zd = ew;
        oA();
    }

    public void EW(com.bytedance.adsdk.ugeno.lc.EW ew) {
        this.oA = ew;
    }

    public void EW(com.bytedance.adsdk.ugeno.Zd.Zd zd) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.Zd.EW().EW());
        if (zd != null) {
            arrayList.addAll(zd.EW());
        }
        bTk.EW(arrayList);
    }
}
