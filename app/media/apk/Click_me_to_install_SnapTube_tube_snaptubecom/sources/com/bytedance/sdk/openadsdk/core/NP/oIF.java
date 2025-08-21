package com.bytedance.sdk.openadsdk.core.NP;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.utils.dms;
/* loaded from: classes.dex */
public abstract class oIF extends lc {
    private final String EW;
    private final com.bytedance.sdk.openadsdk.core.dms.EW NP;
    private lc lc;

    public oIF(String str, com.bytedance.sdk.openadsdk.core.dms.EW ew) {
        this(str, ew, null);
    }

    public void EW(lc lcVar) {
        this.lc = lcVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.lc, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    public oIF(String str, com.bytedance.sdk.openadsdk.core.dms.EW ew, lc lcVar) {
        this.EW = str;
        this.NP = ew;
        this.lc = lcVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.lc
    public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
        com.bytedance.sdk.openadsdk.core.dms.EW ew = this.NP;
        if (ew != null) {
            ew.oA(this.EW);
        }
        if (view != null) {
            if (view.getId() == dms.lc) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == dms.oIF) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.EW);
            }
        }
        lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.rkJ = this.rkJ;
            lcVar.XiW = this.XiW;
            lcVar.PVN = this.PVN;
            int i = this.PVN;
            lcVar.MsH = i;
            lcVar.KW = i;
            lcVar.EW(view, f, f2, f3, f4, sparseArray, z);
        }
    }
}
