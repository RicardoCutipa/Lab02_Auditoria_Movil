package com.bytedance.sdk.component.oIF.EW;

import com.bytedance.sdk.component.oIF.NP.lc;
import java.io.IOException;
/* loaded from: classes.dex */
public abstract class NP extends EW {
    @Override // com.bytedance.sdk.component.oIF.EW.EW
    public void EW(lc lcVar, IOException iOException) {
        EW(lcVar, iOException, null);
    }

    public abstract void EW(lc lcVar, IOException iOException, com.bytedance.sdk.component.oIF.NP np);
}
