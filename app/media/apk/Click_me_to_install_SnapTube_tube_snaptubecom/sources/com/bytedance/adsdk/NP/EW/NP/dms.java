package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.Path;
import com.bytedance.adsdk.NP.EW.EW.du;
import java.util.List;
/* loaded from: classes.dex */
public class dms extends EW<com.bytedance.adsdk.NP.lc.NP.Wd, Path> {
    private final com.bytedance.adsdk.NP.lc.NP.Wd Zd;
    private List<du> bTk;
    private final Path oA;

    public dms(List<com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Wd>> list) {
        super(list);
        this.Zd = new com.bytedance.adsdk.NP.lc.NP.Wd();
        this.oA = new Path();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public Path EW(com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Wd> ew, float f) {
        this.Zd.EW(ew.EW, ew.NP, f);
        com.bytedance.adsdk.NP.lc.NP.Wd wd = this.Zd;
        List<du> list = this.bTk;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                wd = this.bTk.get(size).EW(wd);
            }
        }
        com.bytedance.adsdk.NP.bTk.oA.EW(wd, this.oA);
        return this.oA;
    }

    public void EW(List<du> list) {
        this.bTk = list;
    }
}
