package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class NP {
    private final List<phC> EW = new ArrayList();

    public void EW(phC phc) {
        this.EW.add(phc);
    }

    public void EW(Path path) {
        for (int size = this.EW.size() - 1; size >= 0; size--) {
            com.bytedance.adsdk.NP.bTk.bTk.EW(path, this.EW.get(size));
        }
    }
}
