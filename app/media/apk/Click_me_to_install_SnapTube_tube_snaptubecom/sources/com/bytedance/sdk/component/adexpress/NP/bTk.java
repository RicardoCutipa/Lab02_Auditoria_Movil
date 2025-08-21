package com.bytedance.sdk.component.adexpress.NP;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.NP.AJB;
/* loaded from: classes.dex */
public class bTk implements AJB {
    private Context EW;
    private EW NP;
    private dms lc;

    public bTk(Context context, dms dmsVar, EW ew) {
        this.EW = context;
        this.NP = ew;
        this.lc = dmsVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public void EW() {
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public boolean EW(final AJB.EW ew) {
        this.lc.oA().bTk();
        this.NP.EW(new oIF() { // from class: com.bytedance.sdk.component.adexpress.NP.bTk.1
            @Override // com.bytedance.sdk.component.adexpress.NP.oIF
            public void EW(View view, Wd wd) {
                if (ew.lc()) {
                    return;
                }
                Jjt NP = ew.NP();
                if (NP != null) {
                    NP.EW(bTk.this.NP, wd);
                }
                ew.EW(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.NP.oIF
            public void EW(int i, String str) {
                Jjt NP = ew.NP();
                if (NP != null) {
                    NP.a_(i);
                }
            }
        });
        return true;
    }

    public void EW(lc lcVar) {
        this.NP.EW(lcVar);
    }
}
