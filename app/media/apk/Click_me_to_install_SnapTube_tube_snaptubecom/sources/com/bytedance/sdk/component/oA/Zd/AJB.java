package com.bytedance.sdk.component.oA.Zd;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.oA.UtC;
import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes.dex */
public class AJB extends EW {
    private Bitmap NP(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        Collection<UtC> EW = lcVar.du().EW();
        Bitmap bitmap = null;
        if (EW == null) {
            return null;
        }
        Iterator<UtC> it2 = EW.iterator();
        while (it2.hasNext() && (bitmap = it2.next().EW(lcVar.oA())) == null) {
        }
        return bitmap;
    }

    private Bitmap lc(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        return lcVar.du().EW(lcVar.fg()).EW(lcVar.oA());
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        Bitmap NP;
        int ypP = lcVar.ypP();
        if (ypP != 2 && ypP != 1) {
            NP = null;
        } else if (!lcVar.phC() && !lcVar.fg().bTk()) {
            NP = lc(lcVar);
        } else {
            NP = NP(lcVar);
        }
        if (NP == null) {
            lcVar.EW(new ypP());
        } else {
            lcVar.EW(new dms(NP, null, false));
        }
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "memory_cache";
    }
}
