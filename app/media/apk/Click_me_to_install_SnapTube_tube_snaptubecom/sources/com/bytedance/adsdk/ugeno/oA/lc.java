package com.bytedance.adsdk.ugeno.oA;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class lc {
    float AJB;
    int Jjt;
    int Mw;
    boolean PS;
    boolean UtC;
    float YB;
    int bTk;
    int dZO;
    int dms;
    int oA;
    int oIF;
    int seu;
    int ypP;
    int EW = Integer.MAX_VALUE;
    int NP = Integer.MAX_VALUE;
    int lc = Integer.MIN_VALUE;
    int Zd = Integer.MIN_VALUE;
    List<Integer> Wd = new ArrayList();

    public int EW() {
        return this.oIF;
    }

    public int NP() {
        return this.dZO - this.seu;
    }

    public void EW(View view, int i, int i2, int i3, int i4) {
        NP np = (NP) view.getLayoutParams();
        this.EW = Math.min(this.EW, (view.getLeft() - np.dms()) - i);
        this.NP = Math.min(this.NP, (view.getTop() - np.Wd()) - i2);
        this.lc = Math.max(this.lc, view.getRight() + np.Jjt() + i3);
        this.Zd = Math.max(this.Zd, view.getBottom() + np.Mw() + i4);
    }
}
