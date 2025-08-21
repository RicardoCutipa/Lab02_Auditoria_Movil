package com.bytedance.sdk.openadsdk.core.Wd.lc;

import com.bytedance.sdk.component.utils.bTk;
import java.io.File;
import java.util.List;
/* loaded from: classes.dex */
public class lc extends com.bytedance.sdk.openadsdk.NP.NP {
    public lc(int i, int i2) {
        super(i, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.NP.NP, com.bytedance.sdk.openadsdk.NP.EW
    public void EW(List<File> list) {
        int size = list.size();
        if (!EW(0L, size)) {
            for (File file : list) {
                bTk.lc(file);
                size--;
                if (EW(file, 0L, size)) {
                    return;
                }
            }
        }
    }

    public lc(int i, int i2, boolean z) {
        super(i, i2);
        this.EW = z;
    }
}
