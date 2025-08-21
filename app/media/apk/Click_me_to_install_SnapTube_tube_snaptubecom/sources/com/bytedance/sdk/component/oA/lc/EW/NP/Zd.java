package com.bytedance.sdk.component.oA.lc.EW.NP;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.oA.UtC;
/* loaded from: classes.dex */
public class Zd implements UtC {
    private final UtC EW;
    private final com.bytedance.sdk.component.oA.lc.EW.NP NP;

    public Zd(UtC utC) {
        this(utC, null);
    }

    public Zd(UtC utC, com.bytedance.sdk.component.oA.lc.EW.NP np) {
        this.EW = utC;
        this.NP = np;
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public boolean NP(String str) {
        return this.EW.NP(str);
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public boolean EW(String str, Bitmap bitmap) {
        return this.EW.EW(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public Bitmap EW(String str) {
        return this.EW.EW(str);
    }
}
